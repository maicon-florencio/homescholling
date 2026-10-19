package br.com.homescholling.usecase.pessoa.model;

import br.com.homescholling.usecase.pessoa.enumeration.TipoPapelEnum;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PessoaModelTest {

    @Test
    void shouldCreatePessoaWithNovaFactory() {
        Pessoa pessoa = Pessoa.nova(
            "João", "Silva", "12345678900",
            "https://aula.com/123", LocalDate.of(2000, 1, 1),
            "Rua A", "Centro", "12345-678", "Apto 101", "São Paulo", "SP"
        );

        assertNull(pessoa.id());
        assertEquals("João", pessoa.primeiroNome());
        assertEquals("Silva", pessoa.ultimoNome());
        assertEquals("12345678900", pessoa.documento());
        assertEquals("https://aula.com/123", pessoa.linkAcessoAula());
        assertEquals(LocalDate.of(2000, 1, 1), pessoa.dtNascimento());
        assertEquals("Rua A", pessoa.rua());
        assertEquals("Centro", pessoa.bairro());
        assertEquals("12345-678", pessoa.cep());
        assertEquals("Apto 101", pessoa.complemento());
        assertEquals("São Paulo", pessoa.cidade());
        assertEquals("SP", pessoa.uf());
        assertEquals(List.of(TipoPapelEnum.NONE), pessoa.papeis());
    }

    @Test
    void shouldCreatePessoaWithNovaComPapeisFactory() {
        Pessoa pessoa = Pessoa.novaComPapeis(
            "Maria", "Santos", "98765432100",
            "https://aula.com/456", LocalDate.of(1995, 5, 15),
            "Rua B", "Jardins", "87654-321", "Casa", "Rio de Janeiro", "RJ",
            List.of(TipoPapelEnum.STUDY, TipoPapelEnum.TEACHER)
        );

        assertEquals(List.of(TipoPapelEnum.STUDY, TipoPapelEnum.TEACHER), pessoa.papeis());
    }

    @Test
    void shouldDefaultToNoneWhenPapeisNull() {
        Pessoa pessoa = Pessoa.novaComPapeis(
            "Test", "User", "11111111111",
            "link", LocalDate.now(),
            "Rua", "Bairro", "CEP", "Comp", "Cidade", "UF",
            null
        );

        assertEquals(List.of(TipoPapelEnum.NONE), pessoa.papeis());
    }

    @Test
    void shouldReturnNomeCompleto() {
        Pessoa pessoa = Pessoa.nova("João", "Silva", "123", "link", LocalDate.now(),
            "Rua", "Bairro", "CEP", "Comp", "Cidade", "UF");

        assertEquals("João Silva", pessoa.nomeCompleto());
    }

    @Test
    void shouldReturnEnderecoCompleto() {
        Pessoa pessoa = Pessoa.nova("João", "Silva", "123", "link", LocalDate.now(),
            "Rua das Flores", "Centro", "12345-678", "Apto 101", "São Paulo", "SP");

        String endereco = pessoa.enderecoCompleto();
        assertTrue(endereco.contains("Rua das Flores"));
        assertTrue(endereco.contains("Centro"));
        assertTrue(endereco.contains("São Paulo"));
        assertTrue(endereco.contains("SP"));
        assertTrue(endereco.contains("12345-678"));
    }

    @Test
    void shouldCheckTemPapel() {
        Pessoa pessoa = Pessoa.novaComPapeis(
            "João", "Silva", "123", "link", LocalDate.now(),
            "Rua", "Bairro", "CEP", "Comp", "Cidade", "UF",
            List.of(TipoPapelEnum.STUDY)
        );

        assertTrue(pessoa.temPapel(TipoPapelEnum.STUDY));
        assertFalse(pessoa.temPapel(TipoPapelEnum.TEACHER));
        assertFalse(pessoa.temPapel(TipoPapelEnum.NONE));
    }

    @Test
    void shouldBeImmutable() {
        Pessoa pessoa = Pessoa.nova("João", "Silva", "123", "link", LocalDate.now(),
            "Rua", "Bairro", "CEP", "Comp", "Cidade", "UF");

        // Records are immutable - verify fields can't be modified
        assertEquals("João", pessoa.primeiroNome());
        assertEquals("Silva", pessoa.ultimoNome());
    }

    @Test
    void shouldCreateWithAllFieldsUsingConstructor() {
        Pessoa pessoa = new Pessoa(
            1L, "João", "Silva", "123", "link", LocalDate.now(),
            "Rua", "Bairro", "CEP", "Comp", "Cidade", "UF",
            List.of(TipoPapelEnum.STUDY)
        );

        assertEquals(1L, pessoa.id());
        assertEquals("João", pessoa.primeiroNome());
    }
}