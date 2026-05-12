package entities;

import enums.EventoTipo;

import java.time.LocalDate;

public class Evento {
    private Local local;
    private EventoTipo tipo;
    private LocalDate data;

    public Local getLocal() {
        return local;
    }

    public void setLocal(Local local) {
        this.local = local;
    }

    public EventoTipo getTipo() {
        return tipo;
    }

    public void setTipo(EventoTipo tipo) {
        this.tipo = tipo;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }
}
