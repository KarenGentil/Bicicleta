package br.com.bicicletaria.service;

import br.com.bicicletaria.model.Bicicleta;
import br.com.bicicletaria.repository.BicicletaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.logging.Logger;


@Service
public class BicicletaService {

    private final Logger log = Logger.getLogger(this.getClass().getName());

    @Autowired
    BicicletaRepository bicicletaRepository;

    public List<Bicicleta> findAll() {
        log.info("Pesquisando todas as bicicletas");
    return bicicletaRepository.findAll();
    }
    public Bicicleta findById(Long id) {
        log.info("Pesquisando bicicletas cadastradas com ID: "+id);
        return bicicletaRepository.findById(id).orElseThrow();
    }

    public void delete(Long id) {
        log.info("Deletando bicicleta ID: " + id);
        bicicletaRepository.findById(id).orElseThrow();
        bicicletaRepository.deleteById(id);
    }

    public Bicicleta update(Bicicleta bicicleta) {
        Bicicleta bicicletaAtual = findById(bicicleta.getId());
        bicicletaAtual.setId(bicicleta.getId());
        bicicletaAtual.setNumeroSerie(bicicleta.getNumeroSerie());
        bicicletaAtual.setMarca(bicicleta.getMarca());
        bicicletaAtual.setCor(bicicleta.getCor());
        bicicletaAtual.setGenero(bicicleta.getGenero());
        bicicletaAtual.setPeso(bicicleta.getPeso());
        bicicletaAtual.setTamanhoAro(bicicleta.getTamanhoAro());
        bicicletaAtual.setMarca(bicicleta.getMarca());
        bicicletaAtual.setDataCadastro(bicicleta.getDataCadastro());
        bicicletaAtual.setMarcha(bicicleta.getMarcha());
        bicicletaAtual.setFaxaEtaria(bicicleta.getFaxaEtaria());
        bicicletaAtual.setMaterial(bicicleta.getMaterial());
        bicicletaAtual.setDescricao(bicicleta.getDescricao());
        bicicletaAtual.setTipoFreio(bicicleta.getTipoFreio());
        bicicletaAtual.setTipoPneu(bicicleta.getTipoPneu());

        log.info("Atualizando Bicicletas: " + bicicleta.getId());
        return bicicletaRepository.save(bicicletaAtual);
    }

    public String recomendacaoPorIdade(int idade) {
        if (idade >= 3 && idade <= 5) {
            return "Aro 12";
        } else if (idade <= 8) {
            return "Aro 16";
        } else if (idade <= 10) {
            return "Aro 20";
        } else if (idade <= 14) {
            return "Aro 24";
        } else {
            return "Aro 26 ou maior (adulto)";
        }
    }
}
