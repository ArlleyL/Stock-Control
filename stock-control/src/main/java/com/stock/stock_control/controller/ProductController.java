package com.stock.stock_control.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.stock.stock_control.request.ProductRequest;
import com.stock.stock_control.request.update.ProductReqUpdate;
import com.stock.stock_control.response.ProductResponse;
import com.stock.stock_control.response.StockMovementResponse;
import com.stock.stock_control.service.ProductService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/product")
@Tag(name="Produtos", description="Cadastro de catálogo de produtos a serem comercializados")
public class ProductController {
	@Autowired
	private ProductService productService;
	
	@GetMapping("/all")
	@Operation(summary="Listar Produtos", description="lista todos os produtos cadastrados de categorias mescladas. Também possível exibir apenas produto ativos ou desativados")
	public List<ProductResponse> findAllProducts(@RequestParam(required=false) Boolean active) {
		return productService.allProduct(active);
	}
	@GetMapping("/find/{idProduct}")
	@Operation(summary="Encontrar Produto", description="busca o produto pelo id")
	public ResponseEntity<ProductResponse> findProduct(@PathVariable Long idProduct){
		return productService.findProduct(idProduct);
	}
	@GetMapping("/category/{categoryName}")
	@Operation(summary="Produtos por categoria", description="lista todos os produtos a partir da categoria. Também possível exibir apenas produto ativos ou desativados")
	public ResponseEntity<List<ProductResponse>> findByCategory(@PathVariable String categoryName, @RequestParam(required=false) Boolean active){
		return productService.findByCategory(categoryName, active);
	}
	@PostMapping("/save/{categoryId}")
	@Operation(summary="Salvar Produto", description="salva um novo produto por categoria")
	public ResponseEntity<ProductResponse> saveProduct(@RequestBody @Valid ProductRequest dto, @PathVariable Long categoryId) {
		return productService.saveNewProduct(dto, categoryId);
	}
	@PatchMapping("/update/{id}")
	@Operation(summary="Atualizar Produto", description="atualiza parcialmente as informações do produto")
	public ResponseEntity<ProductResponse> updateProduct(@RequestBody @Valid ProductReqUpdate req, @PathVariable Long id){
		return productService.updateProduct(req, id);
	}
	@PatchMapping("/activate/{id}")
	@Operation(summary="Ativar Produto", description="ativa a disponibilidade do produto para comercialização")
	public ResponseEntity<ProductResponse> ativateProduct(@PathVariable Long id){
		return productService.ativateProduct(id);
	}
	@PatchMapping("/deactivate/{id}")
	@Operation(summary="Desativar Produto", description="desativa a disponilidade do produto e não pode ser comercializado")
	public ResponseEntity<ProductResponse> deactivateProduct(@PathVariable Long id){
		return productService.deactivateProduct(id);
	}
	@DeleteMapping("/remove/{idProduct}")
	@Operation(summary="Remover Produto", description="remove o produto de circulação, mas continua no sistema")
	public ResponseEntity<StockMovementResponse> removeProduct(@PathVariable Long idProduct){
		return productService.removeProduct(idProduct);
	}
}
