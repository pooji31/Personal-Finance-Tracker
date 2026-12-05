// Global Application State
const API_BASE = '/api';
let authHeader = localStorage.getItem('authHeader') || null;
let currentUsername = localStorage.getItem('username') || null;
let currentTransactionsMap = new Map(); // Stores active transactions for fast modal lookup

// DOM Elements
const authContainer = document.getElementById('authContainer');
const dashboardContainer = document.getElementById('dashboardContainer');
const userInfo = document.getElementById('userInfo');
const loggedInUsername = document.getElementById('loggedInUsername');
const alertBox = document.getElementById('alertBox');

const loginForm = document.getElementById('loginForm');
const registerForm = document.getElementById('registerForm');
const loginTab = document.getElementById('loginTab');
const registerTab = document.getElementById('registerTab');
const logoutBtn = document.getElementById('logoutBtn');

const addIncomeForm = document.getElementById('addIncomeForm');
const addExpenseForm = document.getElementById('addExpenseForm');
const transactionTableBody = document.getElementById('transactionTableBody');

// Metric Elements
const totalIncomeEl = document.getElementById('totalIncome');
const totalExpensesEl = document.getElementById('totalExpenses');
const netBalanceEl = document.getElementById('netBalance');

// Modal Elements
const editModal = document.getElementById('editModal');
const closeModalBtn = document.getElementById('closeModalBtn');
const cancelEditBtn = document.getElementById('cancelEditBtn');
const editTransactionForm = document.getElementById('editTransactionForm');
const editIdInput = document.getElementById('editId');
const editTypeInput = document.getElementById('editType');
const modalTitle = document.getElementById('modalTitle');
const editField1Label = document.getElementById('editField1Label');
const editField1Input = document.getElementById('editField1');
const editField2Label = document.getElementById('editField2Label');
const editField2TextInput = document.getElementById('editField2Text');
const editCategorySelect = document.getElementById('editCategorySelect');
const editAmountInput = document.getElementById('editAmount');
const editDateInput = document.getElementById('editDate');

// Initialize Application
document.addEventListener('DOMContentLoaded', () => {
    initDefaultDates();
    checkAuthState();
    setupEventListeners();
});

// Set default form date inputs to today's date
function initDefaultDates() {
    const today = new Date().toISOString().split('T')[0];
    document.getElementById('incomeDate').value = today;
    document.getElementById('expenseDate').value = today;
}

// Check if user is logged in
function checkAuthState() {
    if (authHeader && currentUsername) {
        authContainer.classList.add('hidden');
        dashboardContainer.classList.remove('hidden');
        userInfo.classList.remove('hidden');
        loggedInUsername.textContent = currentUsername;
        loadDashboardData();
    } else {
        authContainer.classList.remove('hidden');
        dashboardContainer.classList.add('hidden');
        userInfo.classList.add('hidden');
    }
}

// Event Listeners Setup
function setupEventListeners() {
    // Auth Tab Toggles
    loginTab.addEventListener('click', () => {
        loginTab.classList.add('active');
        registerTab.classList.remove('active');
        loginForm.classList.remove('hidden');
        registerForm.classList.add('hidden');
    });

    registerTab.addEventListener('click', () => {
        registerTab.classList.add('active');
        loginTab.classList.remove('active');
        registerForm.classList.remove('hidden');
        loginForm.classList.add('hidden');
    });

    // Form Submissions
    registerForm.addEventListener('submit', handleRegister);
    loginForm.addEventListener('submit', handleLogin);
    logoutBtn.addEventListener('click', handleLogout);
    addIncomeForm.addEventListener('submit', handleAddIncome);
    addExpenseForm.addEventListener('submit', handleAddExpense);

    // Modal Close Listeners
    closeModalBtn.addEventListener('click', closeEditModal);
    cancelEditBtn.addEventListener('click', closeEditModal);
    editTransactionForm.addEventListener('submit', handleUpdateTransaction);
}

// Display Toast Alert Banner
function showAlert(message, type = 'success') {
    alertBox.textContent = message;
    alertBox.className = `alert ${type}`;
    alertBox.classList.remove('hidden');
    setTimeout(() => {
        alertBox.classList.add('hidden');
    }, 4000);
}

// Helper: Perform authenticated API fetch requests
async function fetchWithAuth(url, options = {}) {
    if (!options.headers) {
        options.headers = {};
    }
    options.headers['Authorization'] = authHeader;
    options.headers['Content-Type'] = 'application/json';

    const response = await fetch(url, options);

    if (response.status === 401) {
        showAlert('Session expired or invalid credentials. Please log in again.', 'error');
        handleLogout();
        throw new Error('Unauthorized');
    }

    return response;
}

// --- AUTHENTICATION HANDLERS ---

async function handleRegister(e) {
    e.preventDefault();
    const username = document.getElementById('regUsername').value.trim();
    const email = document.getElementById('regEmail').value.trim();
    const password = document.getElementById('regPassword').value;

    try {
        const response = await fetch(`${API_BASE}/auth/register`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ username, email, password })
        });

        const data = await response.json();

        if (response.ok) {
            showAlert('Registration successful! Please log in.', 'success');
            registerForm.reset();
            loginTab.click();
        } else {
            const errorMsg = data.message || (data.validationErrors ? Object.values(data.validationErrors).join(', ') : 'Registration failed');
            showAlert(errorMsg, 'error');
        }
    } catch (err) {
        showAlert('Error connecting to server. Ensure backend is running.', 'error');
    }
}

async function handleLogin(e) {
    e.preventDefault();
    const username = document.getElementById('loginUsername').value.trim();
    const password = document.getElementById('loginPassword').value;

    const credentials = btoa(`${username}:${password}`);
    const tempAuthHeader = `Basic ${credentials}`;

    try {
        const response = await fetch(`${API_BASE}/summary`, {
            headers: { 'Authorization': tempAuthHeader }
        });

        if (response.ok) {
            authHeader = tempAuthHeader;
            currentUsername = username;
            localStorage.setItem('authHeader', authHeader);
            localStorage.setItem('username', currentUsername);
            
            showAlert(`Welcome back, ${username}!`, 'success');
            loginForm.reset();
            checkAuthState();
        } else {
            showAlert('Invalid username or password.', 'error');
        }
    } catch (err) {
        showAlert('Failed to connect to backend server.', 'error');
    }
}

function handleLogout() {
    authHeader = null;
    currentUsername = null;
    localStorage.removeItem('authHeader');
    localStorage.removeItem('username');
    checkAuthState();
    showAlert('Logged out successfully.', 'success');
}

// --- DASHBOARD DATA HANDLERS ---

async function loadDashboardData() {
    await Promise.all([loadSummary(), loadTransactions()]);
}

async function loadSummary() {
    try {
        const response = await fetchWithAuth(`${API_BASE}/summary`);
        if (response.ok) {
            const data = await response.json();
            totalIncomeEl.textContent = `₹${data.totalIncome.toFixed(2)}`;
            totalExpensesEl.textContent = `₹${data.totalExpenses.toFixed(2)}`;
            netBalanceEl.textContent = `₹${data.balance.toFixed(2)}`;
        }
    } catch (err) {
        console.error('Error loading summary:', err);
    }
}

async function loadTransactions() {
    try {
        const [incomeRes, expenseRes] = await Promise.all([
            fetchWithAuth(`${API_BASE}/income`),
            fetchWithAuth(`${API_BASE}/expenses`)
        ]);

        if (incomeRes.ok && expenseRes.ok) {
            const incomes = await incomeRes.json();
            const expenses = await expenseRes.json();

            const taggedIncomes = incomes.map(item => ({ ...item, type: 'INCOME' }));
            const taggedExpenses = expenses.map(item => ({ ...item, type: 'EXPENSE' }));

            const allTransactions = [...taggedIncomes, ...taggedExpenses].sort(
                (a, b) => new Date(b.date) - new Date(a.date)
            );

            currentTransactionsMap.clear();
            allTransactions.forEach(t => currentTransactionsMap.set(`${t.type}_${t.id}`, t));

            renderTransactionTable(allTransactions);
        }
    } catch (err) {
        console.error('Error loading transactions:', err);
    }
}

function renderTransactionTable(transactions) {
    transactionTableBody.innerHTML = '';

    if (transactions.length === 0) {
        transactionTableBody.innerHTML = `
            <tr>
                <td colspan="6" class="text-center">No transactions recorded yet.</td>
            </tr>
        `;
        return;
    }

    transactions.forEach(item => {
        const isIncome = item.type === 'INCOME';
        const row = document.createElement('tr');

        row.innerHTML = `
            <td><span class="badge ${isIncome ? 'badge-income' : 'badge-expense'}">${item.type}</span></td>
            <td>${isIncome ? item.source : item.description}</td>
            <td>${isIncome ? (item.description || 'Income') : item.category}</td>
            <td style="font-weight: 600; color: ${isIncome ? '#34d399' : '#f87171'}">
                ${isIncome ? '+' : '-'}₹${item.amount.toFixed(2)}
            </td>
            <td>${item.date}</td>
            <td style="white-space: nowrap;">
                <button class="btn btn-primary btn-sm" style="margin-right: 6px;" onclick="openEditModal('${item.id}', '${item.type}')">Edit</button>
                <button class="btn btn-danger btn-sm" onclick="deleteTransaction('${item.id}', '${item.type}')">Delete</button>
            </td>
        `;
        transactionTableBody.appendChild(row);
    });
}

// --- ADD TRANSACTION HANDLERS ---

async function handleAddIncome(e) {
    e.preventDefault();
    const source = document.getElementById('incomeSource').value.trim();
    const amount = parseFloat(document.getElementById('incomeAmount').value);
    const date = document.getElementById('incomeDate').value;
    const description = document.getElementById('incomeDescription').value.trim();

    try {
        const response = await fetchWithAuth(`${API_BASE}/income`, {
            method: 'POST',
            body: JSON.stringify({ source, amount, date, description })
        });

        if (response.ok) {
            showAlert('Income added successfully!', 'success');
            addIncomeForm.reset();
            initDefaultDates();
            loadDashboardData();
        } else {
            const data = await response.json();
            showAlert(data.message || 'Failed to add income', 'error');
        }
    } catch (err) {
        showAlert('Error adding income.', 'error');
    }
}

async function handleAddExpense(e) {
    e.preventDefault();
    const description = document.getElementById('expenseDescription').value.trim();
    const amount = parseFloat(document.getElementById('expenseAmount').value);
    const category = document.getElementById('expenseCategory').value;
    const date = document.getElementById('expenseDate').value;

    try {
        const response = await fetchWithAuth(`${API_BASE}/expenses`, {
            method: 'POST',
            body: JSON.stringify({ description, amount, category, date })
        });

        if (response.ok) {
            showAlert('Expense added successfully!', 'success');
            addExpenseForm.reset();
            initDefaultDates();
            loadDashboardData();
        } else {
            const data = await response.json();
            showAlert(data.message || 'Failed to add expense', 'error');
        }
    } catch (err) {
        showAlert('Error adding expense.', 'error');
    }
}

// --- EDIT / UPDATE TRANSACTION HANDLERS ---

function openEditModal(id, type) {
    const item = currentTransactionsMap.get(`${type}_${id}`);
    if (!item) return;

    editIdInput.value = item.id;
    editTypeInput.value = item.type;
    modalTitle.textContent = `✏️ Edit ${item.type === 'INCOME' ? 'Income' : 'Expense'}`;

    if (item.type === 'INCOME') {
        editField1Label.textContent = 'Source';
        editField1Input.value = item.source;

        editField2Label.textContent = 'Description';
        editField2TextInput.classList.remove('hidden');
        editField2TextInput.value = item.description || '';
        editCategorySelect.classList.add('hidden');
    } else {
        editField1Label.textContent = 'Description';
        editField1Input.value = item.description;

        editField2Label.textContent = 'Category';
        editField2TextInput.classList.add('hidden');
        editCategorySelect.classList.remove('hidden');
        editCategorySelect.value = item.category || 'Other';
    }

    editAmountInput.value = item.amount;
    editDateInput.value = item.date;

    editModal.classList.remove('hidden');
}

function closeEditModal() {
    editModal.classList.add('hidden');
    editTransactionForm.reset();
}

async function handleUpdateTransaction(e) {
    e.preventDefault();
    const id = editIdInput.value;
    const type = editTypeInput.value;
    const isIncome = type === 'INCOME';

    const amount = parseFloat(editAmountInput.value);
    const date = editDateInput.value;

    let payload = {};
    let endpoint = '';

    if (isIncome) {
        const source = editField1Input.value.trim();
        const description = editField2TextInput.value.trim();
        payload = { source, amount, date, description };
        endpoint = `${API_BASE}/income/${id}`;
    } else {
        const description = editField1Input.value.trim();
        const category = editCategorySelect.value;
        payload = { description, amount, category, date };
        endpoint = `${API_BASE}/expenses/${id}`;
    }

    try {
        const response = await fetchWithAuth(endpoint, {
            method: 'PUT',
            body: JSON.stringify(payload)
        });

        if (response.ok) {
            showAlert(`${isIncome ? 'Income' : 'Expense'} updated successfully!`, 'success');
            closeEditModal();
            loadDashboardData();
        } else {
            const data = await response.json();
            showAlert(data.message || 'Failed to update record', 'error');
        }
    } catch (err) {
        showAlert('Error updating record.', 'error');
    }
}

// --- DELETE TRANSACTION HANDLER ---

async function deleteTransaction(id, type) {
    if (!confirm(`Are you sure you want to delete this ${type.toLowerCase()} record?`)) {
        return;
    }

    const endpoint = type === 'INCOME' ? `${API_BASE}/income/${id}` : `${API_BASE}/expenses/${id}`;

    try {
        const response = await fetchWithAuth(endpoint, { method: 'DELETE' });

        if (response.ok) {
            showAlert(`${type === 'INCOME' ? 'Income' : 'Expense'} record deleted!`, 'success');
            loadDashboardData();
        } else {
            showAlert('Failed to delete transaction.', 'error');
        }
    } catch (err) {
        showAlert('Error deleting record.', 'error');
    }
}
