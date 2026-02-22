import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int opcion;

        do {
            System.out.println("\n===== MENÚ =====");
            System.out.println("1. Variables");
            System.out.println("2. Operaciones matemáticas");
            System.out.println("3. Operaciones lógicas");
            System.out.println("4. Clasificación edad");
            System.out.println("5. Día de la semana");
            System.out.println("6. Login");
            System.out.println("0. Salir");

            System.out.print("Seleccione opción: ");
            opcion = Integer.parseInt(sc.nextLine());

            switch (opcion) {
                case 1: variables(); break;
                case 2: matematicas(); break;
                case 3: logicas(); break;
                case 4: edad(); break;
                case 5: dia(); break;
                case 6: login(); break;
            }

        } while (opcion != 0);

        System.out.println("Programa finalizado");
    }

    static void variables(){
        System.out.print("Edad: ");
        int edad = Integer.parseInt(sc.nextLine());

        System.out.print("Salario: ");
        double salario = Double.parseDouble(sc.nextLine());

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Activo true/false: ");
        boolean activo = Boolean.parseBoolean(sc.nextLine());

        System.out.println(edad+" "+salario+" "+nombre+" "+activo);
    }

    static void matematicas(){
        System.out.print("Número 1: ");
        int a = Integer.parseInt(sc.nextLine());

        System.out.print("Número 2: ");
        int b = Integer.parseInt(sc.nextLine());

        System.out.println("Suma "+(a+b));
        System.out.println("Resta "+(a-b));
        System.out.println("Mult "+(a*b));
        if(b!=0) System.out.println("Div "+(a/b));
    }

    static void logicas(){
        System.out.print("Número 1: ");
        int x = Integer.parseInt(sc.nextLine());

        System.out.print("Número 2: ");
        int y = Integer.parseInt(sc.nextLine());

        System.out.println("Mayor "+(x>y));
        System.out.println("Menor "+(x<y));
        System.out.println("Igual "+(x==y));
        System.out.println("AND "+((x>0)&&(y>0)));
        System.out.println("OR "+((x>0)||(y>0)));
    }

    static void edad(){
        System.out.print("Edad: ");
        int e = Integer.parseInt(sc.nextLine());

        if(e<12) System.out.println("Niño");
        else if(e<=17) System.out.println("Adolescente");
        else if(e<=59) System.out.println("Adulto");
        else System.out.println("Adulto mayor");
    }

    static void dia(){
        System.out.print("Número 1-7: ");
        int d = Integer.parseInt(sc.nextLine());

        switch(d){
            case 1:System.out.println("Lunes");break;
            case 2:System.out.println("Martes");break;
            case 3:System.out.println("Miércoles");break;
            case 4:System.out.println("Jueves");break;
            case 5:System.out.println("Viernes");break;
            case 6:System.out.println("Sábado");break;
            case 7:System.out.println("Domingo");break;
            default:System.out.println("Inválido");
        }
    }

    static void login(){
        String userC="admin";
        String passC="1234";

        System.out.print("Usuario: ");
        String u=sc.nextLine();

        System.out.print("Password: ");
        String p=sc.nextLine();

        if(u.equals(userC)){
            if(p.equals(passC)) System.out.println("Acceso concedido");
            else System.out.println("Contraseña incorrecta");
        }else System.out.println("Usuario no registrado");
    }
}