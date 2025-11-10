package org.example.plantas.domain.entities;

import org.example.plantas.domain.enums.TipoPlanta;
import org.example.plantas.domain.valueobjects.PlantaId;
import org.example.plantas.domain.valueobjects.QuantidadeAguaMl;
import org.example.plantas.domain.valueobjects.TemperaturaC;
import org.example.plantas.domain.valueobjects.UmidadeRelativa;

import java.util.Objects;

public final class Planta {
    private final PlantaId id;
    private final String nome;
    private final TipoPlanta tipo;
    private final QuantidadeAguaMl quantidadeAguaMl;
    private final TemperaturaC temperaturaIdealC;
    private final UmidadeRelativa umidadeIdealPct;

    private Planta(PlantaId id, String nome, TipoPlanta tipo,
                   QuantidadeAguaMl agua, TemperaturaC temp, UmidadeRelativa umid) {
        this.id = Objects.requireNonNull(id);
        this.nome = Objects.requireNonNull(nome);
        this.tipo = Objects.requireNonNull(tipo);
        this.quantidadeAguaMl = Objects.requireNonNull(agua);
        this.temperaturaIdealC = Objects.requireNonNull(temp);
        this.umidadeIdealPct = Objects.requireNonNull(umid);
    }

    public static Planta criarNovo(String nome, TipoPlanta tipo, int aguaMl, double tempC, int umidPct) {
        return new Planta(
                PlantaId.novo(),
                validarNome(nome),
                tipo,
                new QuantidadeAguaMl(aguaMl),
                new TemperaturaC(tempC),
                new UmidadeRelativa(umidPct)
        );
    }

    public Planta atualizar(String nome, TipoPlanta tipo, Integer aguaMl, Double tempC, Integer umidPct) {
        return new Planta(
                this.id,
                nome != null ? validarNome(nome) : this.nome,
                tipo != null ? tipo : this.tipo,
                aguaMl != null ? new QuantidadeAguaMl(aguaMl) : this.quantidadeAguaMl,
                tempC != null ? new TemperaturaC(tempC) : this.temperaturaIdealC,
                umidPct != null ? new UmidadeRelativa(umidPct) : this.umidadeIdealPct
        );
    }

    private static String validarNome(String nome) {
        String n = nome.trim();
        if (n.isEmpty()) throw new IllegalArgumentException("Nome não pode ser vazio");
        if (n.length() > 80) throw new IllegalArgumentException("Nome deve ter até 80 caracteres");
        return n;
    }

    public PlantaId id() { return id; }
    public String nome() { return nome; }
    public TipoPlanta tipo() { return tipo; }
    public QuantidadeAguaMl quantidadeAguaMl() { return quantidadeAguaMl; }
    public TemperaturaC temperaturaIdealC() { return temperaturaIdealC; }
    public UmidadeRelativa umidadeIdealPct() { return umidadeIdealPct; }
}
