package org.example.taskmanager;

import java.util.Scanner;

public class HelloApplication {
    public static void main(String[] args) {
        TaskManager manager = new TaskManager();
        Scanner scanner = new Scanner(System.in);
        manager.readFromFile();
        manager.checkMissedTasks();
        while(true){
            System.out.println("Выберите действие: ");
            System.out.println("1. Добавить задание");
            System.out.println("2. Посмотреть задания");
            System.out.println("3. Посмотреть просроченные задания");
            System.out.println("4. Изменить задание");
            System.out.println("5. Удалить задание");
            System.out.println("0. Выход");
            int choice = scanner.nextInt();
            switch (choice){
                case 1:
                    System.out.println("Выберите тип задания: 1 - обычное, 2 - с дедлайном");
                    int type = scanner.nextInt();
                    if(type!=1 && type!=2){ System.out.println("Неверный тип. Надо 1 или 2!"); return; }
                    else{ manager.addTask(type); }
                    break;
                case 2:
                    manager.getAllTasks();
                    break;
                case 3:
                    manager.checkMissedTasks();
                    break;
                case 4:
                    manager.getAllTasks();
                    manager.changeTask();
                    break;
                case 5:
                    manager.deleteTask();
                    break;
                case 0:
                    manager.saveToFile();
                    return;
            }
        }
    }
}