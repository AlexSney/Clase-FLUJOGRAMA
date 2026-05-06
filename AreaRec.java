import java.util.Scanner;

public class AreaRec {
public void CalcularArea(){
Double longitud ,altura ,area ;
Scanner sc = new Scanner (System.in);

System.out.print("Ingrese la medida de la base:");
longitud = sc.nextDouble();
System.out.print("Ingrese la medida de la altura:");
altura = sc.nextDouble();

area = longitud * altura;
System.out.println("EL area de el rectangulo es:" + area);

}

}