class Cuadrado extends Figura {
    private String lado; 

    public Cuadrado(String lado) {
        this.lado = lado;
    }

    @Override
    public long calcularArea() {
        long l = Long.parseLong(lado); 
        return l * l;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Área del cuadrado: " + calcularArea());
    }
}