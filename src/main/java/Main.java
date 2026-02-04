import dao.UserDao;
import model.MenuOption;
import model.UserModel;

import java.time.LocalDate;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {

    private static final UserDao dao = new UserDao();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\nBem-vindo ao cadastro de usuários, selecione a opção:");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Atualizar");
            System.out.println("3 - Excluir");
            System.out.println("4 - Buscar por identificador");
            System.out.println("5 - Listar");
            System.out.println("6 - Sair");

            var userInput = scanner.nextInt();
            var selectedOption = MenuOption.values()[userInput - 1];

            switch (selectedOption) {
                case SAVE -> {
                    var user = dao.save(requestToSave());
                    System.out.printf("Usuário cadastrado %s", user);
                }
                case UPDATE ->  {
                    var user = dao.save(requestToUpdate());
                    System.out.printf("Usuário atualizado  %s", user);
                }
                case DELETE -> {
                    dao.delete(requestId());
                    System.out.println("Usuário excluido");
                }
                case FIND_BY_ID -> {
                    var id = requestId();
                    var user = dao.findById(id);
                    System.out.printf("Usuário com id %s", id);
                    System.out.println(user);
                }
                case FIND_ALL -> {
                    var users = dao.findAll();
                    System.out.println("Usuários cadastrados");
                    System.out.println("====================");
                    users.forEach(System.out::println);
                    System.out.println("======= FIM ========");
                }
                case EXIT -> System.exit(0);
            }
        }
    }

    private static UserModel requestToSave() {
        System.out.println("Informe o nome do usuário:");
        var name = scanner.next();

        System.out.println("Informe o e-mail do usuário:");
        var email = scanner.next();

        System.out.println("Informe a data de nascimento (dd/MM/yyyy):");
        var birthdayString = scanner.next();

        var formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        var birthdayLocalDate = LocalDate.parse(birthdayString, formatter);
        var birthday = birthdayLocalDate.atStartOfDay().atOffset(ZoneOffset.UTC);

        return new UserModel(0, name, email, birthday);
    }

    private static UserModel requestToUpdate() {
        System.out.println("Informe o identificador do usuário:");
        var id = scanner.nextLong();

        System.out.println("Informe o nome do usuário:");
        var name = scanner.next();

        System.out.println("Informe o e-mail do usuário:");
        var email = scanner.next();

        System.out.println("Informe a data de nascimento (dd/MM/yyyy):");
        var birthdayString = scanner.next();

        var formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        var birthdayLocalDate = LocalDate.parse(birthdayString, formatter);
        var birthday = birthdayLocalDate.atStartOfDay().atOffset(ZoneOffset.UTC);

        return new UserModel(id, name, email, birthday);
    }

    private static long requestId() {
        System.out.println("Informe o identificador do usuário:");
        return scanner.nextLong();
    }
}
