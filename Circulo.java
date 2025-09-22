class Circulo extends Figura {
    private String radio; 

    public Circulo(String radio) {
        this.radio = radio;
    }

    @Override
    public long calcularArea() {
        long r = Long.parseLong(radio);
        return (long) (Math.PI * r * r);
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Área del círculo: " + calcularArea());
    }
}
