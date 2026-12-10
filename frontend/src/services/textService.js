import { request } from "./apiClient";

export async function getTexts() {

  return request("/texts");
}

export const createText = (content) =>
  request("/texts", {
    method: "POST",
    body: JSON.stringify({ content }),
  });

export const deleteText = (id) =>
  request(`/texts/${id}`, {
    method: "DELETE",
  });