public class AtividadeFisica {

    protected int intensidade;
    protected int duracaoEmMinutos;

    public int calcularCalorias(){
        calorias = intensidade * duracaoEmMinutos * 5;
        return calorias;
    }

}
