public class ContaCorrente {
    double valor = 0;
    public double executarOperacao(Operacao opr){
        valor = valor + opr.operar();
        return valor;
    }
    public double getSaldo(){
        return valor;
    }
}