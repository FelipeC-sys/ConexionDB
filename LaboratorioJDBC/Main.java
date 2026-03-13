import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        sc.close();

        EstudianteDAO dao = new EstudianteDAO();

        int opcion;

        do {

            System.out.println("1 Registrar estudiante");
            System.out.println("2 Salir");

            opcion = sc.nextInt();

            if (opcion == 1) {

                System.out.println("Documento:");
                String doc = sc.next();

                System.out.println("Nombre:");
                String nom = sc.next();

                System.out.println("Nota:");
                int nota = sc.nextInt();

                EstudianteVO est = new EstudianteVO(doc, nom, nota);

                String r = dao.registrar(est);

                if (r.equals("ok")) {

                    System.out.println("Registro exitoso");

                } else {

                    System.out.println("Error");
                }
            }

        } while (opcion != 2);
    }
}