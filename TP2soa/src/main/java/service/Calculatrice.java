package service;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

@WebService(name = "CalculatriceService", targetNamespace = "http://service/")
public class Calculatrice {

    @WebMethod(operationName = "somme")
    public double somme(
            @WebParam(name = "a") double a,
            @WebParam(name = "b") double b) {

        System.out.println("Exécution de somme: " + a + " + " + b);
        double result = a + b;
        System.out.println("Résultat: " + result);
        return result;
    }

    @WebMethod(operationName = "multiplication")
    public double multiplication(
            @WebParam(name = "a") double a,
            @WebParam(name = "b") double b) {

        System.out.println("Exécution de multiplication: " + a + " * " + b);
        double result = a * b;
        System.out.println("Résultat: " + result);
        return result;
    }

    @WebMethod(operationName = "soustraction")
    public double soustraction(
            @WebParam(name = "a") double a,
            @WebParam(name = "b") double b) {

        System.out.println("Exécution de soustraction: " + a + " - " + b);
        double result = a - b;
        System.out.println("Résultat: " + result);
        return result;
    }

    @WebMethod(operationName = "division")
    public double division(
            @WebParam(name = "a") double a,
            @WebParam(name = "b") double b) {

        System.out.println("Exécution de division: " + a + " / " + b);
        if (b == 0) {
            throw new IllegalArgumentException("Division par zéro impossible");
        }
        double result = a / b;
        System.out.println("Résultat: " + result);
        return result;
    }
}