function getToken() {
    return localStorage.getItem('jwt');
}

function requireAuth() {
    if (!getToken()) {
        window.location.href = '/index.html';
    }
}

function decodeJwtPayload(jwt) {
    const payloadBase64 = jwt.split('.')[1];
    const normalized = payloadBase64.replace(/-/g, '+').replace(/_/g, '/');
    return JSON.parse(atob(normalized));
}

async function apiFetch(url, options = {}) {
    const response = await fetch(url, {
        ...options,
        headers: {
            'Authorization': 'Bearer ' + getToken(),
            'Content-Type': 'application/json',
            ...(options.headers || {})
        }
    });

    if (response.status === 401) {
        localStorage.removeItem('jwt');
        window.location.href = '/index.html';
        return null;
    }
    return response;
}


const userNameCache = {};

async function getUserName(userId) {
    if (userId == null) return null;
    if (userNameCache[userId]) return userNameCache[userId];

    const response = await apiFetch(`/api/users/${userId}`);
    if (!response || !response.ok) {
        return `User ${userId}`; // fallback, in case the lookup fails
    }
    const user = await response.json();
    userNameCache[userId] = user.name;
    return user.name;
}

async function resolveUserNames(userIds) {
    const uniqueIds = [...new Set(userIds.filter(id => id != null))];
    await Promise.all(uniqueIds.map(id => getUserName(id)));
}