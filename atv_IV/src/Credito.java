public class Credito extends Operacao {
    double i;
    public Credito(double i) {
        valor = i;
    }
    public double operar(){
        return valor;
    }
}