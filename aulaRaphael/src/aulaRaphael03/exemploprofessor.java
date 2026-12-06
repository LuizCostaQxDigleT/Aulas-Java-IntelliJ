package aulaRaphael03;

public class exemploprofessor {
	public static void main(String[] args) {
		Aluno a1 = new Aluno("Pateta", 33, 123);
		System.out.println(a1.toString());
		
		Professor p1 = new Professor("Raphael", 42, "Programação OO");
		System.out.println(p1.toString());

	}

}
