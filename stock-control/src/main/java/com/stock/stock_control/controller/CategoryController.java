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

import com.stock.stock_control.request.CategoryRequest;
import com.stock.stock_control.request.update.CategoryReqUpdate;
import com.stock.stock_control.response.CategoryResponse;
import com.stock.stock_control.service.CategoryService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/categories")
@Tag(name="Categorias", description="classe responsável para a separação de produtos por tipos")
public class CategoryController {
	@Autowired
	private CategoryService categoryService;
	
	@GetMapping("/all")
	@Operation(summary="Listar Categorías", description="mostra todas as categorías existentes no banco de dados")
	public ResponseEntity<List<CategoryResponse>> allCategories(@RequestParam Boolean active){
		return categoryService.AllCategories(active);
	}
	@GetMapping("/find/{idCategory}")
	@Operation(summary="Buscar Categoria", description="exibe uma categoria existente buscado pelo id")
	public ResponseEntity<CategoryResponse> findCategoryById(@PathVariable Long idCategory){
		return categoryService.findCategoryById(idCategory);
	}
	@PostMapping("/save")
	@Operation(summary="Salvar Categoría", description="cria uma nova categoría e não permite mais de uma com o mesmo nome")
	public ResponseEntity<CategoryResponse> saveNewCategory(@RequestBody @Valid CategoryRequest dto) {
		return categoryService.saveNewCategory(dto);
	}
	@PatchMapping("/update/{id}")
	@Operation(summary="Atualizar Categoria", description="altera os campos de nome ou descrição de uma entidade")
	public ResponseEntity<CategoryResponse> updateCategory(@PathVariable Long id, @RequestBody @Valid CategoryReqUpdate dto){
		return categoryService.updateCategory(id, dto);
	}
	@PatchMapping("/activate/{id}")
	@Operation(summary="Ativar Categoría", description="ativa a categoría e os produtos inclusos que estiverem desativados")
	public ResponseEntity<CategoryResponse> activateCategory(@PathVariable Long id){
		return categoryService.activateCategory(id);
	}
	@PatchMapping("/deactivate/{id}")
	@Operation(summary="Desativar Categoría", description="desativa a categoría e os produtos inclusos que estiverem ativados")
	public ResponseEntity<CategoryResponse> deactivateCatetory(@PathVariable Long id){
		return categoryService.deactivateCategory(id);
	}
	@DeleteMapping("/delete/{id}")
	@Operation(summary="Excluir Categoría", description="deleta uma categoría. todos os produtos vinculados não serão excluidos")
	public ResponseEntity<Void> deleteCategory(@PathVariable Long id){
		return categoryService.deleteCategory(id);
	}
}
