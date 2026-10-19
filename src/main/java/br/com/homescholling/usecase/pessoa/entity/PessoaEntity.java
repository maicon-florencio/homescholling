package br.com.homescholling.usecase.pessoa.entity;

import br.com.homescholling.usecase.pessoa.enumeration.TipoPapelEnum;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Entity representation for Pessoa.
 * Currently a plain class mirroring the domain model.
 * When JPA dependency is added, annotate with:
 * <pre>
 * @Entity
 * @Table(name = "pessoa")
 * </pre>
 * and add JPA annotations to fields.
 */
public class PessoaEntity {

    private Long id;
    private String primeiroNome;
    private String ultimoNome;
    private String documento;
    private String linkAcessoAula;
    private LocalDate dtNascimento;
    private String rua;
    private String bairro;
    private String cep;
    private String complemento;
    private String cidade;
    private String uf;
    private List<TipoPapelEnum> papeis = new ArrayList<>(List.of(TipoPapelEnum.NONE));

    public PessoaEntity() {}

    public PessoaEntity(Long id, String primeiroNome, String ultimoNome, String documento,
                        String linkAcessoAula, LocalDate dtNascimento,
                        String rua, String bairro, String cep,
                        String complemento, String cidade, String uf,
                        List<TipoPapelEnum> papeis) {
        this.id = id;
        this.primeiroNome = primeiroNome;
        this.ultimoNome = ultimoNome;
        this.documento = documento;
        this.linkAcessoAula = linkAcessoAula;
        this.dtNascimento = dtNascimento;
        this.rua = rua;
        this.bairro = bairro;
        this.cep = cep;
        this.complemento = complemento;
        this.cidade = cidade;
        this.uf = uf;
        this.papeis = papeis != null ? papeis : new ArrayList<>(List.of(TipoPapelEnum.NONE));
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getPrimeiroNome() { return primeiroNome; }
    public void setPrimeiroNome(String primeiroNome) { this.primeiroNome = primeiroNome; }

    public String getUltimoNome() { return ultimoNome; }
    public void setUltimoNome(String ultimoNome) { this.ultimoNome = ultimoNome; }

    public String getDocumento() { return documento; }
    public void setDocumento(String documento) { this.documento = documento; }

    public String getLinkAcessoAula() { return linkAcessoAula; }
    public void setLinkAcessoAula(String linkAcessoAula) { this.linkAcessoAula = linkAcessoAula; }

    public LocalDate getDtNascimento() { return dtNascimento; }
    public void setDtNascimento(LocalDate dtNascimento) { this.dtNascimento = dtNascimento; }

    public String getRua() { return rua; }
    public void setRua(String rua) { this.rua = rua; }

    public String getBairro() { return bairro; }
    public void setBairro(String bairro) { this.bairro = bairro; }

    public String getCep() { return cep; }
    public void setCep(String cep) { this.cep = cep; }

    public String getComplemento() { return complemento; }
    public void setComplemento(String complemento) { this.complemento = complemento; }

    public String getCidade() { return cidade; }
    public void setCidade(String cidade) { this.cidade = cidade; }

    public String getUf() { return uf; }
    public void setUf(String uf) { this.uf = uf; }

    public List<TipoPapelEnum> getPapeis() { return papeis; }
    public void setPapeis(List<TipoPapelEnum> papeis) { this.papeis = papeis; }

    // Helper
    public String getNomeCompleto() {
        return primeiroNome + " " + ultimoNome;
    }

    public String getEnderecoCompleto() {
        return String.format("%s, %s - %s - %s/%s - CEP: %s",
                rua, complemento, bairro, cidade, uf, cep);
    }
}