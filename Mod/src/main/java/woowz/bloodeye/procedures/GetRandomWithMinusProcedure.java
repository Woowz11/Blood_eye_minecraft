package woowz.bloodeye.procedures;

public class GetRandomWithMinusProcedure {
	public static double execute() {
		return (Math.random() - 0.5) * 2;
	}
}
