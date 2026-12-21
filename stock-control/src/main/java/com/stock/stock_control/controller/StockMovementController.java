package com.stock.stock_control.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.stock.stock_control.enumerate.StockMovementType;
import com.stock.stock_control.request.StockMovementRequest;
import com.stock.stock_control.response.StockMovementResponse;
import com.stock.stock_control.service.StockMovementService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/movements")
@Tag(name="Movemento de estoque", description="gerencia as movimentações de estoque ocorridas no sistema")
public class StockMovementController {
	@Autowired
	private StockMovementService stockMovementService;
	
	@GetMapping("/find/all")
	@Operation(summary="Listar Todas as Movimentações", description="exibe de forma mesclada todas as movimentações registradas pelo sistema")
	public ResponseEntity<Page<StockMovementResponse>> findAllMovements(@PageableDefault(size=10, sort="createdAt", direction=Sort.Direction.ASC) Pageable pageable){
		return ResponseEntity.ok(stockMovementService.findAll(pageable));
	}
	@GetMapping("/find/product/{idProduct}")
	@Operation(summary="Movimentações de Produto", description="exibe todas as movimentações relacionadas ao produto selecionado pelo id. Também possivel exibir por tipo de movimentação")
	public ResponseEntity<List<StockMovementResponse>> findMovementProduct(@PathVariable Long idProduct, @RequestParam(required=false) StockMovementType movementType){
		return stockMovementService.findMovementProduct(idProduct, movementType);
	}
	@GetMapping("find/batch/{idBatch}")
	@Operation(summary="Movimentações de Lotes", description="exibe todas as movimentações relacionadas ao lote selecionado pelo id. Também possivel exibir por tipo de movimentação")
	public ResponseEntity<List<StockMovementResponse>> findMovementBatch(@PathVariable Long idBatch, @RequestParam(required=false) StockMovementType movementType){
		return stockMovementService.findMovementBatch(idBatch, movementType);
	}
	@PostMapping("/product-by-batch/insert/{idBatch}")
	@Operation(summary="Inserir Produtos", description="adiciona produtos de lotes vázios")
	public ResponseEntity<StockMovementResponse> insertProductInBatch(@RequestBody @Valid StockMovementRequest req, @PathVariable Long idBatch){
		return stockMovementService.insertProductInBatch(req, idBatch);
	}
	@PostMapping("/product-by-batch/out/{idProduct}")
	@Operation(summary="Saida de Produtos", description="retira o produto do estoque de lotes mais próximo da data de vencimento")
	public ResponseEntity<List<StockMovementResponse>> outProductByBatch(@RequestBody @Valid StockMovementRequest req, @PathVariable Long idProduct){
		return stockMovementService.outProductByBatch(req, idProduct);
	}
	@PatchMapping("/ajust-quantity-batch/{idBatch}")
	@Operation(summary="Ajuste de Produtos", description="faz um ajuste de quantidades de produtos disponiveis")
	public ResponseEntity<StockMovementResponse> ajustQuantityBatch(@RequestBody @Valid StockMovementRequest req, @PathVariable Long idBatch){
		return stockMovementService.ajustQuantityBatch(req, idBatch);
	}
}
