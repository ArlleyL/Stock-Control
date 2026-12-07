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
import org.springframework.web.bind.annotation.RestController;

import com.stock.stock_control.request.ProductRequest;
import com.stock.stock_control.request.update.ProductReqUpdate;
import com.stock.stock_control.response.ProductResponse;
import com.stock.stock_control.service.ProductService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/product")
@Tag(name="Produtos", description="Cadastro de produtos a serem comercializados")
public class ProductController {
	@Autowired
	private ProductService productService;
	
	@GetMapping("/all")
	@Operation(summary="Listar Produtos", description="lista todos os produtos cadastrados de categorias mescladas")
	public List<ProductResponse> findAllProducts() {
		return productService.allProduct();
	}
	@GetMapping("/category/{categoryName}")
	@Operation(summary="Produtos por categoria", description="lista todos os produtos a partir da categoria")
	public ResponseEntity<List<ProductResponse>> findByCategory(@PathVariable String categoryName){
		return productService.findByCategory(categoryName);
	}
	@PostMapping("/save/{categoryId}")
	@Operation(summary="Salvar Produto", description="salva um novo produto por categoria")
	public ResponseEntity<ProductResponse> saveProduct(@RequestBody @Valid ProductRequest dto, @PathVariable Long categoryId) {
		return productService.saveNewProduct(dto, categoryId);
	}
	@PatchMapping("/update/{id}")
	@Operation(summary="Atualizar Produto", description="atualiza algumas informações do produto")
	public ResponseEntity<ProductResponse> updateProduct(@RequestBody @Valid ProductReqUpdate req, @PathVariable Long id){
		return productService.updateProduct(req, id);
	}
	@PatchMapping("/activate/{id}")
	@Operation(summary="Ativar Produto", description="ativa a disponibilidade do produto para comercialização")
	public ResponseEntity<ProductResponse> ativateProduct(@PathVariable Long id){
		return productService.ativateProduct(id);
	}
	@PatchMapping("/deactivate/{id}")
	@Operation(summary="Desativar Producto", description="desativa a disponilidade do produto e não pode ser comercializado")
	public ResponseEntity<ProductResponse> deactivateProduct(@PathVariable Long id){
		return productService.deactivateProduct(id);
	}
	@DeleteMapping("/delete/{id}")
	@Operation(summary="Deletar Produto", description="deleta o produto e os lotes vinculados ao objeto")
	public ResponseEntity<Void> deleteProduct(@PathVariable Long id){
		return productService.deleteProduct(id);
	}
}
