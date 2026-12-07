package br.com.homescholling.usecase.pessoa.model;

import br.com.homescholling.usecase.pessoa.enumeration.TipoPapelEnum;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

/**
 * Domain model for Pessoa.
 * Pure Java representation - no framework annotations.
 * When JPA is added, a separate Entity class will be created in entity/.
 */
public record Pessoa(
    Long id,
    String primeiroNome,
    String ultimoNome,
    String documento,
    String linkAcessoAula,
    LocalDate dtNascimento,
    String rua,
    String bairro,
    String cep,
    String complemento,
    String cidade,
    String uf,
    List<TipoPapelEnum> papeis
) {

    /**
     * Factory method for creating a new Pessoa without ID (for persistence).
     */
    public static Pessoa nova(String primeiroNome, String ultimoNome, String documento,
                               String linkAcessoAula, LocalDate dtNascimento,
                               String rua, String bairro, String cep,
                               String complemento, String cidade, String uf) {
        return new Pessoa(
            null, primeiroNome, ultimoNome, documento, linkAcessoAula, dtNascimento,
            rua, bairro, cep, complemento, cidade, uf,
            List.of(TipoPapelEnum.NONE)
        );
    }

    /**
     * Factory method with all fields including papeis.
     */
    public static Pessoa novaComPapeis(String primeiroNome, String ultimoNome, String documento,
                                        String linkAcessoAula, LocalDate dtNascimento,
                                        String rua, String bairro, String cep,
                                        String complemento, String cidade, String uf,
                                        List<TipoPapelEnum> papeis) {
        return new Pessoa(
            null, primeiroNome, ultimoNome, documento, linkAcessoAula, dtNascimento,
            rua, bairro, cep, complemento, cidade, uf,
            papeis != null ? List.copyOf(papeis) : List.of(TipoPapelEnum.NONE)
        );
    }

    /**
     * Returns full name.
     */
    public String nomeCompleto() {
        return primeiroNome + " " + ultimoNome;
    }

    /**
     * Returns formatted address.
     */
    public String enderecoCompleto() {
        return String.format("%s, %s - %s - %s/%s - CEP: %s",
                rua, complemento, bairro, cidade, uf, cep);
    }

    /**
     * Checks if pessoa has a specific role.
     */
    public boolean temPapel(TipoPapelEnum papel) {
        return papeis != null && papeis.contains(papel);
    }
}