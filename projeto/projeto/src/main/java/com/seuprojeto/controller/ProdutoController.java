package com.seuprojeto.controller;

import com.seuprojeto.model.Produto;
import com.seuprojeto.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
@RequestMapping("/produtos") // Mapeamento base para todos os endpoints deste Controller
public class ProdutoController {

    @Autowired
    private ProdutoRepository produtoRepository;

    // ----------------------------------------------------------------------
    // b) Listar todos os valores da entidade (READ)
    // ----------------------------------------------------------------------
    @GetMapping // Rota: /produtos
    public String listarProdutos(Model model) {
        // Adiciona a lista de todos os produtos ao Model para ser exibida na View
        model.addAttribute("produtos", produtoRepository.findAll());
        return "listaProdutos"; // Nome do template Thymeleaf (ex: src/main/resources/templates/listaProdutos.html)
    }

    // ----------------------------------------------------------------------
    // a) Cadastrar os dados (CREATE) - Exibe o formulário
    // ----------------------------------------------------------------------
    @GetMapping("/novo") // Rota: /produtos/novo
    public String exibirFormularioCadastro(Model model) {
        model.addAttribute("produto", new Produto()); // Passa um objeto vazio para o formulário
        return "formProduto"; // Template do formulário
    }

    // ----------------------------------------------------------------------
    // a) Cadastrar os dados (CREATE) - Salva o produto
    // ----------------------------------------------------------------------
    @PostMapping("/salvar") // Rota: /produtos/salvar
    public String salvarProduto(@ModelAttribute Produto produto, RedirectAttributes attributes) {
        produtoRepository.save(produto); // Salva ou atualiza no banco
        attributes.addFlashAttribute("mensagemSucesso", "Produto salvo com sucesso!");
        return "redirect:/produtos"; // Redireciona para a listagem
    }

    // ----------------------------------------------------------------------
    // c) Funcionalidade de atualização (UPDATE) - Exibe o formulário com dados
    // ----------------------------------------------------------------------
    @GetMapping("/editar/{id}") // Rota: /produtos/editar/1
    public String exibirFormularioEdicao(@PathVariable("id") Long id, Model model) {
        Optional<Produto> produto = produtoRepository.findById(id);
        if (produto.isPresent()) {
            model.addAttribute("produto", produto.get());
            return "formProduto"; // Usa o mesmo template de cadastro
        }
        return "redirect:/produtos"; // Se não encontrar, volta para a lista
    }
    
    // NOTA: O método POST /salvar acima também lida com a atualização, pois
    // se o objeto Produto tiver um 'id' preenchido, o JPA atualiza o registro.

    // ----------------------------------------------------------------------
    // c) Funcionalidade de exclusão (DELETE)
    // ----------------------------------------------------------------------
    @GetMapping("/excluir/{id}") // Rota: /produtos/excluir/1
    public String excluirProduto(@PathVariable("id") Long id, RedirectAttributes attributes) {
        try {
            produtoRepository.deleteById(id);
            attributes.addFlashAttribute("mensagemSucesso", "Produto excluído com sucesso!");
        } catch (Exception e) {
            attributes.addFlashAttribute("mensagemErro", "Erro ao excluir produto.");
        }
        return "redirect:/produtos";
    }
    
    /*
    // ----------------------------------------------------------------------
    // Opção de fazer Pesquisa (extra - OPCIONAL)
    // ----------------------------------------------------------------------
    @GetMapping("/pesquisar") // Rota: /produtos/pesquisar?nome=xxx
    public String pesquisarProdutos(@RequestParam("nome") String nome, Model model) {
        // Seria necessário implementar o método findByNomeContainingIgnoreCase no Repository
        // model.addAttribute("produtos", produtoRepository.findByNomeContainingIgnoreCase(nome));
        // model.addAttribute("termoPesquisa", nome);
        // return "listaProdutos";
        return "redirect:/produtos"; // Por simplicidade, apenas redireciona
    }
    */
}