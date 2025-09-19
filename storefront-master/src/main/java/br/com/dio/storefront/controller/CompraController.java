package br.com.dio.storefront.controller;

import br.com.dio.storefront.EstoqueDTO;
import br.com.dio.storefront.client.WarehouseClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/compras")
public class CompraController {

    @Autowired
    private WarehouseClient warehouseClient;

    @GetMapping("/verificar-estoque/{produtoId}")
    public ResponseEntity<EstoqueDTO> verificarEstoque(@PathVariable Long produtoId) {
        EstoqueDTO estoque = warehouseClient.consultarEstoque(produtoId);
        return ResponseEntity.ok(estoque);
    }
}