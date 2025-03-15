import { Component, QueryList, ViewChildren } from '@angular/core';
import {
  FormGroup,
  FormBuilder,
  Validators,
  FormArray,
  FormControl,
  AbstractControl,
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
import { saveChangeDialog } from 'src/app/shared/dialog';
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
  isImages: boolean = true;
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

  today: string = new Date().toISOString().split('T')[0];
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
    this.isImages = true;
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
  onSizeSelectSizeChange(size: any) {
    if (this.id && this.sizesArray.length) {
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
          sku: [{ value: '', disabled: false }, Validators.required],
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
  isNewSize(size: any): boolean {
    return !size.get('sizeId')?.value;
  }
  addSizePromotion(colorIndex: number, sizeIndex: number) {
    const sizes = this.getSizes(colorIndex);
    const promotions = sizes.at(sizeIndex).get('promotions') as FormArray;
    const priceControl = sizes.at(sizeIndex).get('price');

    const promotionGroup = this.fb.group({
      description: ['', Validators.required],
      discountType: ['Percentage', Validators.required],
      discountValue: [
        '',
        [Validators.required, Validators.min(1), Validators.max(99)],
      ],
      startDate: ['', Validators.required],
      endDate: ['', Validators.required],
    });

    promotionGroup
      .get('discountType')
      ?.valueChanges.subscribe((discountType) => {
        const discountValueControl = promotionGroup.get('discountValue');
        if (discountType === 'Percentage') {
          discountValueControl?.setValidators([
            Validators.required,
            Validators.min(1),
            Validators.max(99),
          ]);
        } else {
          discountValueControl?.setValidators([
            Validators.required,
            Validators.min(1),
            priceControl
              ? Validators.max(priceControl.value)
              : Validators.nullValidator,
          ]);
        }
        discountValueControl?.updateValueAndValidity();
      });

    promotions.push(promotionGroup);
  }

  getPromotionsForSize(colorIndex: number, sizeIndex: number): FormArray {
    const size = this.getSizes(colorIndex).at(sizeIndex);
    return size.get('promotions') as FormArray;
  }
  updateMinEndDateForSize(
    colorIndex: number,
    sizeIndex: number,
    promotionIndex: number
  ) {
    const promotionsSizeArray = this.getPromotionsForSize(
      colorIndex,
      sizeIndex
    );
    const startDate = promotionsSizeArray
      .at(promotionIndex)
      .get('startDate')?.value;

    if (startDate) {
      const nextDay = new Date(startDate);
      nextDay.setDate(nextDay.getDate() + 1);
      promotionsSizeArray.at(promotionIndex).get('endDate')?.setValue('');
    }
  }

  getMinEndDateForSize(
    colorIndex: number,
    sizeIndex: number,
    promotionIndex: number
  ): string {
    const promotionsSizeArray = this.getPromotionsForSize(
      colorIndex,
      sizeIndex
    );
    const startDate = promotionsSizeArray
      .at(promotionIndex)
      .get('startDate')?.value;

    if (startDate) {
      const nextDay = new Date(startDate);
      nextDay.setDate(nextDay.getDate() + 1);
      return nextDay.toISOString().split('T')[0];
    }
    return this.today;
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

  addPromotion(colorIndex: number) {
    const promotions = this.getPromotions(colorIndex);

    const promotionGroup = this.fb.group({
      description: ['', Validators.required],
      discountType: ['Percentage', Validators.required],
      discountValue: [
        '',
        [Validators.required, Validators.min(1), Validators.max(99)],
      ],
      startDate: ['', Validators.required],
      endDate: ['', Validators.required],
    });

    const discountValueControl = promotionGroup.get('discountValue');
    const discountTypeControl = promotionGroup.get('discountType');

    const updateValidators = () => {
      const discountType = discountTypeControl?.value;

      if (discountType === 'Percentage') {
        discountValueControl?.setValidators([
          Validators.required,
          Validators.min(1),
          Validators.max(99),
        ]);
      } else {
        discountValueControl?.setValidators([
          Validators.required,
          Validators.min(1),
          Validators.max(this.getMinPriceForColor(colorIndex)),
        ]);
      }

      discountValueControl?.updateValueAndValidity();
    };

    // تحديث التحقق عند تغيير نوع الخصم
    discountTypeControl?.valueChanges.subscribe(updateValidators);
    this.productColors.controls[colorIndex]
    .get('sizes')
    ?.valueChanges.subscribe(updateValidators);
    updateValidators();

    promotions.push(promotionGroup);
  }
  getMinPriceForColor(colorIndex: number): number {
    const colorGroup = this.productColors.controls[colorIndex];

    if (!colorGroup) return 0;

    const sizes = colorGroup.get('sizes')?.value || [];
    let minPrice = Math.min(
      ...sizes
        .map((size: any) => parseFloat(size.price))
        .filter((price: any) => !isNaN(price))
    );

    return isFinite(minPrice) ? minPrice : 0;
  }
  getPromotions(variantIndex: number): FormArray {
    const productVariant = this.productColors.at(variantIndex) as FormGroup;
    return productVariant.get('promotions') as FormArray;
  }
  updateMinEndDate(i: number, j: number) {
    const startDate = this.getPromotions(i).at(j).get('startDate')?.value;
    if (startDate) {
      const nextDay = new Date(startDate);
      nextDay.setDate(nextDay.getDate() + 1);
      this.getPromotions(i).at(j).get('endDate')?.setValue('');
    }
  }
  getMinEndDate(i: number, j: number): string {
    const startDate = this.getPromotions(i).at(j).get('startDate')?.value;
    if (startDate) {
      const nextDay = new Date(startDate);
      nextDay.setDate(nextDay.getDate() + 1);
      return nextDay.toISOString().split('T')[0];
    }
    return this.today;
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
                      sku: [
                        { value: size.sku, disabled: true },
                        Validators.required,
                      ],
                      price: [
                        size.price,
                        [
                          Validators.required,
                          Validators.pattern(/^\d+(\.\d+)?$/),
                        ],
                      ],
                      sizeId: [size.sizeId],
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
            } else if (key === 'shippings') {
              return this.fb.group({
                shippingId: [item.shippingId],
                name: [item.name, Validators.required],

                governorates: this.fb.array(
                  item.governorates?.map((gov: any) =>
                    this.fb.group({
                      governorateId: [gov.governorateId],
                      name: [gov.name, Validators.required],
                      cost: [gov.cost, Validators.required],
                      time: [gov.time, Validators.required],
                    })
                  ) || []
                ),
              });
            }
            return this.fb.group(item);
          })
        );
      } else if (key === 'sizeType') {
        formControls[key] = this.fb.control({
          value: data[key],
          disabled: true,
        });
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

    this.productService.addProduct(formData).subscribe({
      next: (response) => {
        console.log(response);
        this.restForm();
      },
    });
  }

  updateProduct() {
    // const formData = new FormData();
    // formData.append('product', JSON.stringify(this.productForm.getRawValue()));
    // Array.from(this.selectedFiles).forEach((file) => {
    //   formData.append('images', file);
    // });
    saveChangeDialog().then((result: any) => {
      if (result.isConfirmed) {
        this.productService
          .updateProduct(this.productForm.getRawValue())
          .subscribe({
            next: (response) => {
              console.log(response);
            },
          });
      }
    });
  }
  onSubmit() {
    console.log(this.productForm.getRawValue());
    if (this.selectedFiles.length === 0 && !this.id) {
      this.isImages = false;
    }
    if (this.productForm.invalid) {
      this.productForm.markAllAsTouched();
      return;
    } else if (this.productForm.valid) {
      if (this.id) {
        this.updateProduct();
      } else if (this.selectedFiles.length > 0) {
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
}
