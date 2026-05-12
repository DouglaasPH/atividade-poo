package entities;

import enums.IngressoTipo;

public class Ingresso {
    private Evento evento;
    private Float valor;
    private Number numeroDeAssentos;
    private IngressoTipo tipo;
    private boolean pagamentoRealizado;

    public Float getValor() {
        return valor;
    }

    public void setValor(Float valor) {
        this.valor = valor;
    }

    public Number getNumeroDeAssentos() {
        return numeroDeAssentos;
    }

    public void setNumeroDeAssentos(Number numeroDeAssentos) {
        this.numeroDeAssentos = numeroDeAssentos;
    }

    public IngressoTipo getTipo() {
        return tipo;
    }

    public void setTipo(IngressoTipo tipo) {
        this.tipo = tipo;
    }

    public boolean isPagamentoRealizado() {
        return pagamentoRealizado;
    }

    public void setPagamentoRealizado(boolean pagamentoRealizado) {
        this.pagamentoRealizado = pagamentoRealizado;
    }

    public Evento getEvento() {
        return evento;
    }

    public void setEvento(Evento evento) {
        this.evento = evento;
    }
}
