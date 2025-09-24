document.getElementById('loginForm').addEventListener('submit', async (event) => {
    event.preventDefault();

    const username = document.getElementById('username').value;
    const password = document.getElementById('password').value;
    const role = document.getElementById('role').value;
    const messageElement = document.getElementById('message');

    const url = `/api/${role}/login`;
    const data = {
        id: role === 'admin' ? null : username,
        username: role === 'admin' ? username : null,
        password: password
    };

    try {
        const response = await fetch(url, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(data)
        });

        if (response.ok) {
            messageElement.textContent = 'Login successful!';

            // --- Updated Redirection Logic ---
            if (role === 'admin') {
                // Admin login returns a simple string, so we don't need to parse JSON.
                window.location.href = `/admin-dashboard`;
            } else if (role === 'student' || role === 'teacher') {
                // Student and Teacher logins return a JSON object, which we need to parse.
                const user = await response.json();
                window.location.href = `/${role}-dashboard?id=${user.id}`;
            }

        } else {
            const error = await response.text();
            messageElement.textContent = `Login failed: ${error}`;
        }
    } catch (error) {
        messageElement.textContent = 'An error occurred. Please try again.';
        console.error('Error:', error);
    }
});