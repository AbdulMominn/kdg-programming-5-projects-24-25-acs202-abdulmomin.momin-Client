document.addEventListener('DOMContentLoaded', () => {
    // Fetch all forms to apply Bootstrap validation styles
    const forms = document.querySelectorAll('.MovieForm, .ActorForm');
    forms.forEach(form => {
        form.addEventListener('submit', event => {
            if (!form.checkValidity()) {
                event.preventDefault(); // Prevent submission
                event.stopPropagation(); // Stop propagation
            }
            form.classList.add('was-validated'); // Apply validation styles
        }, false);
    });
});
