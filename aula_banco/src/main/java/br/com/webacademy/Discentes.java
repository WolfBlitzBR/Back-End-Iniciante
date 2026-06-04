package br.com.webacademy;

public record Discentes (Long id, String nome, Integer quantidade, Double valor){
    
    public Discentes(String nome, Integer quantidade, Double valor) {
        this(null, nome, quantidade, valor);
    }
}

