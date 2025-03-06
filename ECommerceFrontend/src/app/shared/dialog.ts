import Swal from 'sweetalert2';

export function deleteDialog(text?: any) {
  const swalWithBootstrapButtons = Swal.mixin({
    customClass: {
      confirmButton: 'btn btn-success',
      cancelButton: 'btn btn-danger',
    },
    buttonsStyling: false,
  });
  return swalWithBootstrapButtons.fire({
    title: 'Are you sure?',
    text: text || " You won't be able to revert this!",
    icon: 'warning',
    showCancelButton: true,
    confirmButtonText: 'Yes, delete it!',
    cancelButtonText: 'No, cancel!',
    reverseButtons: true,
  });
}

export function successDialog(message: string) {
  return Swal.fire({
    toast: true,
    position: 'top',
    icon: 'success',
    title: message,

    timer: 2000,
    showConfirmButton: false,
    timerProgressBar: true,

    willOpen: () => {
      const swalPopup = document.querySelector(
        '.swal2-container'
      ) as HTMLElement;
      if (swalPopup) {
        swalPopup.style.zIndex = '1000';
      }
    },
  });
}
