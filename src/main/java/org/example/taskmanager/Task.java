package org.example.taskmanager;

import exeptions.TaskPriorityException;
import exeptions.TaskTitleException;
import lombok.Getter;
import lombok.Setter;
import java.util.Scanner;

@Getter
@Setter
public class Task {
    private String title;
    private int priority;
    private boolean done;

    public Task() {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.println("Введите название задачи: ");
            title = scanner.nextLine();
            if (!title.matches("[А-Яа-я]+")){ title = null; throw new TaskTitleException();}
            System.out.println("Введите приоритет(1-10):");
            priority = scanner.nextInt();
            scanner.nextLine();
            if( priority>10||priority<1 ){ priority = 0; throw new TaskPriorityException(); }
            System.out.println("Задание выполнено? ");
            String newDone = scanner.nextLine();
            if (newDone.equals("да")||newDone.equals("Да")){ done = true; }
            else if (newDone.equals("нет")||newDone.equals("Нет")){ done = false; }
            else { System.out.println("Неверный тип!Считаем не завершенным"); done = false; }
        } catch (TaskTitleException ex){
            System.out.println("В названии должны быть только русские буквы!");
        } catch (TaskPriorityException ex){
            System.out.println("Приоритет должен быть 1-10!");
        }

    }

    public Task(String name, int priority, boolean done){
        this.title=name;
        this.priority=priority;
        this.done=done;
    }

    public Task(int zero){}

    void setDone(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Задание выполнено? ");
        String newDone = scanner.nextLine();
        if (newDone.equals("да")||newDone.equals("Да")){ done = true; }
        else if (newDone.equals("нет")||newDone.equals("Нет")){ done = false; }
        else { System.out.println("Неверный тип!Считаем не завершенным"); done = false; }
    }

    public String toString(){
        return ", Имя:" + title + ", Приоритет: " + priority + ", Завершенность: " + ((done)?"Завершена":"Не завершена");
    }

    public boolean getDone() {
        return done;
    }
}
