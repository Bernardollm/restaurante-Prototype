package Prototype;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RestauranteTest {

    @Test
    void deveClonarPrato() {

        Prato pratoOriginal =
                new Prato(
                        "Lasanha",
                        35.0
                );

        Prato pratoClone =
                (Prato) pratoOriginal.clonar();

        assertEquals(
                pratoOriginal.getNome(),
                pratoClone.getNome()
        );

        assertEquals(
                pratoOriginal.getPreco(),
                pratoClone.getPreco()
        );
    }

    @Test
    void cloneDeveSerObjetoDiferente() {

        Prato pratoOriginal =
                new Prato(
                        "Pizza",
                        50.0
                );

        Prato pratoClone =
                (Prato) pratoOriginal.clonar();

        assertNotSame(
                pratoOriginal,
                pratoClone
        );
    }

    @Test
    void alterarCloneNaoDeveAlterarOriginal() {

        Prato pratoOriginal =
                new Prato(
                        "Hambúrguer",
                        25.0
                );

        Prato pratoClone =
                (Prato) pratoOriginal.clonar();

        pratoClone.setNome("Hambúrguer Duplo");

        assertNotEquals(
                pratoOriginal.getNome(),
                pratoClone.getNome()
        );
    }
}
