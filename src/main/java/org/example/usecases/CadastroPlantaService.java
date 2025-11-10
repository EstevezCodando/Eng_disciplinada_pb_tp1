package org.example.plantas.usecases;

import org.example.plantas.application.commands.ComandoAtualizarPlanta;
import org.example.plantas.application.commands.ComandoCriarPlanta;
import org.example.plantas.application.dtos.PlantaDTO;
import org.example.plantas.domain.entities.Planta;
import org.example.plantas.domain.exceptions.RecursoNaoEncontradoException;
import org.example.plantas.domain.exceptions.ViolacaoDeRegraException;
import org.example.plantas.domain.repositories.PlantaRepository;
import org.example.plantas.domain.valueobjects.PlantaId;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class CadastroPlantaService {

    private final PlantaRepository repo;

    public CadastroPlantaService(PlantaRepository repo) {
        this.repo = repo;
    }

    public PlantaDTO criar(ComandoCriarPlanta cmd) {
        if (repo.existeComNome(cmd.nome())) {
            throw new ViolacaoDeRegraException("Já existe planta com nome igual");
        }
        var nova = Planta.criarNovo(cmd.nome(), cmd.tipo(), cmd.quantidadeAguaMl(),
                cmd.temperaturaIdealC(), cmd.umidadeIdealPct());
        return PlantaDTO.from(repo.salvar(nova));
    }

    public PlantaDTO atualizar(ComandoAtualizarPlanta cmd) {
        var id = new PlantaId(cmd.id());
        var existente = repo.buscarPorId(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Planta não encontrada"));

        cmd.nome().ifPresent(n -> {
            if (!n.equalsIgnoreCase(existente.nome()) && repo.existeComNome(n)) {
                throw new ViolacaoDeRegraException("Já existe planta com nome igual");
            }
        });

        var atualizado = existente.atualizar(
                cmd.nome().orElse(null),
                cmd.tipo().orElse(null),
                cmd.quantidadeAguaMl().orElse(null),
                cmd.temperaturaIdealC().orElse(null),
                cmd.umidadeIdealPct().orElse(null)
        );
        return PlantaDTO.from(repo.atualizar(atualizado));
    }

    public void remover(UUID id) {
        var pid = new PlantaId(id);
        if (repo.buscarPorId(pid).isEmpty()) {
            throw new RecursoNaoEncontradoException("Planta não encontrada");
        }
        repo.remover(pid);
    }
}
