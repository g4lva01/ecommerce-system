package br.com.dio.controller;

import br.com.dio.storefront.EstoqueDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/estoque")
public class EstoqueController {

    @GetMapping("/{produtoId}")
    public ResponseEntity<EstoqueDTO> consultarEstoque(@PathVariable Long produtoId) {
        // Simulação de resposta
        EstoqueDTO estoque = new EstoqueDTO(produtoId, 10);
        return ResponseEntity.ok(estoque);
    }
}