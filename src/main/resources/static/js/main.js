let currentSchema = 'public';

document.addEventListener('DOMContentLoaded', () => {
    const schemaSelect = document.getElementById('schema-select');
    const currentTableTitle = document.getElementById('current-table-title');
    const container = document.getElementById('table-container');
    const logoutBtn = document.getElementById('logout-btn');

    // Событие смены схемы
    schemaSelect.addEventListener('change', (e) => {
        currentSchema = e.target.value;
        currentTableTitle.textContent = 'Выберите таблицу';
        container.innerHTML = '';
        loadTables(currentSchema);
    });

    // Обработчик выхода из БД
    logoutBtn.addEventListener('click', async () => {
        try {
            await fetch('/dbmanagment/disconnect', { method: 'POST' });
        } catch (error) {
            console.error('Ошибка при отключении:', error);
        } finally {
            window.location.replace('/index.html');
        }
    });

    loadSchemas();
});

async function handleApiError(response, container) {
    if (response.status === 401) {
        window.location.href = '/index.html';
        return;
    }

    let message = `Ошибка сервера: ${response.status}`;
    try {
        const errData = await response.json();
        if (errData && errData.message) {
            message = errData.message;
        }
    } catch (_) {
        // На случай пустого тела ответа
    }

    container.textContent = message;
}

async function loadSchemas() {
    const schemaSelect = document.getElementById('schema-select');
    const container = document.getElementById('table-container');

    try {
        const response = await fetch('/dbmanagment/schemas');

        if (!response.ok) {
            await handleApiError(response, container);
            return;
        }

        const rawSchemas = await response.json();
        // Убираем возможные дубликаты, если бэкенд вернул повторяющиеся имена
        const schemas = [...new Set(rawSchemas)];

        schemaSelect.innerHTML = '';
        schemas.forEach(schema => {
            const option = document.createElement('option');
            option.value = schema;
            option.textContent = schema;
            schemaSelect.appendChild(option);
        });

        // Выбор стартовой схемы
        if (schemas.includes('public')) {
            currentSchema = 'public';
        } else if (schemas.length > 0) {
            currentSchema = schemas[0];
        }

        schemaSelect.value = currentSchema;
        await loadTables(currentSchema);

    } catch (error) {
        console.error('Ошибка при загрузке схем:', error);
        window.location.href = '/index.html';
    }
}

async function loadTables(schema) {
    const tablesList = document.getElementById('tables-list');
    const currentTableTitle = document.getElementById('current-table-title');
    const container = document.getElementById('table-container');

    // Очищаем старый список таблиц при переключении схемы
    tablesList.innerHTML = '';

    try {
        const response = await fetch('/dbmanagment/tables?schema=' + encodeURIComponent(schema));

        if (!response.ok) {
            await handleApiError(response, container);
            return;
        }

        const tables = await response.json();

        tables.forEach(tableName => {
            const li = document.createElement('li');
            li.textContent = tableName;

            li.addEventListener('click', async () => {
                // Подсветка активной таблицы
                document.querySelectorAll('#tables-list li').forEach(item => {
                    item.classList.remove('active');
                });
                li.classList.add('active');

                // Обновление заголовка и очистка старой таблицы
                currentTableTitle.textContent = tableName;
                container.innerHTML = '';

                // Запрос данных с учётом выбранной схемы
                try {
                    const url = '/dbmanagment/tables/' + encodeURIComponent(tableName) + '?schema=' + encodeURIComponent(currentSchema);
                    const dataResponse = await fetch(url);

                    if (!dataResponse.ok) {
                        await handleApiError(dataResponse, container);
                        return;
                    }

                    const rows = await dataResponse.json();
                    renderTable(rows);
                } catch (err) {
                    console.error('Ошибка запроса строк:', err);
                    container.textContent = 'Ошибка соединения при загрузке таблицы';
                }
            });

            tablesList.appendChild(li);
        });

    } catch (error) {
        console.error('Ошибка при загрузке таблиц:', error);
        window.location.href = '/index.html';
    }
}

function renderTable(rows) {
    const container = document.getElementById('table-container');

    if (rows.length === 0) {
        container.textContent = 'В таблице нет данных';
        return;
    }

    const columns = Object.keys(rows[0]);
    const table = document.createElement('table');
    const thead = document.createElement('thead');
    const headerRow = document.createElement('tr');

    columns.forEach(colName => {
        const th = document.createElement('th');
        th.textContent = colName;
        headerRow.appendChild(th);
    });

    thead.appendChild(headerRow);
    table.appendChild(thead);

    const tbody = document.createElement('tbody');

    rows.forEach(row => {
        const tr = document.createElement('tr');

        columns.forEach(colName => {
            const td = document.createElement('td');
            td.textContent = row[colName] ?? 'NULL';
            tr.appendChild(td);
        });

        tbody.appendChild(tr);
    });

    table.appendChild(tbody);
    container.appendChild(table);
}
