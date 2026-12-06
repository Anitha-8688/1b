const API = "https://jsonplaceholder.typicode.com/users";

const form = document.getElementById("contactForm");
const list = document.getElementById("contactList");

// Load existing users
async function fetchContacts() {
  const res = await fetch(API);
  const users = await res.json();
  render(users);
}

// Handle form submission
form.addEventListener("submit", async (e) => {
  e.preventDefault();

  const data = Object.fromEntries(new FormData(form));

  const res = await fetch(API, {
    method: "POST",
    headers: {
      "Content-Type": "application/json"
    },
    body: JSON.stringify(data)
  });

  const created = await res.json();

  list.insertAdjacentHTML(
    "beforeend",
    `<li>${created.name} — ${created.email}</li>`
  );

  form.reset();
});

// Display users
function render(users) {
  list.innerHTML = users
    .map(u => `<li>${u.name} — ${u.email}</li>`)
    .join("");
}

fetchContacts();