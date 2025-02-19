import { Component, QueryList, ViewChildren } from '@angular/core';
import {
  FormGroup,
  FormBuilder,
  Validators,
  FormArray,
  FormControl,
} from '@angular/forms';
import { CategoryService } from 'src/app/service/category.service';
import { TagService } from 'src/app/service/tag.service';
import { deleteDialog } from 'src/app/shared/dialog';
import { ActivatedRoute } from '@angular/router';
import { ProductService } from 'src/app/service/product.service';
import { ShippingService } from 'src/app/service/shipping.service';
import { connect, distinctUntilChanged } from 'rxjs';
import { FileUpload } from 'primeng/fileupload';
import { ImageService } from 'src/app/service/image.service';

@Component({
  selector: 'app-product-form',
  templateUrl: './product-form.component.html',
  styleUrls: ['./product-form.component.css'],
})
export class ProductFormComponent {
  productForm!: FormGroup;
  categoryList: any[] = [];
  tagList: any[] = [];

  selectedFiles: File[] = [];

  shippingsList: any[] = [];

  images: any[] = [];
  dialog = {
    categoryDialog: false,
    tagDialog: false,
    shippingsDialog: false,
  };
  id: string | null = null;
  sizeType = ['M-L-S', 'Number', 'One Size'];
  size = [
    { size: 'XS' },

    { size: 'S' },
    { size: 'M' },
    { size: 'L' },
    { size: 'Xl' },
    { size: 'XXL' },
    { size: 'XXXL' },
  ];

  colors = [
    'red',
    'blue',
    'green',
    'yellow',
    'orange',
    'purple',
    'pink',
    'cyan',
    'teal',
    'magenta',
    'lime',
    'brown',
    'black',
    'white',
    'gray',
    'gold',
    'silver',
    'maroon',
    'navy',
    'olive',
  ];
  constructor(
    private fb: FormBuilder,
    private categoryService: CategoryService,
    private tagService: TagService,
    private shippingService: ShippingService,
    private route: ActivatedRoute,
    private productService: ProductService,
    private imageService: ImageService
  ) {
    this.id = this.route.snapshot.paramMap.get('id');
    if (this.id) {
      this.getProductById();
    }
    this.getCategory();
    this.getTag();
    this.getShipping();
  }

  ngOnInit(): void {
    this.productForm = this.fb.group({
      name: [
        '',
        [
          Validators.required,
          Validators.minLength(3),
          Validators.pattern(/^(?!\d+$).+/),
        ],
      ],

      description: ['', Validators.required],
      weight: ['', [Validators.required, Validators.pattern(/^\d+(\.\d+)?$/)]],

      dimensions: [
        '',
        [Validators.required, Validators.pattern('^[0-9]+\\*[0-9]+\\*[0-9]+$')],
      ],
      sizeType: ['One Size', Validators.required],
      selectedSizes: this.fb.array([], Validators.required),
      productColors: this.fb.array([], Validators.required),
      categories: this.fb.array([], Validators.required),
      tags: this.fb.array([]),
      shippings: this.fb.array([], Validators.required),
    });
    !this.id && this.addProductColors();
    this.setOneSizeDefault();
  }

  setOneSizeDefault() {
    this.productForm.setControl(
      'selectedSizes',
      this.fb.array([this.fb.group({ size: 'One Size' })])
    );
    this.onSelectedSizeChange('One Size');
  }
  get sizesArray(): any {
    return this.productForm.get('selectedSizes') as FormArray;
  }

  onSizeTypeChange(value: string) {
    this.clearSizes();

    if (value === 'Number') {
      this.productColors.controls.forEach((_, index) => {
        const sizes = this.getSizes(index);
        sizes.clear();
      });
      this.productForm.setControl(
        'selectedSizes',
        this.fb.array([this.fb.group({ size: ['', Validators.required] })])
      );
    } else if (value === 'M-L-S') {
      this.productForm.setControl('selectedSizes', new FormControl([]));
      this.productForm
        .get('selectedSizes')
        ?.setValidators([Validators.required]);
      // this.productForm.setControl(
      //   'selectedSizes',
      //   this.fb.array([], Validators.required)
      // );
    } else if (value === 'One Size') {
      this.productForm.setControl(
        'selectedSizes',
        this.fb.array([this.fb.group({ size: 'One Size' })])
      );
      this.onSelectedSizeChange('One Size');
    }
  }
  onSelectedSizeChange(event: any) {
    console.log(event);

    const size =
      event?.target?.value || event?.target?.innerText || event.size || event;

    this.productColors.controls.forEach((_, index) => {
      const sizes = this.getSizes(index);

      this.onSizeToggle(size, index);

      // this.sizesArray.value.forEach((item: any) => {
      //   this.onSizeToggle(item.size, index);
      // });
    });
  }
  addSizeInput() {
    this.sizesArray.push(this.fb.group({ size: ['', Validators.required] }));
  }

  removeSizeInput(index: number) {
    const value = this.sizesArray.at(index)?.value;
    console.log(value);
    if (value !== undefined) {
      this.sizesArray.removeAt(index);
      this.onSelectedSizeChange(value);
    }
  }
  clearSizes() {
    this.productColors.controls.forEach((_, index) => {
      const sizes = this.getSizes(index);
      sizes.clear();
    });
  }
  onIsMainTogle(index: any) {
    this.productColors.controls.forEach((control, i) => {
      control.get('isMain')?.setValue(i === index);
    });
  }
  get productColors(): FormArray {
    return this.productForm.get('productColors') as FormArray;
  }

  get categories(): FormArray {
    return this.productForm.get('categories') as FormArray;
  }

  get tags(): FormArray {
    return this.productForm.get('tags') as FormArray;
  }
  get sizeTypeValue() {
    return this.productForm.get('sizeType')?.value;
  }
  get shippings(): FormArray {
    return this.productForm.get('shippings') as FormArray;
  }
  removePromotion(variantIndex: number, promotionIndex: number) {
    this.getPromotions(variantIndex).removeAt(promotionIndex);
  }
  removeVariant(index: number): void {
    this.productColors.removeAt(index);
  }

  onUploadImage(event: any, i: number) {
    var j = 0;

    // Get selected color from the form array
    const selectedColor =
      this.productColors.controls[i].get('color')?.value || 'unknown-color';

    // Replace spaces with underscores for safe file naming
    const colorName = selectedColor.replace(/\s+/g, '_').toLowerCase();

    for (let file of event.files) {
      const newFileName = colorName + '_' + j + '_' + file.name;
      j++;
      const fileWithUniqueId = new File([file], newFileName, {
        type: file.type,
        lastModified: file.lastModified,
      });

      // Here you might want to create the JSON object
      const fileInfo = {
        fileName: newFileName,
      };

      this.selectedFiles.push(fileWithUniqueId);
    }
  }

  onRemoveImage(event: any): void {
    // Use includes to check if the name of any selected file contains the name of the file to be removed
    this.selectedFiles = this.selectedFiles.filter(
      (file) => !file.name.includes(event.file.name)
    );
  }
  getCurrentImages(index: number): any[] {
    const productColor = this.productColors.at(index);
    const images = productColor?.get('images')?.value;

    return Array.isArray(images) ? images : images ? [images] : [];
  }
  removeCurrentImage(colorIndex: number, imageIndex: number) {
    const productColor = this.productColors.at(colorIndex);
    let images = productColor?.get('images')?.value || [];

    if (Array.isArray(images)) {
      images.splice(imageIndex, 1);
    } else {
      images = [];
    }

    productColor?.get('images')?.setValue(images);
  }
  getFullImageUrl(relativeUrl: string): string {
    return this.imageService.getImagePath(relativeUrl);
  }
  addProductColors() {
    this.productColors.push(
      this.fb.group({
        name: [''],
        color: ['', Validators.required],
        colorId: [''],
        description: [''],
        isMain: [this.productColors.length === 0, Validators.required],
        images: this.fb.array([]),
        sizes: this.fb.array([]),
        promotions: this.fb.array([]),
      })
    );

    const colorIndex = this.productColors?.length - 1;

    this.sizesArray?.value.forEach((item: any) => {
      this.onSizeToggle(item.size, colorIndex);
    });
  }
  getSizes(colorIndex: number): FormArray {
    return this.productColors.at(colorIndex).get('sizes') as FormArray;
  }
  onSizeSelectSizeChange(event: any) {
    const size = event;
    if (this.id) {
      const indexToRemove = this.sizesArray.controls.findIndex(
        (control: any) => control.value.size === size
      );

      if (indexToRemove === -1) {
        this.sizesArray.push(new FormControl({ size: size }));
      } else {
        this.sizesArray.removeAt(indexToRemove);
      }
    } else {
      const selectedSizes = this.productForm.get('selectedSizes')?.value || [];

      const isSizeSelected = selectedSizes.some(
        (item: any) => item.size === size
      );

      if (!isSizeSelected) {
        selectedSizes.push({ size: size });
      } else {
        const indexToRemove = selectedSizes.findIndex(
          (item: any) => item.size === size
        );
        if (indexToRemove !== -1) {
          selectedSizes.splice(indexToRemove, 1);
        }
      }

      this.productForm.patchValue({
        selectedSizes: selectedSizes,
      });
    }

    this.onSelectedSizeChange(event);
  }
  SizeSelected(size: any): boolean {
    const isInclude = this.sizesArray.value.some(
      (item: any) => item.size === size
    );

    return isInclude;
  }
  onSizeToggle(size: any, colorIndex: number) {
    const sizes = this.getSizes(colorIndex);

    const index = sizes.controls.findIndex(
      (group) => group.value?.size === size
    );
    console.log(index);
    const isInclude = this.sizesArray.value.some(
      (item: any) => item.size === size
    );

    if (isInclude && index === -1) {
      sizes.push(
        this.fb.group({
          size: [size],
          stock: [
            '',
            [Validators.required, Validators.pattern(/^\d+(\.\d+)?$/)],
          ],
          sku: ['', Validators.required],
          price: [
            '',
            [Validators.required, Validators.pattern(/^\d+(\.\d+)?$/)],
          ],
          promotions: this.fb.array([]),
        })
      );
    } else {
      if (!isInclude && index !== -1) {
        sizes.removeAt(index);
      }
    }
  }
  removeSize(colorIndex: number, sizeIndex: number) {
    const sizes = this.getSizes(colorIndex);

    sizes.removeAt(sizeIndex);
  }
  isSizeSelected(size: any, colorIndex: number): boolean {
    return (
      this.getSizes(colorIndex).controls.findIndex(
        (group) => group.value.size === size
      ) !== -1
    );
  }
  addSizePromotion(colorIndex: number, sizeIndex: number) {
    const sizes = this.getSizes(colorIndex);
    const promotions = sizes.at(sizeIndex).get('promotions') as FormArray;
    promotions.push(
      this.fb.group({
        description: ['', Validators.required],
        discountType: ['Percentage', Validators.required],
        discountValue: ['', Validators.required],
        startDate: ['', Validators.required],
        endDate: ['', Validators.required],
      })
    );
  }
  getPromotionsForSize(colorIndex: number, sizeIndex: number): FormArray {
    const size = this.getSizes(colorIndex).at(sizeIndex);
    return size.get('promotions') as FormArray;
  }
  removePromotionsForSize(
    colorIndex: number,
    sizeIndex: number,
    promotionIndex: number
  ) {
    const promotionsSizeArray = this.getPromotionsForSize(
      colorIndex,
      sizeIndex
    );

    promotionsSizeArray.removeAt(promotionIndex);
  }

  addPromotion(variantIndex: number) {
    console.log(variantIndex);
    this.getPromotions(variantIndex).push(
      this.fb.group({
        description: ['', Validators.required],
        discountType: ['Percentage', Validators.required],
        discountValue: ['', Validators.required],
        startDate: ['', Validators.required],
        endDate: ['', Validators.required],
      })
    );
  }

  getPromotions(variantIndex: number): FormArray {
    const productVariant = this.productColors.at(variantIndex) as FormGroup;
    return productVariant.get('promotions') as FormArray;
  }

  onCategoryChange(event: any) {
    const tags = this.productForm.get('categories') as FormArray;
    if (event.target.checked) {
      tags.push(this.fb.group({ name: event.target.value }));
    } else {
      const index = tags.controls.findIndex(
        (control) => control.get('name')?.value === event.target.value
      );
      if (index >= 0) {
        tags.removeAt(index);
      }
    }
  }
  isChecked(control: string, name: string): boolean {
    const tags = this.productForm.get(control) as FormArray;
    return tags.controls.some((control) => control.get('name')?.value === name);
  }
  onTagChange(event: any) {
    const tags = this.productForm.get('tags') as FormArray;
    if (event.target.checked) {
      tags.push(this.fb.group({ name: event.target.value }));
    } else {
      const index = tags.controls.findIndex(
        (control) => control.get('name')?.value === event.target.value
      );
      if (index >= 0) {
        tags.removeAt(index);
      }
    }
  }

  onshippingsChange(event: any, ship: any) {
    console.log(ship);
    if (event.target.checked) {
      const formattedShip = this.fb.group({
        ...ship,
        governorates: this.fb.array(
          ship.governorates.map((gov: any) => this.fb.group(gov))
        ),
      });

      this.shippings.push(formattedShip);
      console.log(this.shippings.value);
    } else {
      const index = this.shippings.controls.findIndex(
        (control) => control.get('name')?.value === ship.name
      );
      if (index >= 0) {
        this.shippings.removeAt(index);
      }
    }
  }

  getProductById() {
    this.productService.getProductById(this.id).subscribe({
      next: (response) => {
        this.generateForm(response);

        console.log(this.productForm.value);
      },
      error: (error) => {
        console.log(error);
      },
    });
  }
  generateForm(data: any) {
    const formControls: any = {};

    Object.keys(data).forEach((key) => {
      if (Array.isArray(data[key])) {
        formControls[key] = this.fb.array(
          data[key].map((item: any) => {
            if (key === 'productColors') {
              return this.fb.group({
                name: [item.name],
                color: [item.color, Validators.required],
                colorId: [item.colorId],
                description: [item.description],
                isMain: [item.isMain, Validators.required],
                images: this.fb.array(item.images || []),
                sizes: this.fb.array(
                  item.sizes?.map((size: any) =>
                    this.fb.group({
                      size: [size.size, Validators.required],
                      stock: [
                        size.stock,
                        [
                          Validators.required,
                          Validators.pattern(/^\d+(\.\d+)?$/),
                        ],
                      ],
                      sku: [size.sku, Validators.required],
                      price: [
                        size.price,
                        [
                          Validators.required,
                          Validators.pattern(/^\d+(\.\d+)?$/),
                        ],
                      ],
                      promotions: this.fb.array(
                        size.promotions?.map((promo: any) =>
                          this.fb.group({
                            description: [
                              promo.description,
                              Validators.required,
                            ],
                            discountType: [
                              promo.discountType,
                              Validators.required,
                            ],
                            discountValue: [
                              promo.discountValue,
                              Validators.required,
                            ],
                            startDate: [promo.startDate, Validators.required],
                            endDate: [promo.endDate, Validators.required],
                          })
                        ) || []
                      ),
                    })
                  ) || []
                ),
                promotions: this.fb.array(
                  item.promotions?.map((promo: any) =>
                    this.fb.group({
                      description: [promo.description, Validators.required],
                      discountType: [promo.discountType, Validators.required],
                      discountValue: [promo.discountValue, Validators.required],
                      startDate: [promo.startDate, Validators.required],
                      endDate: [promo.endDate, Validators.required],
                    })
                  ) || []
                ),
              });
            }
            return this.fb.group(item);
          })
        );
      } else {
        formControls[key] = this.fb.control(data[key]);
      }
    });

    this.productForm = this.fb.group(formControls);
  }

  addProduct() {
    const formData = new FormData();
    formData.append('product', JSON.stringify(this.productForm.value));
    Array.from(this.selectedFiles).forEach((file) => {
      formData.append('images', file);
    });

    console.log(formData);

    this.productService.addProduct(formData).subscribe({
      next: (response) => {
        console.log(response);
        this.restForm();
      },
    });
  }

  updateProduct(data: any) {
    this.productService.updateProduct(data).subscribe({
      next: (response) => {
        console.log(response);
        this.productForm.reset();
      },
    });
  }
  onSubmit() {
    console.log(this.productForm.value);
    if (this.productForm.invalid) {
      this.productForm.markAllAsTouched();
      return;
    } else if (this.productForm.valid) {
      if (this.id) {
        this.updateProduct(this.productForm.value);
      } else {
        this.addProduct();
      }
    } else {
      console.log('Form is invalid');
    }

    if (this.productForm.invalid) {
      this.productForm.markAllAsTouched();
      return;
    } else if (this.productForm.valid) {
      if (this.id) {
        this.updateProduct(this.productForm.value);
      } else {
        this.addProduct();
      }
    } else {
      console.log('Form is invalid');
    }
  }
  @ViewChildren('fileUpload') fileUploads!: QueryList<FileUpload>;
  restForm() {
    const productColors = this.productForm.get('productColors') as FormArray;

    productColors.controls.forEach((control, index) => {
      control.reset();
      control.patchValue({
        isMain: index === 0,
      });
    });
    this.productForm.reset({
      sizeType: 'One Size',
      productColors: productColors.value,
    });
    (this.productForm.get('categories') as FormArray).clear();
    (this.productForm.get('tags') as FormArray).clear();
    (this.productForm.get('shippings') as FormArray).clear();
    this.clearSizes();
    this.setOneSizeDefault();
    this.fileUploads.forEach((fileUpload) => fileUpload.clear());
    this.selectedFiles = [];
  }
  getCategory() {
    this.categoryService.getCategories().subscribe({
      next: (response) => {
        console.log(response);
        this.categoryList = response;
        console.log(this.categoryList);
      },
      error: (err) => {
        console.log(err);
      },
    });
  }

  addCategory(data: any) {
    console.log(data.value);
    this.categoryService.addCategories(data.value).subscribe({
      next: (res) => {
        this.dialog.categoryDialog = false;
        data.reset();
        this.getCategory();
      },
      error: (error) => {
        console.log(error);
        this.dialog.categoryDialog = false;
      },
    });
  }

  deleteCategory(id: any) {
    deleteDialog().then((result) => {
      if (result.isConfirmed) {
        this.categoryService.deleteCategories(id).subscribe({
          next: () => {
            this.getCategory();
          },
          error: (error) => {
            console.log(error);
          },
        });
      }
    });
  }

  getTag() {
    this.tagService.getTags().subscribe({
      next: (response) => {
        console.log(response);
        this.tagList = response;
      },
      error: (err) => {
        console.log(err);
      },
    });
  }

  addTag(data: any) {
    console.log(data.value);
    this.tagService.addTags(data.value).subscribe({
      next: (res) => {
        console.log(res);
        this.dialog.tagDialog = false;
        data.reset();

        this.getTag();
      },
      error: (error) => {
        console.log(error);
        this.dialog.tagDialog = false;
      },
    });
  }

  deleteTag(id: any) {
    deleteDialog().then((result) => {
      if (result.isConfirmed) {
        this.tagService.deleteTags(id).subscribe({
          next: (res) => {
            console.log(res);
            this.getTag();
          },
          error: (error) => {
            console.log(error);
          },
        });
      }
    });
  }

  getShipping() {
    this.shippingService.getAllShippings().subscribe({
      next: (response) => {
        console.log(response);
        this.shippingsList = response;
      },
      error: (err) => {
        console.log(err);
      },
    });
  }

  addShipping(data: any) {
    console.log(data.value);
    this.shippingService.addShipping(data.value).subscribe({
      next: (res) => {
        this.dialog.shippingsDialog = false;
        data.reset();
        this.getShipping();
      },
      error: (error) => {
        console.log(error);
        this.dialog.shippingsDialog = false;
      },
    });
  }

  deleteShipping(id: any) {
    deleteDialog().then((result) => {
      if (result.isConfirmed) {
        this.shippingService.deleteShipping(id).subscribe({
          next: () => {
            this.getShipping();
          },
          error: (error) => {
            console.log(error);
          },
        });
      }
    });
  }

  scrollEnd() {
    window.scrollTo({
      top: document.body.scrollHeight,
      behavior: 'smooth',
    });
  }

  data = {
    createdAt: '2025-02-17T16:25:22.595987',
    updatedAt: '2025-02-17T16:25:22.809107',
    productId: 'bab69aa3-96d2-481f-950f-36519fbdf129',
    name: 'test',
    description: 'test',
    weight: 50.0,
    dimensions: '50*60*100',
    categories: [
      {
        createdAt: '2025-02-16T15:35:39.646345',
        updatedAt: '2025-02-16T15:35:39.646345',
        categoryId: 'f2dacea7-38e6-41f6-9bb0-5c57f10365c5',
        name: 'jacket',
      },
    ],
    tags: [
      {
        createdAt: '2025-02-16T15:35:45.882161',
        updatedAt: '2025-02-16T15:35:45.882161',
        tagId: '99d7e1d5-2742-4bf0-8e9e-8fa23e4aa35a',
        name: 'modern',
      },
    ],
    productColors: [
      {
        createdAt: '2025-02-17T16:25:22.607985',
        updatedAt: '2025-02-17T16:25:22.607985',
        colorId: '2a47c524-3972-4bac-89a5-99dea7f4387b',
        name: 'test',
        description: 'test',
        color: 'blue',
        isMain: true,
        promotions: [
          {
            promotionId: '7add93da-3edf-4423-ab1e-65a5c9caf890',
            description: 'por2',
            discountType: 'Value',
            discountValue: 100.0,
            startDate: '2025-02-17',
            endDate: '2025-02-20',
            active: null,
          },
        ],
        images: [
          {
            createdAt: '2025-02-17T16:25:22.790112',
            updatedAt: '2025-02-17T16:25:22.790112',
            imageId: 'a3ff7eae-04fe-4630-b059-cbe416dd72fb',
            fileName: '0_2920c0faddbf2934a709e3a31f84b38f.jpg',
            imageUrl:
              'images/bab69aa3-96d2-481f-950f-36519fbdf129/blue/0_2920c0faddbf2934a709e3a31f84b38f.jpg',
          },
        ],
        sizes: [
          {
            sizeId: 'ecfd3dbe-295b-4fac-8dfd-2c72f2863b8e',
            size: 'XS',
            stock: 50,
            sku: '20000',
            price: 5000.0,
            promotions: [
              {
                promotionId: '64208bc6-1497-4e33-9099-f544448d5985',
                description: 'teeest',
                discountType: 'Percentage',
                discountValue: 50.0,
                startDate: '2025-02-17',
                endDate: '2025-02-19',
                active: null,
              },
            ],
          },
        ],
      },
    ],
    averageRating: 0.0,
    shippings: [
      {
        createdAt: '2025-02-16T15:36:00',
        updatedAt: '2025-02-16T15:36:00',
        shippingId: '25bb2181-7f07-412b-b944-d2a8bef2155e',
        name: 'posta',
        governorates: [
          {
            governorateId: '03b97307-5081-42d7-bfb1-fee8da6f5063',
            name: 'Gharbia',
            cost: 0.0,
            time: '0',
          },
          {
            governorateId: '0a62b38e-11a0-4d9a-8d85-2d277131e3d5',
            name: 'Giza',
            cost: 0.0,
            time: '0',
          },
          {
            governorateId: '1d08cbee-00f6-459a-9d78-c8cb43f17ede',
            name: 'Beni Suef',
            cost: 0.0,
            time: '0',
          },
          {
            governorateId: '1f6f767b-2bff-4eb8-b8bd-d3ba667738b1',
            name: 'Sohag',
            cost: 0.0,
            time: '0',
          },
          {
            governorateId: '20c03bac-ba3a-4df1-8d48-403da23a559f',
            name: 'Minya',
            cost: 0.0,
            time: '0',
          },
          {
            governorateId: '23634eab-5c8c-42ae-93c4-f3b698f9bb4d',
            name: 'Matrouh',
            cost: 0.0,
            time: '0',
          },
          {
            governorateId: '2685b720-f5c8-4a70-b4a4-31921b36204d',
            name: 'New Valley',
            cost: 0.0,
            time: '0',
          },
          {
            governorateId: '26f0b132-938e-4c89-b7a0-9ab094f55de3',
            name: 'Luxor',
            cost: 0.0,
            time: '0',
          },
          {
            governorateId: '2a857636-075c-43b0-bd52-42e8ef5b91b5',
            name: 'North Sinai',
            cost: 0.0,
            time: '0',
          },
          {
            governorateId: '42ffe726-ca1d-4bc5-8106-0aff74c3102e',
            name: 'Qalyubia',
            cost: 0.0,
            time: '0',
          },
          {
            governorateId: '513e280b-75a6-4730-b962-179056de8836',
            name: 'Dakahlia',
            cost: 0.0,
            time: '0',
          },
          {
            governorateId: '56968c66-e4b9-4bd9-889b-fe8b9db71726',
            name: 'Kafr El-Sheikh',
            cost: 0.0,
            time: '0',
          },
          {
            governorateId: '6a5289b5-1ef9-432d-9306-7adda966e884',
            name: 'Qena',
            cost: 0.0,
            time: '0',
          },
          {
            governorateId: '6e22f62e-d71f-429a-bc86-4a223b871697',
            name: 'Cairo',
            cost: 50.0,
            time: '2',
          },
          {
            governorateId: '7a74175a-f28f-45f7-8abc-200555ec19ba',
            name: 'Monufia',
            cost: 0.0,
            time: '0',
          },
          {
            governorateId: '7bb07ff5-4217-426a-b5c1-f764fc37c1b5',
            name: 'Beheira',
            cost: 0.0,
            time: '0',
          },
          {
            governorateId: '8dec4a72-4b71-43a5-8a23-ccde2f12a2b0',
            name: 'Ismailia',
            cost: 0.0,
            time: '0',
          },
          {
            governorateId: '966d9efd-1771-4f87-a9a3-57fde377fe0e',
            name: 'Alexandria',
            cost: 0.0,
            time: '0',
          },
          {
            governorateId: 'a376cf5a-0e52-4408-abd3-e02f6aa237c7',
            name: 'Red Sea',
            cost: 0.0,
            time: '0',
          },
          {
            governorateId: 'aa2f8ee7-f176-450f-a27b-a41c399960b3',
            name: 'Sharqia',
            cost: 0.0,
            time: '0',
          },
          {
            governorateId: 'ac093682-3d2b-4706-8c9b-edc57f7e6467',
            name: 'Suez',
            cost: 0.0,
            time: '0',
          },
          {
            governorateId: 'c1a8af65-ecab-4b44-9824-70c1a8694cfa',
            name: 'Port Said',
            cost: 0.0,
            time: '0',
          },
          {
            governorateId: 'c68a2e67-393f-49fe-903a-60427296d276',
            name: 'Damietta',
            cost: 0.0,
            time: '0',
          },
          {
            governorateId: 'e705ddf7-b8b9-4c6f-a33b-cafe112de1a2',
            name: 'Assiut',
            cost: 0.0,
            time: '0',
          },
          {
            governorateId: 'f51bc289-7547-4bd6-85f9-817b0ee126a6',
            name: 'Aswan',
            cost: 0.0,
            time: '0',
          },
          {
            governorateId: 'f66432ee-3725-42ce-9422-1e27d4614a14',
            name: 'South Sinai',
            cost: 0.0,
            time: '0',
          },
          {
            governorateId: 'f8a4d913-3845-4233-a7a5-fdcb9ef04d6b',
            name: 'Fayoum',
            cost: 0.0,
            time: '0',
          },
        ],
      },
    ],
    selectedSizes: [{ size: 'XS' }],
    sizeType: 'M-L-S',
  };
}
