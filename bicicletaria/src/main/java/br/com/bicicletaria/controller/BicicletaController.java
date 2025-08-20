package br.com.bicicletaria.controller;

import br.com.bicicletaria.model.Bicicleta;
import br.com.bicicletaria.service.BicicletaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping(value = "bicicleta")
public class BicicletaController {

    @Autowired
    BicicletaService bicicletaService;

    @GetMapping
    public List<Bicicleta> findAll() {
        return bicicletaService.findAll();
    }

    @GetMapping(value = "{id}")
    public Bicicleta findById(@PathVariable Long id) {
        return bicicletaService.findById(id);
    }

    @PutMapping
    public Bicicleta update(@RequestBody Bicicleta bicicleta) {
        return bicicletaService.update(bicicleta);
    }
    @DeleteMapping(value = "{id}")
    public void delete(@PathVariable Long id) {
        bicicletaService.delete(id);
    }
    @GetMapping("/recomendacao/idade/{idade}")
    public String recomendacaoPorIdade(@PathVariable int idade) {
        return bicicletaService.recomendacaoPorIdade(idade);
    }

}
