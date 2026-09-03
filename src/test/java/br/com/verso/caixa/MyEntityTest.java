package br.com.verso.caixa;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MyEntityTest {

    @Test
    void shouldStoreAndReadFieldValue() {
        MyEntity entity = new MyEntity();
        entity.field = "field-1";

        assertEquals("field-1", entity.field);
    }
}
