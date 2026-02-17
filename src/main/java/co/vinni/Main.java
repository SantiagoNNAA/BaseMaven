package co.vinni;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println(" Proyecto base tipo Maven-Java");
        co.vinni.util.operaciones oper = new co.vinni.util.operaciones();
        long resultado = oper.sumar("2", "2");
        System.out.println(resultado);
    }
}
