package whitebox.test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ValidadorCNPJTest {

    @Test
    void ct01_cnpjNulo_retornaFalse() {
        assertFalse(ValidadorCNPJ.validar(null));
    }

    @Test
    void ct02_tamanhoInvalido_retornaFalse() {
        assertFalse(ValidadorCNPJ.validar("12ABC34501"));
    }

    @Test
    void ct03_baseComCaractereInvalido_retornaFalse() {
        assertFalse(ValidadorCNPJ.validar("12ABC34501#E01"));
    }

    @Test
    void ct04_dvsNaoNumericos_retornaFalse() {
        assertFalse(ValidadorCNPJ.validar("12ABC34501DEAB"));
    }

    @Test
    void ct05_cnpjValido_retornaTrue() {
        assertTrue(ValidadorCNPJ.validar("12ABC34501DE35"));
    }

    @Test
    void ct06_dvsIncorretos_retornaFalse() {
        assertFalse(ValidadorCNPJ.validar("12ABC34501DE99"));
    }

    @Test
    void ct07_cnpjComMascara_retornaTrue() {
        assertTrue(ValidadorCNPJ.validar("12.ABC345/01DE-35"));
    }
}