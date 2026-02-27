📌 API de Gerenciamento de Tarefas

API REST desenvolvida com Spring Boot para gerenciamento de tarefas de projetos internos.

🚀 Tecnologias Utilizadas

☕ Java

🌱 Spring Boot

🔁 REST API

📦 Maven

🧪 Insomnia (para testes)

📂 Estrutura do Projeto
src/main/java
├── model
│     └── Tarefa.java
├── controller
│     └── TarefaController.java
└── TarefasApplication.java
📌 Modelo da Tarefa

Cada tarefa possui:

titulo (String)

descricao (String)

prioridade (int)

As tarefas são armazenadas em memória utilizando:

List<Tarefa> tarefas = new ArrayList<>();

⚠️ Não utiliza banco de dados.

🔥 Endpoints da API

Base URL:

http://localhost:8080/tarefas
1️⃣ Cadastrar nova tarefa
➜ POST /tarefas
Body (JSON)
{
"titulo": "Estudar Spring",
"descricao": "Revisar Controllers e Anotações",
"prioridade": 1
}
2️⃣ Listar todas as tarefas
➜ GET /tarefas

Retorna a lista completa em formato JSON.

3️⃣ Buscar tarefa por índice
➜ GET /tarefas/{indice}

Exemplo:

GET /tarefas/0

Retorna a tarefa da posição informada na lista.

4️⃣ Atualizar tarefa
➜ PUT /tarefas/{indice}

Substitui completamente a tarefa da posição informada.

Body (JSON)
{
"titulo": "Estudar Spring Boot",
"descricao": "Revisar API REST completa",
"prioridade": 2
}
5️⃣ Remover tarefa
➜ DELETE /tarefas/{indice}

Remove a tarefa correspondente ao índice informado.

🛠 Regras Técnicas Aplicadas

✔ Utilização de Spring Boot
✔ Classe modelo Tarefa
✔ Classe TarefaController
✔ Uso de List<Tarefa> com ArrayList
✔ Uso de @RequestBody
✔ Uso de @PathVariable
✔ Não utiliza banco de dados
✔ Não utiliza ResponseEntity

🧪 Testes

Todos os endpoints foram testados utilizando o Insomnia, garantindo:

Cadastro correto

Listagem correta

Atualização correta

Remoção correta