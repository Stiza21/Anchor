(function() {
    'use strict';

    const emailInput = document.getElementById('email');
    const passwordInput = document.getElementById('password');
    const togglePasswordBtn = document.querySelector('.toggle-password');

    function updateField(input, isValid, message) {
        const formGroup = input.closest('.form-group');
        const errorMsg = formGroup.querySelector('.message-error');
        const successMsg = formGroup.querySelector('.message-success');
        const errorIcon = formGroup.querySelector('.error-icon');
        const successIcon = formGroup.querySelector('.success-icon');

        errorMsg.classList.add('hidden');
        successMsg.classList.add('hidden');
        errorIcon.classList.add('hidden');
        successIcon.classList.add('hidden');

        if (isValid) {
            input.setAttribute('data-state', 'success');
            successMsg.classList.remove('hidden');
            successIcon.classList.remove('hidden');
        } else if (message) {
            input.setAttribute('data-state', 'error');
            errorMsg.classList.remove('hidden');
            errorMsg.querySelector('.message-text').textContent = message;
            errorIcon.classList.remove('hidden');
        } else {
            input.setAttribute('data-state', 'default');
        }
    }

    function validateEmailField() {
        const value = emailInput.value.trim();
        if (!value) {
            updateField(emailInput, false, 'Email cannot be empty');
            return false;
        }

        updateField(emailInput, true);
        return true;
    }

    function validatePasswordField() {
        const value = passwordInput.value;
        if (!value) {
            updateField(passwordInput, false, 'Password cannot be empty');
            return false;
        }
        if (value.length < 6) {
            updateField(passwordInput, false, 'Password must be at least 6 characters');
            return false;
        }
        updateField(passwordInput, true);
        return true;
    }

    togglePasswordBtn.addEventListener('click', function() {
        const type = passwordInput.type === 'password' ? 'text' : 'password';
        passwordInput.type = type;

        const showIcon = this.querySelector('.show-icon');
        const hideIcon = this.querySelector('.hide-icon');
        showIcon.classList.toggle('hidden');
        hideIcon.classList.toggle('hidden');
    });

    emailInput.addEventListener('blur', function() {
        validateEmailField();
    });

    passwordInput.addEventListener('blur', function() {
        validatePasswordField();
    });
})();