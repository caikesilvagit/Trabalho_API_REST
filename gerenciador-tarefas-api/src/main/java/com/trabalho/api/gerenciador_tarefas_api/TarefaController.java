package com.trabalho.api.gerenciador_tarefas_api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {

	@Autowired 
	private  TarefaRepository tarefaRepository;
	
	// Criar uma tarefa
	@PostMapping
    public ResponseEntity<Tarefa> criarTarefa(@RequestBody Tarefa tarefa) {
        Tarefa tarefaSalva = tarefaRepository.save(tarefa);
        return new ResponseEntity<>(tarefaSalva, HttpStatus.CREATED);
    }
	
	// Consultar todas as tarefas
	@GetMapping
	public ResponseEntity<List<Tarefa>> listarTarefas() {
		List<Tarefa> tarefas = tarefaRepository.findAll();
		return new ResponseEntity<>(tarefas, HttpStatus.OK);
	}
	
	// Consultar tarefa pelo ID
	@GetMapping("/{id}")
    public ResponseEntity<Tarefa> buscarTarefaPorId(@PathVariable Long id) {
        Optional<Tarefa> tarefaOptional = tarefaRepository.findById(id);

        if (tarefaOptional.isPresent()) {
            return new ResponseEntity<>(tarefaOptional.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
	
	// Atualizar tarefa existente (updte)
	@PutMapping("/{id}")
    public ResponseEntity<Tarefa> atualizarTarefa(@PathVariable Long id, @RequestBody Tarefa tarefaAtualizada) {
        Optional<Tarefa> tarefaOptional = tarefaRepository.findById(id);

        if (tarefaOptional.isPresent()) {
            Tarefa tarefaExistente = tarefaOptional.get();
            
            // Atualiza os campos
            tarefaExistente.setNome(tarefaAtualizada.getNome());
            tarefaExistente.setDataEntrega(tarefaAtualizada.getDataEntrega());
            tarefaExistente.setResponsavel(tarefaAtualizada.getResponsavel());

            Tarefa tarefaSalva = tarefaRepository.save(tarefaExistente);
            return new ResponseEntity<>(tarefaSalva, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Remover uma tarefa (delete)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarTarefa(@PathVariable Long id) {
        Optional<Tarefa> tarefaOptional = tarefaRepository.findById(id);

        if (tarefaOptional.isPresent()) {
            tarefaRepository.deleteById(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
	
}
