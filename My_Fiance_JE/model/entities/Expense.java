package model.entities;
import java.time.LocalDate;
public class Expense {
    private Long id;
    private String descripcion;
    private double valor;
    private LocalDate fecha;
    private String categoria;
    private boolean activo = true;
    public Long getId(){ return id; }
    public void setId(Long id){ this.id = id; }
    public String getDescripcion(){ return descripcion; }
    public void setDescripcion(String descripcion){ this.descripcion = descripcion; }
    public double getValor(){ return valor; }
    public void setValor(double valor){ this.valor = valor; }
    public LocalDate getFecha(){ return fecha; }
    public void setFecha(LocalDate fecha){ this.fecha = fecha; }
    public String getCategoria(){ return categoria; }
    public void setCategoria(String categoria){ this.categoria = categoria; }
    public boolean isActivo(){ return activo; }
    public void setActivo(boolean activo){ this.activo = activo; }
}
