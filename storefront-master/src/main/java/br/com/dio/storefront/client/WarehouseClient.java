package br.com.dio.storefront.client;

import br.com.dio.storefront.EstoqueDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "warehouse", url = "http://localhost:8081")
public interface WarehouseClient {
    @GetMapping("/estoque/{produtoId}")
    EstoqueDTO consultarEstoque(@PathVariable Long produtoId);
}