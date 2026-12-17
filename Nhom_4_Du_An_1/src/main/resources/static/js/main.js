document.addEventListener('DOMContentLoaded', function () {
  // Chan so luong am hoac bang 0 trong form them gio hang
  document.querySelectorAll('form.buy-form').forEach(function (form) {
    form.addEventListener('submit', function (event) {
      const quantity = form.querySelector('input[name="quantity"]');
      if (quantity && Number(quantity.value) < 1) {
        event.preventDefault();
        alert('Số lượng phải lớn hơn 0.');
      }
    });
  });
});
