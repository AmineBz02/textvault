export default function TextList({ texts, onDelete }) {
  if (texts.length === 0) {
    return <p>No saved texts yet.</p>;
  }

  return (
    <div>
      <h2>Saved Texts</h2>

      {texts.map((text) => (
        <article key={text.id}>
          <p>{text.content}</p>
          <small>
            {new Date(text.createdAt).toLocaleString()}
          </small>
           <button onClick={() => onDelete(text.id)}>
            Delete
          </button>
        </article>
      ))}
    </div>
  );
}