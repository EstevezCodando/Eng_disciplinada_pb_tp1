package org.example.plantas.cli;

import org.example.plantas.application.commands.ComandoAtualizarPlanta;
import org.example.plantas.application.commands.ComandoCriarPlanta;
import org.example.plantas.application.dtos.FiltroConsultaPlanta;
import org.example.plantas.domain.enums.TipoPlanta;
import org.example.plantas.domain.exceptions.RecursoNaoEncontradoException;
import org.example.plantas.usecases.CadastroPlantaService;
import org.example.plantas.usecases.ConsultaPlantaService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.Scanner;
import java.util.UUID;

@Component
public class ConsoleApp implements CommandLineRunner {

    private final CadastroPlantaService cadastro;
    private final ConsultaPlantaService consulta;

    public ConsoleApp(CadastroPlantaService cadastro, ConsultaPlantaService consulta) {
        this.cadastro = cadastro;
        this.consulta = consulta;
    }

    @Override
    public void run(String... args) {
        try (Scanner sc = new Scanner(System.in)) {
            boolean executando = true;
            System.out.println("=== Controle de Plantas (CLI) ===");
            while (executando) {
                System.out.println("\n1) Cadastrar planta");
                System.out.println("2) Listar plantas");
                System.out.println("3) Obter por ID");
                System.out.println("4) Atualizar planta");
                System.out.println("5) Remover planta");
                System.out.println("0) Sair");
                System.out.print("Escolha: ");
                String op = sc.nextLine().trim();

                try {
                    switch (op) {
                        case "1" -> cadastrar(sc);
                        case "2" -> listar(sc);
                        case "3" -> obter(sc);
                        case "4" -> atualizar(sc);
                        case "5" -> remover(sc);
                        case "0" -> executando = false;
                        default -> System.out.println("Opção inválida.");
                    }
                } catch (Exception e) {
                    System.out.println("Erro: " + e.getMessage());
                }
            }
        }
    }

    private void cadastrar(Scanner sc) {
        System.out.print("Nome: ");
        String nome = sc.nextLine().trim();
        System.out.print("Tipo (SUCULENTA, CACTO, ERVA, ARBUSTO, ARVORE, ORQUIDEA): ");
        TipoPlanta tipo = TipoPlanta.valueOf(sc.nextLine().trim().toUpperCase());
        System.out.print("Água (mL): ");
        int agua = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Temperatura ideal (°C): ");
        double temp = Double.parseDouble(sc.nextLine().trim());
        System.out.print("Umidade ideal (%): ");
        int umid = Integer.parseInt(sc.nextLine().trim());

        var criada = cadastro.criar(new ComandoCriarPlanta(nome, tipo, agua, temp, umid));
        System.out.println("Criada: " + criada);
    }

    private void listar(Scanner sc) {
        System.out.print("Filtrar por tipo (ENTER para todos): ");
        String entrada = sc.nextLine().trim();
        var tipo = entrada.isBlank() ? Optional.<TipoPlanta>empty()
                : Optional.of(TipoPlanta.valueOf(entrada.toUpperCase()));
        var filtro = new FiltroConsultaPlanta(tipo, Optional.empty());
        consulta.listar(filtro).forEach(System.out::println);
    }

    private void obter(Scanner sc) {
        System.out.print("ID: ");
        UUID id = UUID.fromString(sc.nextLine().trim());
        System.out.println(
                consulta.obterPorId(id)
                        .orElseThrow(() -> new RecursoNaoEncontradoException("Planta não encontrada"))
        );
    }

    private void atualizar(Scanner sc) {
        System.out.print("ID: ");
        UUID id = UUID.fromString(sc.nextLine().trim());
        System.out.print("Novo nome (ENTER para manter): ");
        String nome = sc.nextLine().trim();
        System.out.print("Novo tipo (ENTER para manter): ");
        String tipoStr = sc.nextLine().trim();
        System.out.print("Nova água (mL) (ENTER para manter): ");
        String aguaStr = sc.nextLine().trim();
        System.out.print("Nova temperatura (°C) (ENTER para manter): ");
        String tempStr = sc.nextLine().trim();
        System.out.print("Nova umidade (%) (ENTER para manter): ");
        String umidStr = sc.nextLine().trim();

        var cmd = new ComandoAtualizarPlanta(
                id,
                nome.isBlank() ? Optional.empty() : Optional.of(nome),
                tipoStr.isBlank() ? Optional.empty() : Optional.of(TipoPlanta.valueOf(tipoStr.toUpperCase())),
                aguaStr.isBlank() ? Optional.empty() : Optional.of(Integer.parseInt(aguaStr)),
                tempStr.isBlank() ? Optional.empty() : Optional.of(Double.parseDouble(tempStr)),
                umidStr.isBlank() ? Optional.empty() : Optional.of(Integer.parseInt(umidStr))
        );
        System.out.println(cadastro.atualizar(cmd));
    }

    private void remover(Scanner sc) {
        System.out.print("ID: ");
        UUID id = UUID.fromString(sc.nextLine().trim());
        cadastro.remover(id);
        System.out.println("Removida com sucesso.");
    }
}
