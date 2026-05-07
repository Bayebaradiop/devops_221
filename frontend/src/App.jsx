import React, { useState } from 'react';
import { TodoForm } from './components/TodoForm';
import { createTodo } from './api/todoApi';

function App() {
  const [message, setMessage] = useState('');
  const [error, setError] = useState('');

  const handleAdd = async (todo) => {
    try {
      setError('');
      const created = await createTodo(todo);
      setMessage(`Tâche créée : ${created.title}`);
    } catch (err) {
      setMessage('');
      setError("La tâche n'a pas pu être ajoutée.");
    }
  };

  return (
    <main className="min-h-screen px-4 py-8 sm:px-6 lg:px-8">
      <div className="mx-auto flex w-full max-w-3xl flex-col gap-6">
        <header className="rounded-lg border border-slate-200 bg-white/85 p-6 shadow-sm backdrop-blur">
          <p className="text-sm font-semibold uppercase text-blue-700">DevOps Todo</p>
          <h1 className="mt-2 text-3xl font-bold text-slate-950 sm:text-4xl">Todo App</h1>
        </header>

        {message && (
          <div className="rounded-lg border border-emerald-200 bg-emerald-50 px-4 py-3 text-sm font-medium text-emerald-700">
            {message}
          </div>
        )}

        {error && (
          <div className="rounded-lg border border-red-200 bg-red-50 px-4 py-3 text-sm font-medium text-red-700">
            {error}
          </div>
        )}

        <TodoForm onAdd={handleAdd} />
      </div>
    </main>
  );
}

export default App;
