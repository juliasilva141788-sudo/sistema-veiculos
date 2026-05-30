package com.julia.sistema_veiculos.controller;

import com.julia.sistema_veiculos.model.Veiculo;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/veiculos")
public class VeiculoController {

    private List<Veiculo> veiculos = new ArrayList<>();

    public VeiculoController() {
        veiculos.add(new Veiculo(1L, "Toyota", "Corolla", 2022, "Prata", 120000.00, 30000, "Disponível"));
        veiculos.add(new Veiculo(2L, "Chevrolet", "Onix", 2023, "Branco", 85000.00, 15000, "Disponível"));
        veiculos.add(new Veiculo(3L, "Honda", "Civic", 2021, "Preto", 110000.00, 40000, "Vendido"));
    }

    @GetMapping
    public List<Veiculo> listar() {
        return veiculos;
    }

    @GetMapping("/{id}")
    public Veiculo buscarPorId(@PathVariable Long id) {
        return veiculos.stream()
                .filter(veiculo -> veiculo.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @PostMapping
    public Veiculo cadastrar(@RequestBody Veiculo veiculo) {
        veiculos.add(veiculo);
        return veiculo;
    }

    @PutMapping("/{id}")
    public Veiculo atualizar(@PathVariable Long id, @RequestBody Veiculo veiculoAtualizado) {
        for (Veiculo veiculo : veiculos) {
            if (veiculo.getId().equals(id)) {
                veiculo.setMarca(veiculoAtualizado.getMarca());
                veiculo.setModelo(veiculoAtualizado.getModelo());
                veiculo.setAno(veiculoAtualizado.getAno());
                veiculo.setCor(veiculoAtualizado.getCor());
                veiculo.setPreco(veiculoAtualizado.getPreco());
                veiculo.setQuilometragem(veiculoAtualizado.getQuilometragem());
                veiculo.setStatus(veiculoAtualizado.getStatus());
                return veiculo;
            }
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public String remover(@PathVariable Long id) {
        veiculos.removeIf(veiculo -> veiculo.getId().equals(id));
        return "Veículo removido com sucesso!";
    }

    @GetMapping("/inicio")
    public String inicio() {
        return "Sistema de Gestão de Veículos funcionando!";
    }
}