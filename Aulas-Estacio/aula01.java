class prova{
    static float Simulado(float s1, float s2){
        return s1+s2;
    }
    static float NotaTotal(float s, float a){
        return s + a;
    }
    static float NotaFinal(float s){
        float avs = 6.3f;
        return avs + s;
    }
public static void main(String args[]) {
    float simulado = Simulado(0.2f, 0.6f);
    float av = 4.5f;
    String condicao;
    float notaTotal = NotaTotal(simulado, av);
    if (notaTotal < 6) {
        condicao = "Aprovado";
    }else{
        float NotaFinal = NotaFinal(simulado);
        if(NotaFinal > 6) ;
        condicao = "Aprovado";
    }else {
        condicao = "Reprovado";
    }
System.out.println(condicao);
}
}
