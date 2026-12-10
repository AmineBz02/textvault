const API_URL = "http://localhost:8080/api/texts";

export async function getTexts() {
  const response = await fetch(API_URL);

  if (!response.ok) {
    throw new Error("Failed to fetch texts");
  }

  return response.json();
}

export async function createText(content) {
  const response = await fetch(API_URL, {
    method: "POST",
    headers: {
      "Content-Type": "application/json",
    },
    body: JSON.stringify({ content }),
  });

  if (!response.ok) {
    throw new Error("Failed to save text");
  }

  return response.json();
}