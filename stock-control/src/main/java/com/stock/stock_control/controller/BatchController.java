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

import com.stock.stock_control.enumerate.StockMovementType;
import com.stock.stock_control.request.BatchRequest;
import com.stock.stock_control.request.update.BatchReqUpdate;
import com.stock.stock_control.response.BatchResponse;
import com.stock.stock_control.service.BatchService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/batch")
@Tag(name="Batch", description="Gerencia os lotes de produtos")
public class BatchController {
	@Autowired
	private BatchService batchService;
	
	@GetMapping("/all")
	@Operation(summary="Listar Lotes", description="exibe todos os lotes catadastrado. Também possível exibir apenas lotes ativos ou desativados")
	public ResponseEntity<List<BatchResponse>> listAllBatches(@RequestParam(required=false) Boolean active){
		return batchService.listAllBatches(active);
	}
	@GetMapping("/find/{idBatch}")
	@Operation(summary="Encontrar Lote", description="exibe um lote buscados pelo id")
	public ResponseEntity<BatchResponse> findBatch(@PathVariable Long idBatch){
		return batchService.findBatch(idBatch);
	}
	@GetMapping("/product/{idProduct}")
	@Operation(summary="Lotes de Produto", description="exibe todos os lotes registrado buscados pelo id do produto. Também possível exibir apenas lotes ativos ou desativados")
	public ResponseEntity<List<BatchResponse>> listAllBatchesByProduct(@PathVariable Long idProduct, @RequestParam(required=false) Boolean active){
		return batchService.listAllBatchesByProduct(idProduct, active);
	}
	@PostMapping("/register/{idProduct}")
	@Operation(summary="Registrar Lote", description="cria um novo lote de novos produtos para o estoque")
	public ResponseEntity<BatchResponse> batchRegister(@RequestBody @Valid BatchRequest req, @PathVariable Long idProduct){
		return batchService.batchRegister(req, idProduct);
	}
	@PatchMapping("/update/{idBatch}")
	@Operation(summary="Atualizar Lote", description="altera algumas informações do lote")
	public ResponseEntity<BatchResponse> updateBatch(@RequestBody @Valid BatchReqUpdate req, @PathVariable Long idBatch){
		return batchService.updateBatch(req, idBatch);
	}
	@PatchMapping("/activate/{idBatch}")
	@Operation(summary="Ativar Lote", description="ativa e disponibiliza todos produtos do lote que está desativado")
	public ResponseEntity<BatchResponse> activateBatch(@PathVariable Long idBatch){
		return batchService.activateBatch(idBatch);
	}
	@PatchMapping("/deactivate/{idBatch}")
	@Operation(summary="Ativar Lote", description="desativa e indisponibiliza todos produtos do lote que está ativado")
	public ResponseEntity<BatchResponse> deactivateBatch(@PathVariable Long idBatch){
		return batchService.deactivateBatch(idBatch);
	}
	@DeleteMapping("/delete/all-empty/{idBatch}")
	@Operation(summary="Remover Lote", description="remove o lote de circulação, mas continua no sistema")
	public ResponseEntity<Void> deleteBatch(@PathVariable Long idBatch){
		return batchService.removeBatch(idBatch);
	}
}
