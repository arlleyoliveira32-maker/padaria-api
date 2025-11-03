// A URL base da sua API Spring Boot.
// Assumimos que a API está rodando na porta 8080.
// O endpoint de cadastro de usuário é geralmente '/api/usuarios'.
const API_URL = '/api/usuarios';

// 1. Obter a referência do formulário.
// Usamos o ID que definimos no HTML.
const cadastroForm = document.getElementById('cadastroForm');

// 2. Adicionar o "Ouvinte" de Evento (EventListener).
// Quando o formulário tentar ser "submetido" (enviado), chamamos a função.
cadastroForm.addEventListener('submit', async (event) => {

    // 3. Impedir o comportamento padrão do navegador.
    event.preventDefault();

    // 4. Capturar os valores dos campos.
    const nome = document.getElementById('nome').value;
    const email = document.getElementById('email').value;
    const senha = document.getElementById('senha').value;

    // 5. Montar o Objeto JavaScript (que será convertido para JSON).
    // IMPORTANTE: As chaves (nome, email, senha) DEVEM ser IGUAIS aos campos do DTO de Request do Spring Boot.
    const novoUsuario = {
        nome: nome,
        email: email,
        senha: senha
    };

    console.log('Dados a serem enviados:', novoUsuario); // Para debug

    // 6. Configurar e Enviar a Requisição POST (fetch).
    try {
        const response = await fetch(API_URL, {
            method: 'POST', // Método HTTP
            headers: {
                'Content-Type': 'application/json' // Informa à API que o corpo é JSON
            },
            body: JSON.stringify(novoUsuario) // Converte o objeto JS em JSON (string)
        });

        // 7. Tratar a Resposta.
        if (response.ok) { // Status 200-299. Para cadastro, Spring envia 201 Created.
            const data = await response.json();
            alert(`Usuário cadastrado com sucesso! ID: ${data.id}`);
            cadastroForm.reset();

            // NOVO PONTO: Recarrega a lista para mostrar o novo usuário
            fetchUsuarios();
        
        } else {
            // Se a API retornar um erro (ex: 400 Bad Request, 500 Internal Server Error)
            const errorData = await response.json();
            console.error('Erro na resposta da API:', errorData);

            // Exibe a mensagem de erro detalhada da API (ex: validação de campo)
            alert(`Falha no cadastro. Erro da API: ${errorData.message || response.statusText}`);
        }
    } catch (error) {
        // 8. Tratar Erros de Rede (ex: API está offline, CORS bloqueando).
        console.error('Erro de Rede:', error);
        alert('Erro de conexão. Certifique-se de que a API Spring Boot está rodando em http://localhost:8080 e que o CORS está configurado.');
    }
});


// =======================================================
// NOVAS FUNÇÕES: BUSCA E RENDERIZAÇÃO
// =======================================================

// ... (Código anterior) ...

function renderizarUsuarios(usuarios) {
    const usuariosList = document.getElementById('usuariosList');
    usuariosList.innerHTML = '';

    if (usuarios.length === 0) {
        usuariosList.innerHTML = '<li>Nenhum usuário cadastrado encontrado.</li>';
        return;
    }

    usuarios.forEach(usuario => {
        const li = document.createElement('li');

        // 1. O Novo HTML com botões
        li.innerHTML = `
            <div>
                <strong>${usuario.nome}</strong><br>
                <small>${usuario.email} (ID: ${usuario.id})</small>
            </div>
            <div class="actions">
                <button class="delete-btn" data-id="${usuario.id}">Excluir</button>
                
                <button class="edit-btn" data-id="${usuario.id}">Editar</button>
            </div>
        `;

        // 2. Adicionar o EventListener de Exclusão (logo após criar o LI)
        const deleteButton = li.querySelector(`.delete-btn`);
        deleteButton.addEventListener('click', () => {
            if (confirm(`Tem certeza que deseja excluir o usuário ${usuario.nome}?`)) {
                // Chama a nova função de exclusão
                deleteUsuario(usuario.id);
            }
        });

        // 3. Adicionar o EventListener de Edição (próxima etapa)
        const editButton = li.querySelector(`.edit-btn`);
        editButton.addEventListener('click', () => {
            // Por enquanto, apenas um log, a lógica de PUT é mais complexa.
            console.log(`Iniciando edição para o ID: ${usuario.id}`);
            // Chamaremos uma função de inicialização de edição aqui
            iniciarEdicao(usuario);
        });

        usuariosList.appendChild(li);
    });
}
// ... (Código anterior) ...


/**
 * Busca a lista de usuários na API (método GET)
 */
async function fetchUsuarios() {
    const usuariosList = document.getElementById('usuariosList');
    const mensagemLista = document.getElementById('mensagemLista');
    
    // Configura o estado inicial de carregamento
    usuariosList.innerHTML = '<li class="loading">Carregando usuários...</li>';
    mensagemLista.classList.add('hidden'); // Esconde mensagens antigas

    try {
        const response = await fetch(API_URL, {
            method: 'GET',
            headers: {
                'Content-Type': 'application/json'
            }
        });

        if (response.ok) {
            // Se a resposta for 200 OK, transforma a resposta em JSON (Array de usuários)
            const usuarios = await response.json();
            renderizarUsuarios(usuarios); // Chama a função para desenhar na tela
        } else {
            // Erro retornado pela API
            usuariosList.innerHTML = '';
            mensagemLista.textContent = `Falha ao buscar usuários. Código: ${response.status}`;
            mensagemLista.classList.remove('hidden');
        }

    } catch (error) {
        // Erro de rede (API desligada ou problema de rota)
        usuariosList.innerHTML = '';
        mensagemLista.textContent = 'Erro de conexão: API inacessível ou rota inválida.';
        mensagemLista.classList.remove('hidden');
        console.error('Erro de Rede:', error);
    }
}

// 4. Chamada Inicial: Executar a busca assim que o script carregar
// Garantimos que a lista é carregada ao abrir a página.
fetchUsuarios();

/**
 * Envia uma requisição DELETE para a API para remover um usuário.
 * @param {number} id - O ID do usuário a ser excluído.
 */
async function deleteUsuario(id) {
    // Montamos a URL completa com o ID, ex: /api/usuarios/5
    const DELETE_URL = `${API_URL}/${id}`;

    try {
        const response = await fetch(DELETE_URL, {
            method: 'DELETE',
        });

        if (response.ok || response.status === 204) {
            // 204 No Content é o retorno comum para DELETE bem-sucedido
            alert(`Usuário com ID ${id} excluído com sucesso!`);
            fetchUsuarios(); // Recarrega a lista para atualizar o Front-end
        } else {
            // Trata erros da API
            const errorData = await response.json().catch(() => ({ message: 'Erro ao excluir.' }));
            alert(`Falha ao excluir. Erro: ${errorData.message || response.statusText}`);
        }
    } catch (error) {
        console.error('Erro de Rede:', error);
        alert('Erro de conexão ao tentar excluir o usuário.');
    }
}

8.3. Implementação Simplificada da Lógica PUT (Edição)
A edição é mais complexa, pois requer um novo formulário (ou modal) para preenchimento. Para manter a didática sem criar um modal, faremos uma implementação simples de iniciarEdicao, que poderia ser expandida depois.
    Nova Função e Lógica no script.js (A ser expandida):
JavaScript
// ... (Código anterior) ...

/**
 * Lógica para iniciar a edição (PUT).
 * Em um projeto real, isso abriria um modal ou um formulário pré-preenchido.
 * @param {Object} usuario - O objeto de usuário a ser editado.
 */
function iniciarEdicao(usuario) {
    // 1. Preenchimento (Didático: usaremos o console para simplificar)
    console.log(`Preparando para editar o usuário: ${usuario.nome}`);

    // 2. Exemplo de como você obterá novos dados (em um projeto real,
    // seria através de um input ou modal do usuário)
    const novoNome = prompt(`Editar nome de ${usuario.nome}:`, usuario.nome);
    const novoEmail = prompt(`Editar e-mail de ${usuario.email}:`, usuario.email);

    if (novoNome && novoEmail) {
        // Se o usuário inseriu novos dados, chama a função PUT
        updateUsuario(usuario.id, {
            nome: novoNome,
            email: novoEmail,
            // A senha não seria atualizada por um prompt simples por segurança
            senha: usuario.senha // Manter a senha existente ou um valor dummy se necessário
        });
    } else {
        alert("Edição cancelada ou campos vazios.");
    }
}

/**
 * Envia uma requisição PUT para a API para atualizar um usuário.
 */
async function updateUsuario(id, dadosAtualizados) {
    const UPDATE_URL = `${API_URL}/${id}`;

    try {
        const response = await fetch(UPDATE_URL, {
            method: 'PUT',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(dadosAtualizados)
        });

        if (response.ok) {
            alert(`Usuário ID ${id} atualizado com sucesso!`);
            fetchUsuarios(); // Recarrega a lista
        } else {
            // Trata erros
            const errorData = await response.json().catch(() => ({ message: 'Erro na atualização.' }));
            alert(`Falha na atualização. Erro: ${errorData.message || response.statusText}`);
        }
    } catch (error) {
        console.error('Erro de Rede:', error);
        alert('Erro de conexão ao tentar atualizar o usuário.');
    }
}


