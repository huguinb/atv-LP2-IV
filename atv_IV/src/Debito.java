public class Debito extends Operacao {
    double i;
    public Debito(double i) {
        valor = i;
    }
    public double operar(){
       i = valor * -1;
        return i;
    }
}
