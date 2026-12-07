document.addEventListener('DOMContentLoaded', () => {
    const form = document.querySelector('.loginForm');

    form.addEventListener('submit', async (event) => {
        event.preventDefault();

        const formData = new FormData(form);
        const payload = {
            url: formData.get('url'),
            username: formData.get('username'),
            password: formData.get('password')
        };

        try {
            const response = await fetch('/dbmanagment/connect', {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json'
                },
                body: JSON.stringify(payload)
            });

            if (!response.ok) {
                let errorMessage = 'Ошибка подключения';
                try {
                    const errData = await response.json();
                    if (errData && errData.message) {
                        errorMessage = errData.message;
                    }
                } catch (_) {
                    // если сервер вернул не JSON
                }
                throw new Error(errorMessage);
            }

            window.location.href = '/main.html';

        } catch (error) {
            console.error('Ошибка при отправке запроса:', error);
            alert(error.message);
        }
    });
});
