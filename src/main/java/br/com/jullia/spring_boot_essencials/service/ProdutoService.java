package br.com.jullia.spring_boot_essencials.service;
import br.com.jullia.spring_boot_essencials.dto.ProdutoDTO;
import br.com.jullia.spring_boot_essencials.exception.NotFoundEception;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import br.com.jullia.spring_boot_essencials.database.model.ProdutoEntity;

@Service
public class ProdutoService {

    private static final List<ProdutoEntity> PRODUTOS = new ArrayList<>();

    static {
        PRODUTOS.add(ProdutoEntity.builder()
                .id(1)
                .nome("Produto 1")
                .preco(BigDecimal.valueOf(10.0))
                .quantidade(11)
                .build());
        PRODUTOS.add(ProdutoEntity.builder()
                        .id(2)
                        .nome("Produto 2")
                        .preco(BigDecimal.valueOf(20.0))
                        .quantidade(2)
                        .build());
        PRODUTOS.add(ProdutoEntity.builder()
                        .id(3)
                        .nome("Produto 3")
                        .preco(BigDecimal.valueOf(30.0))
                        .quantidade(9)
                        .build());

    }

    public List<ProdutoEntity> findAll() {
        return PRODUTOS;
    }

    public ProdutoEntity createProduct(ProdutoDTO produto) {

        Integer identificador = PRODUTOS.stream()
                .mapToInt(ProdutoEntity::getId)
                .max()
                .orElse(0) + 1;

        ProdutoEntity novoproduto = ProdutoEntity.builder()
                .id(identificador)
                .nome(produto.getNome())
                .preco(produto.getPreco())
                .quantidade(produto.getQuantidade())
                .build();

        PRODUTOS.add(novoproduto);

        return novoproduto;
    }

    public ProdutoEntity updateProduct(ProdutoDTO produtoDTO, Integer id) throws NotFoundEception {

        ProdutoEntity produto = PRODUTOS.stream()
                .filter(p -> p.getId().equals(id))
                .findAny()
                .orElseThrow(() -> new NotFoundEception("Produto não encontrado"));
        produto.setNome(produtoDTO.getNome());
        produto.setPreco(produtoDTO.getPreco());
        produto.setQuantidade(produtoDTO.getQuantidade());

        return produto;

    }

    public void deleteProduct(Integer id){
        PRODUTOS.removeIf(p -> p.getId().equals(id));
    }

}
