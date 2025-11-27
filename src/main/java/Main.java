import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String[] persons = new String[4];
        int[] phoneNumbers = new int[persons.length];
        Scanner scanner = new Scanner(System.in);
        int contactsCount = 0;

        System.out.println("\nДобрый день!");

        while (true) {
            System.out.println("\nВыберете действие:");
            System.out.println("1 - Добавить новый контакт");
            System.out.println("2 - Посмотреть все контакты");
            System.out.println("3 - Найти контакт по имени");
            System.out.println("4 - Удалить контакт");
            System.out.println("5 - Выйти\n");

            String line = scanner.nextLine().trim();
            int action = (!line.isEmpty()) && (line.equals("1")
                    || line.equals("2")
                    || line.equals("3")
                    || line.equals("4")
                    || line.equals("5")) ? Integer.parseInt(line) : 0;

            if (action == 1) {
                boolean isActive = true;

                while (isActive) {
                    if (contactsCount == persons.length) {
                        System.out.println("\nСписок контактов заполнен! Удалите ненужные контакты\n");
                        break;
                    }

                    System.out.print("Введите имя: ");
                    String name = scanner.nextLine().trim();
                    if (name.isEmpty()) {
                        System.out.println("Вы ничего не ввели!");
                        isActive = false;
                        break;
                    }

                    boolean isExistContact = false;
                    for (int i = 0; i < persons.length; i++) {
                        if (persons[i] != null && persons[i].equals(name)) {
                            System.out.println("\nЭтот контакт уже есть в списке!");
                            isExistContact = true;
                            break;
                        }
                    }

                    if (isExistContact) {
                        break;
                    }

                    for (int i = 0; i < persons.length; i++) {
                        if (persons[i] == null) {
                            persons[i] = name;
                            isActive = false;
                            break;
                        }
                    }

                    System.out.print("Введите номер телефона: ");
                    String number = scanner.nextLine();
                    int phone = 0;
                    boolean isCorrectValue = number.matches("\\d+");

                    if (number.isEmpty()) {
                        System.out.println("Вы ничего не ввели!");
                        for (int j = 0; j < persons.length; j++) {
                            if (persons[j] == null) {
                                persons[j - 1] = null;
                                break;
                            } else if (j == persons.length - 1) {
                                persons[j] = null;
                                break;
                            }
                        }
                        isActive = false;
                        break;
                    } else if (!isCorrectValue) {
                        System.out.println("Некорректный номер телефона! повторите ввод");
                        for (int j = 0; j < persons.length; j++) {
                            if (persons[j] == null) {
                                persons[j - 1] = null;
                                break;
                            } else if (j == persons.length - 1) {
                                persons[j] = null;
                                break;
                            }
                        }
                        isActive = false;
                        break;
                    } else {
                        phone = Integer.parseInt(number);
                    }

                    boolean isExistPhoneNumber = false;
                    for (int i = 0; i < phoneNumbers.length; i++) {
                        if (phoneNumbers[i] == phone) {
                            System.out.println("\nЭтот номер телефона уже есть в списке!");
                            for (int j = 0; j < persons.length; j++) {
                                if (persons[j] == null) {
                                    persons[j - 1] = null;
                                    break;
                                } else if (j == persons.length - 1) {
                                    persons[j] = null;
                                    break;
                                }
                            }
                            isExistPhoneNumber = true;
                            break;
                        }
                    }

                    if (isExistPhoneNumber) {
                        break;
                    }

                    for (int i = 0; i < phoneNumbers.length; i++) {
                        if (phoneNumbers[i] == 0) {
                            phoneNumbers[i] = phone;
                            System.out.println("\nКонтакт успешно добавлен!\n");
                            isActive = false;
                            contactsCount++;
                            break;
                        }
                    }
                }
            } else if (action == 2) {
                if (contactsCount == 0) {
                    System.out.println("Список контактов пуст!");
                } else {
                    String[] listOfContacts = Arrays.copyOf(persons, persons.length);
                    for (int i = 0; i < phoneNumbers.length; i++) {
                        if (listOfContacts[i] != null) {
                            listOfContacts[i] = listOfContacts[i] + " - " + phoneNumbers[i];
                        }
                    }
                    System.out.println("Список контактов:");
                    for (String listOfContact : listOfContacts) {
                        if (listOfContact != null) {
                            System.out.println(listOfContact);
                        }
                    }

                }
            } else if (action == 3) {
                if (contactsCount == 0) {
                    System.out.println("Список контактов пуст!");
                    continue;
                }
                System.out.print("Введите имя контакта: ");
                String name = scanner.nextLine().trim();
                if (name.isEmpty()) {
                    System.out.println("Вы ничего не ввели!");
                } else {
                    boolean isExist = false;
                    for (int i = 0; i < persons.length; i++) {
                        if (persons[i] != null && persons[i].equals(name)) {
                            isExist = true;
                            System.out.println("Контакт:\n" + persons[i] + " - " + phoneNumbers[i]);
                        }
                    }
                    if (!isExist) {
                        System.out.println("Такого контакта нет в списке!");
                    }
                }
            } else if (action == 4) {
                if (contactsCount == 0) {
                    System.out.println("Список контактов пуст!");
                    continue;
                }
                System.out.print("Введите имя контакта для удаления: ");
                String name = scanner.nextLine().trim();
                if (name.isEmpty()) {
                    System.out.println("Вы ничего не ввели!");
                } else {
                    for (int i = 0; i < persons.length; i++) {
                        if (persons[i] != null && persons[i].equals(name)) {
                            persons[i] = null;
                            phoneNumbers[i] = 0;
                            if (i == 0) {
                                for (int j = 0; j < persons.length; j++) {
                                    if (j != persons.length - 1) {
                                        persons[j] = persons[j + 1];
                                        phoneNumbers[j] = phoneNumbers[j + 1];
                                    } else {
                                        persons[j] = null;
                                        phoneNumbers[j] = 0;
                                        break;
                                    }
                                }
                            } else if (i != 0 && i != persons.length - 1) {
                                for (int j = i; j < persons.length; j++) {
                                    if (j != persons.length - 1) {
                                        persons[j] = persons[j + 1];
                                        phoneNumbers[j] = phoneNumbers[j + 1];
                                    } else {
                                        persons[j] = null;
                                        phoneNumbers[j] = 0;
                                        break;
                                    }
                                }
                            }
                            contactsCount--;
                            System.out.println("Контакт успешно удален!");
                            break;
                        } else if ((persons[i] == null || !persons[i].equals(name)) && i == persons.length - 1) {
                            System.out.println("Такого контакта нет в списке!");
                        }
                    }
                }
            } else if (action == 5) {
                System.out.println("До встречи!");
                break;
            } else {
                System.out.println("\nВведено некорректное значение!\nПовторите ввод\n");
            }
        }
    }
}
