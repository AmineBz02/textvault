import { useState } from "react";

export default function TextForm({ onSave, loading }) {
  const [content, setContent] = useState("");

  async function handleSubmit(event) {
    event.preventDefault();

    if (!content.trim()) return;

    await onSave(content);
    setContent("");
  }

  return (
    <form onSubmit={handleSubmit}>
      <textarea
        value={content}
        onChange={(e) => setContent(e.target.value)}
        placeholder="Write something..."
        maxLength={5000}
        required
      />

      <button disabled={loading || !content.trim()}>
        {loading ? "Saving..." : "Save Text"}
      </button>
      
    </form>
  );
}