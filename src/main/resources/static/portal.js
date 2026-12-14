// Convert the three different response formats to plain text.
function resultText(path, body) {
  if (path === "/demo") {
    // Runs JS commands and returns the evaluated result
    return eval(body);
  }
}

  if (path === "/demo/sql") {
    const students = JSON.parse(body);
    if (students.length === 0) return "No matching student found.";
    return students.map(student =>
      [student.name, "USN " + student.usn, "Age " + student.age, "ID " + student.id].join(" · ")
    ).join("\n");
  }

  return body || "This file is empty.";
}

async function submitRequest(event) {
  event.preventDefault();
  const form = event.currentTarget;
  const button = form.querySelector("button");
  const output = form.querySelector("output");
  const url = new URL(form.action);
  url.searchParams.set("name", form.elements.name.value);

  button.disabled = true;
  output.classList.remove("error");
  output.textContent = "Loading…";
  const start = performance.now();
  let response;

  try {
    response = await fetch(url, { cache: "no-store" });
    const body = await response.text();

    if (response.ok) {
      output.textContent = resultText(url.pathname, body);
    } else {
      output.classList.add("error");
      output.textContent = response.status === 403
        ? "The server rejected this request. Check your input and try again."
        : "The server could not complete this request. Check the details and try again.";
    }
  } catch {
    output.classList.add("error");
    output.textContent = response
      ? "Could not read the server response."
      : "Could not reach the server. Please try again.";
  } finally {
    const details = document.createElement("small");
    const status = response ? "HTTP " + response.status : "No response";
    details.textContent = status + " · " + Math.round(performance.now() - start) + " ms";
    output.append(details);
    button.disabled = false;
  }
}

for (const form of document.forms) {
  form.addEventListener("submit", submitRequest);
}
