const url = "http://localhost:8080/projetoPratico";

function cadastrar(){
    const jogo = {
        nome: document.getElementById("nome").value,
        categoria: document.getElementById("categoria").value,
        preco: parseFloat(document.getElementById("preco").value),
        codigo: document.getElementById("codigo").value
    };

    fetch(url, {
        method: "POST",
        headers: {"Content-Type":"application/json"},
        body: JSON.stringify(jogo)
    }).then(() => listar());
}

function listar(){
    fetch(url)
    .then(res => res.json())
    .then(dados => {
        const lista = document.getElementById("lista");
        lista.innerHTML = "";

        dados.forEach(jogo => {
            const li = document.createElement("li");
            li.innerText = `${jogo.nome} - ${jogo.categoria} - ${jogo.preco}`;
            lista.appendChild(li);
        });
    });
}

listar();