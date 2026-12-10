import { useEffect, useState } from "react";
import TextForm from "./components/TextForm";
import TextList from "./components/TextList";
import { getTexts, createText } from "./services/textService";
import "./App.css";

export default function App() {
  const [texts, setTexts] = useState([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");

  async function loadTexts() {
    setLoading(true);
    setError("");
    try {
      setTexts(await getTexts());
    } catch {
      setError("Unable to load texts.");
    } finally {
      setLoading(false);
    }
  }

  async function handleSave(content) {
    setLoading(true);
    setError("");
    try {
      await createText(content);
      await loadTexts();
    } catch {
      setError("Unable to save text.");
    } finally {
      setLoading(false);
    }
  }

  useEffect(() => {
    loadTexts();
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, []);

  return (
    <main>
      <h1>TextVault</h1>
      <p>Save your thoughts.</p>

      <TextForm onSave={handleSave} loading={loading} />

      {error && <p role="alert">{error}</p>}

      <TextList texts={texts} />
    </main>
  );
}