import Swal from 'sweetalert2';

export function deleteDialog() {
  const swalWithBootstrapButtons = Swal.mixin({
    customClass: {
      confirmButton: 'btn btn-success',
      cancelButton: 'btn btn-danger',
    },
    buttonsStyling: false,
  });
  return swalWithBootstrapButtons.fire({
    title: 'Are you sure?',
    text: "You won't be able to revert this!",
    icon: 'warning',
    showCancelButton: true,
    confirmButtonText: 'Yes, delete it!',
    cancelButtonText: 'No, cancel!',
    reverseButtons: true,
  });
}

export function successDialog() {
  return Swal.fire({
    icon: 'success',
    title: 'Your work has been saved',
    showConfirmButton: false,
  });
}

export function saveChangeDialog() {
  return Swal.fire({
    title: 'Do you want to save the changes?',
    showDenyButton: true,
    showCancelButton: false,
    confirmButtonText: 'Save',
    denyButtonText: `Don't save`,
    customClass: {
      popup: 'update-alert',
    },
  });
}
