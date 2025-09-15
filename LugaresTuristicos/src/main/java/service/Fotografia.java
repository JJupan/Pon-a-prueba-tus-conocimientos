package service;

public class Fotografia {
    private String tipoArchivo;
    private String path;
    private double tamanioKB;

    public Fotografia(String tipoArchivo, String path, double tamanioKB) {
        this.tipoArchivo = tipoArchivo;
        this.path = path;
        this.tamanioKB = tamanioKB;
    }


    public String getTipoArchivo() {
        return tipoArchivo;
    }

    public void setTipoArchivo(String tipoArchivo) {
        this.tipoArchivo = tipoArchivo;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public double getTamanioKB() {
        return tamanioKB;
    }

    public void setTamanioKB(double tamanioKB) {
        this.tamanioKB = tamanioKB;
    }


    public boolean validarTamanio() {
        return tamanioKB <= 100.0;
    }

    @Override
    public String toString() {
        return "Fotografia{" +
                "tipoArchivo='" + tipoArchivo + '\'' +
                ", path='" + path + '\'' +
                ", tamanioKB=" + tamanioKB +
                '}';
    }
}
