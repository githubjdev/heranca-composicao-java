package ex02.composicao.motor;

public class Carro {
	private Motor motor = new Motor();

	public void ligarCarro() {
		motor.ligar();
	}
}