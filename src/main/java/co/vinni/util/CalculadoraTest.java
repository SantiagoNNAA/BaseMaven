package co.vinni.test;

import co.vinni.util.operaciones;
import org.junit.Test;
import static org.junit.Assert.*;

public class CalculadoraTest {

    private operaciones calc = new operaciones();

    // Pruebas para el método sumar
    @Test
    public void testSumarStringsNormales() {
        long resultado = calc.sumar("2", "3");
        System.out.println("testSumarStringsNormales - Resultado: " + resultado);
        assertEquals("La suma de '2' y '3' debería ser 5", 5, resultado);
    }

    @Test
    public void testSumarConPrimerStringVacio() {
        long resultado = calc.sumar("", "3");
        System.out.println("testSumarConPrimerStringVacio - Resultado: " + resultado);
        assertEquals("Con primer string vacío, debería retornar 5", 5, resultado);
    }

    @Test
    public void testSumarConSegundoStringVacio() {
        long resultado = calc.sumar("2", "");
        System.out.println("testSumarConSegundoStringVacio - Resultado: " + resultado);
        assertEquals("Con segundo string vacío, debería retornar 5", 5, resultado);
    }

    @Test
    public void testSumarAmbosStringsVacios() {
        long resultado = calc.sumar("", "");
        System.out.println("testSumarAmbosStringsVacios - Resultado: " + resultado);
        assertEquals("Con ambos strings vacíos, debería retornar 5", 5, resultado);
    }

    @Test
    public void testSumarConLetras() {
        long resultado = calc.sumar("a", "b");
        System.out.println("testSumarConLetras - Resultado: " + resultado);
        assertEquals("Con letras, debería retornar 5", 5, resultado);
    }

    // Pruebas para el método multiplicar
    @Test
    public void testMultiplicarNormales() {
        long resultado = calc.multiplicar(3, 4);
        System.out.println("testMultiplicarNormales - Resultado: " + resultado);
        assertEquals("3 x 4 debería ser 12", 12, resultado);
    }

    @Test
    public void testMultiplicarPorUno() {
        long resultado = calc.multiplicar(7, 1);
        System.out.println("testMultiplicarPorUno - Resultado: " + resultado);
        assertEquals("7 x 1 debería ser 7", 7, resultado);
    }

    @Test
    public void testMultiplicarPorCero() {
        long resultado = calc.multiplicar(5, 0);
        System.out.println("testMultiplicarPorCero - Resultado: " + resultado);
        assertEquals("5 x 0 debería ser 0", 0, resultado);
    }
}
