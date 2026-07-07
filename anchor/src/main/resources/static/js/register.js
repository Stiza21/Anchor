// Password visibility toggle functionality
document.addEventListener('DOMContentLoaded', function() {
    // Function to toggle password visibility
    function togglePasswordVisibility(inputId, toggleButton) {
        const passwordInput = document.getElementById(inputId);
        const showIcon = toggleButton.querySelector('.show-icon');
        const hideIcon = toggleButton.querySelector('.hide-icon');
        
        if (passwordInput.type === 'password') {
            passwordInput.type = 'text';
            showIcon.classList.add('hidden');
            hideIcon.classList.remove('hidden');
        } else {
            passwordInput.type = 'password';
            showIcon.classList.remove('hidden');
            hideIcon.classList.add('hidden');
        }
    }
    
    // Add event listeners to both toggle buttons
    const toggleButtons = document.querySelectorAll('.toggle-password');
    
    toggleButtons.forEach(button => {
        button.addEventListener('click', function() {
            const inputId = this.classList.contains('confirm') ? 'confirmPassword' : 'password';
            togglePasswordVisibility(inputId, this);
        });
    });
    
    // Optional: Also toggle when pressing Enter while focused on the toggle button
    toggleButtons.forEach(button => {
        button.addEventListener('keydown', function(e) {
            if (e.key === 'Enter' || e.key === ' ') {
                e.preventDefault();
                const inputId = this.classList.contains('confirm') ? 'confirmPassword' : 'password';
                togglePasswordVisibility(inputId, this);
            }
        });
    });
});