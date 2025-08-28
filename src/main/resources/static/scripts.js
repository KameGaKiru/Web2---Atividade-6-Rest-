// Envia formulários com atributo submitter="URL METODO"
document.querySelectorAll("form[submitter]").forEach(form => {
  form.addEventListener("submit", async event => {
    event.preventDefault();
    const [url, metodo] = form.getAttribute("submitter").split(" ");
    const formData = new FormData(form);
    const dados = {};
    for (const [k, v] of formData) dados[k] = v;
    await fetch(url, {
      method: metodo,
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(dados)
    });
    form.reset();
    location.reload();
  });
});

// Função para carregar cards/listas de Pães
async function carregar(url, containerId, tipo) {
  const res = await fetch(url);
  const items = await res.json();
  const container = document.getElementById(containerId);
  container.innerHTML = "";
  items.forEach(item => {
    const div = document.createElement("div");
    div.className = tipo === "pao" ? "col" : "";
    div.innerHTML = `
      <div class="card" style="background-color:${item.cor || "#fff"}; color:#000;">
        <div class="card-body">
          <h5 class="card-title">${item.nome}</h5>
          <p class="card-text">${item.descricao}</p>
          <p>Tempo: ${item.tempoPreparoMinutos || ""} min</p>
        </div>
      </div>
    `;
    container.appendChild(div);
  });
}
