document.addEventListener('DOMContentLoaded', function() {
    // Função de confirmação para links de exclusão
    document.querySelectorAll('.link-excluir').forEach(function(link) {
        link.addEventListener('click', function(event) {
            const nomeProduto = link.getAttribute('data-nome');
            if (!confirm(`Tem certeza que deseja excluir o produto: ${nomeProduto}? Esta ação é irreversível.`)) {
                event.preventDefault(); // Impede o link de ser seguido se o usuário clicar em "Cancelar"
            }
        });
    });

    // Você pode adicionar outras funcionalidades aqui, como validações ou animações
});