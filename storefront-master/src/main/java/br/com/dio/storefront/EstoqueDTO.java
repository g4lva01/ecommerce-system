package br.com.dio.storefront;

public class EstoqueDTO {
    private Long produtoId;
    private Integer quantidade;

    public EstoqueDTO() {
        // Construtor padrão necessário para deserialização JSON
    }

    public EstoqueDTO(Long produtoId, int quantidade) {
        this.produtoId = produtoId;
        this.quantidade = quantidade;
    }

    public Long getProdutoId() {
        return produtoId;
    }

    public void setProdutoId(Long produtoId) {
        this.produtoId = produtoId;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }
}