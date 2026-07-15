document.addEventListener("DOMContentLoaded", () => {
  const compareBtn = document.getElementById("compareBtn");
  const checkboxes = document.querySelectorAll(".compare-checkbox");

  checkboxes.forEach(cb => {
    cb.addEventListener("change", () => {
      const selected = document.querySelectorAll(".compare-checkbox:checked");
      compareBtn.disabled = selected.length < 2;
    });
  });

  compareBtn.addEventListener("click", () => {
    const selectedIds = Array.from(document.querySelectorAll(".compare-checkbox:checked"))
      .map(cb => cb.value)
      .join(",");
    if (selectedIds.length > 0) {
      window.location.href = `/compare?ids=${selectedIds}`;
    }
  });
});
