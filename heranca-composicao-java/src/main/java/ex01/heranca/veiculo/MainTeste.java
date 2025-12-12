package ex01.heranca.veiculo;
public class MainTeste {
    public static void main(String[] args) {
        Veiculo carro = new Carro();
        Veiculo moto = new Moto();
        carro.mover();
        moto.mover();
    }
}