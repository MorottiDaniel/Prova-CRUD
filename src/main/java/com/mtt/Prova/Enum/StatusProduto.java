package com.mtt.Prova.Enum;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum StatusProduto {
    DISPONIVEL(0),
    ESGOTADO(1),
    INATIVO(2);

    private final int valor;

    StatusProduto(int valor) {
        this.valor = valor;
    }

    @JsonCreator
    public static StatusProduto fromValue(int valor) {
        for (StatusProduto status : StatusProduto.values()) {
            if (status.valor == valor) {
                return status;
            }
        }
        throw new RuntimeException("Status Invalido "+ valor);
    }

    @JsonValue
    public String getValor() {
        StatusProduto status = fromValue(this.valor);
        return status.name();
    }

}
