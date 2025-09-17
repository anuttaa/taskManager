package org.example.taskmanager;

import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

@Getter
@Setter
public class TimedTask extends Task {
    private LocalDate deadline;

    TimedTask(){
        super();
        Scanner scanner = new Scanner(System.in);
        try {
            String newDeadline;
            System.out.println("Введите дедлайн: ");
            newDeadline = scanner.nextLine();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
            deadline = LocalDate.parse(newDeadline,formatter);
        } catch (Exception ex){
            System.out.println("Неправильный формат даты!");
        }
    }

    TimedTask(String name, int priority, boolean done, LocalDate deadline){
        super(name,priority,done);
        this.deadline=deadline;
    }

    TimedTask(int zero){}

    void setDeadline(){
        Scanner scanner = new Scanner(System.in);
        try {
            String newDeadline;
            System.out.println("Введите дедлайн: ");
            newDeadline = scanner.nextLine();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
            deadline = LocalDate.parse(newDeadline,formatter);
        } catch (Exception ex){
            System.out.println("Неправильный формат даты!");
        }
    }

    boolean isMissed() {
        LocalDate now = LocalDate.now();
        return now.isAfter(deadline);
    }

    public String toString(){
        return super.toString() + ", Дедлайн: " + deadline;
    }
}
