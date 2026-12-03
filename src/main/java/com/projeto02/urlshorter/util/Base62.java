package com.projeto02.urlshorter.util;

public class Base62 {

    private static final String ALFABETO_BASE_62 =
            "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final int BASE = ALFABETO_BASE_62.length();

    // numero (id do banco) -> codigo curto
    public static String codificar(Long id) {
        if (id == null || id < 0) {
            throw new IllegalArgumentException("ID inválido");
        }
        if (id == 0) {
            return String.valueOf(ALFABETO_BASE_62.charAt(0)); // "0"
        }

        StringBuilder codigo = new StringBuilder();
        long valor = id;

        while (valor > 0) {
            int resto = (int) (valor % BASE);
            codigo.append(ALFABETO_BASE_62.charAt(resto));
            valor /= BASE;
        }

        return codigo.reverse().toString();
    }

    // codigo curto -> número (pra quando alguem acessar a URL curta)
    public static Long decodificar(String codigo) {
        if (codigo == null || codigo.isEmpty()) {
            throw new IllegalArgumentException("Código inválido");
        }

        long id = 0;
        for (char c : codigo.toCharArray()) {
            int posicao = ALFABETO_BASE_62.indexOf(c);
            if (posicao < 0) {
                throw new IllegalArgumentException("Caractere inválido: " + c);
            }
            id = id * BASE + posicao;
        }
        return id;
    }
}
