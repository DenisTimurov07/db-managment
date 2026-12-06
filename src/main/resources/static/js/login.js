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
            const response = await fetch('http://localhost:8080/dbmanagment/connect', {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json'
                },
                body: JSON.stringify(payload)
            });

            if (!response.ok) {
                throw new Error(`Ошибка сервера: ${response.status}`);
            }

            window.location.href = '/main.html';

        } catch (error) {
            console.error('Ошибка при отправке запроса:', error);
            alert('Не удалось подключиться к базе данных. Проверьте данные.');
        }
    });
});
