document.addEventListener('DOMContentLoaded', () => {
  const mobileToggle = document.getElementById('mobileToggle');
  const navLinks = document.getElementById('navLinks');

  if (mobileToggle && navLinks) {
    mobileToggle.addEventListener('click', () => {
      navLinks.classList.toggle('is-open');
    });
  }

  document.querySelectorAll('.alert-success.show').forEach((alert) => {
    setTimeout(() => alert.classList.remove('show'), 2800);
  });

  document.querySelectorAll('.edit-paper-btn').forEach((button) => {
    button.addEventListener('click', () => {
      const paperId = document.getElementById('paperId');
      const paperTitle = document.getElementById('paperTitle');
      const paperLink = document.getElementById('paperLink');
      const paperFormTitle = document.getElementById('paperFormTitle');

      if (!paperId || !paperTitle || !paperLink || !paperFormTitle) return;

      paperId.value = button.dataset.id || '';
      paperTitle.value = button.dataset.title || '';
      paperLink.value = button.dataset.link || '';
      paperFormTitle.textContent = 'Editar paper';
      paperTitle.focus();
    });
  });

  const cancelEditBtn = document.getElementById('cancelEditBtn');
  const paperForm = document.getElementById('paperForm');
  if (cancelEditBtn && paperForm) {
    cancelEditBtn.addEventListener('click', () => {
      paperForm.reset();
      document.getElementById('paperId').value = '';
      document.getElementById('paperFormTitle').textContent = 'Agregar paper';
    });
  }

  document.querySelectorAll('.remove-social-btn').forEach((button) => {
    button.addEventListener('click', () => {
      const row = button.closest('.social-field-row');
      if (row) row.remove();
    });
  });

  const passwordModal = document.getElementById('passwordModal');
  const openPasswordModalBtn = document.getElementById('openPasswordModalBtn');
  const closePasswordModalBtn = document.getElementById('closePasswordModalBtn');
  const cancelPasswordModalBtn = document.getElementById('cancelPasswordModalBtn');

  const openPasswordModal = () => {
    if (!passwordModal) return;
    passwordModal.classList.add('is-open');
    passwordModal.setAttribute('aria-hidden', 'false');
    document.body.classList.add('modal-open');

    const firstInput = passwordModal.querySelector('input');
    if (firstInput) firstInput.focus();
  };

  const closePasswordModal = () => {
    if (!passwordModal) return;
    passwordModal.classList.remove('is-open');
    passwordModal.setAttribute('aria-hidden', 'true');
    document.body.classList.remove('modal-open');
    if (openPasswordModalBtn) openPasswordModalBtn.focus();
  };

  if (openPasswordModalBtn) {
    openPasswordModalBtn.addEventListener('click', openPasswordModal);
  }

  [closePasswordModalBtn, cancelPasswordModalBtn].forEach((button) => {
    if (button) button.addEventListener('click', closePasswordModal);
  });

  if (passwordModal) {
    passwordModal.addEventListener('click', (event) => {
      if (event.target === passwordModal) closePasswordModal();
    });
  }

  document.addEventListener('keydown', (event) => {
    if (event.key === 'Escape' && passwordModal?.classList.contains('is-open')) {
      closePasswordModal();
    }
  });

});
