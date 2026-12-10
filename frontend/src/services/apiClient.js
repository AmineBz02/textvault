const API_URL = import.meta.env.VITE_API_URL;

export async function request(endpoint, options = {}) {
  const response = await fetch(`${API_URL}${endpoint}`, {
    headers: {
      "Content-Type": "application/json",
      ...options.headers,
    },
    ...options,
  });

  if (!response.ok) {
    const error = await response.json().catch(() => null);

    throw new Error(
      error?.message || `Request failed: ${response.status}`
    );
  }

  if (response.status === 204) return null;

  return response.json();
}