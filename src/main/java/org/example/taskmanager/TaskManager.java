package org.example.taskmanager;

import lombok.Getter;
import lombok.Setter;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

import static java.lang.Integer.parseInt;

@Getter
@Setter
public class TaskManager {
    private ArrayList<Task> tasks = new ArrayList<>();

    public Task getByPriority(int priority){
        for (Task task : tasks) {
            if (task.getPriority() == priority) {
                return task;
            }
        }
        return null;
    }

    public Task getByTaskName(String taskName){
        for (Task task : tasks) {
            if (task.getTitle().equalsIgnoreCase(taskName)) {
                System.out.println(taskName + task.getTitle() + "\n");
                return task;
            }
        }
        return null;
    }

    public void addTask(int type){
        Task task;
        if(type==1) {
            task = new Task();
            tasks.add(task);
        } else if (type==2){
            task = new TimedTask();
            tasks.add(task);
        } else { System.out.println("Error!");}
    }

    public void checkMissedTasks(){
        for (Task task : tasks) {
            if (task instanceof TimedTask) {
                if (((TimedTask) task).isMissed()) {
                    System.out.println("Task: " + task.getTitle() + "is missed. It`s deadline were " + ((TimedTask) task).getDeadline());
                }
            }
        }
    }

    public void getAllTasks(){
        for (int i =0;i<tasks.size();i++){
            System.out.println("Номер: " + i + tasks.get(i).toString());
        }
    }

    public void changeTask(){
        Scanner scanner = new Scanner(System.in);
        int i = scanner.nextInt();
        System.out.println(tasks.size());
        if(i+1>tasks.size()||i+1<tasks.size()){
            System.out.println("Нет задания с таким номером");
            return;
        }
        System.out.println("Что вы хотите поменять?");
        System.out.println("1. Название задания");
        System.out.println("2. Приоритет");
        System.out.println("3. Завершенность");
        if(tasks.get(i) instanceof TimedTask) { System.out.println("4. Дедлайн"); }
        int choice = scanner.nextInt();
        scanner.nextLine();
        if((choice>4 && tasks.get(i) instanceof TimedTask )|| choice>3 || choice<1){
            System.out.println("Error!!!");
            return;
        }
        switch (choice){
            case 1:
                System.out.println();
                String newTitle = scanner.nextLine();
                tasks.get(i).setTitle(newTitle);
                break;
            case 2:
                System.out.println();
                int newPriority = scanner.nextInt();
                scanner.nextLine();
                tasks.get(i).setPriority(newPriority);
                break;
            case 3:
                tasks.get(i).setDone();
                break;
            case 4:
                if(tasks.get(i) instanceof TimedTask){
                    TimedTask task = (TimedTask) tasks.get(i);
                    task.setDeadline();
                }
                break;
        }
    }

    public void saveToFile() {
        try(BufferedWriter writer = new BufferedWriter(new FileWriter("tasks.txt"))){
            for(int i=0;i<tasks.size();i++){
                writer.write("Номер: " + i + tasks.get(i).toString());
                writer.write("\n");
            }
        }
        catch (IOException ex){
            System.out.println(ex.getMessage());
        }
    }

    void readFromFile(){
        try(BufferedReader reader = new BufferedReader(new FileReader("tasks.txt"))){
            String lines;
            while ((lines = reader.readLine()) != null){
                String[] line = lines.split(",");
                if(line.length >= 4) {
                    String[] nameLine = line[1].split(":");
                    Task task = new Task(0);
                    if (nameLine.length == 2) {
                       String name = nameLine[1].trim();
                       task.setTitle(name);
                    }
                    String[] priorityLine = line[2].split(":");
                    if (priorityLine.length == 2) {
                        int priority = parseInt(priorityLine[1].trim());
                        task.setPriority(priority);
                    }
                    String[] doneLine = line[3].split(":");
                    if (doneLine.length == 2) {
                        String isDone = doneLine[1].trim();
                        boolean done = isDone.equals("Завершена");
                        task.setDone(done);
                    }
                    if(line.length==5){
                        String[] deadlineLine = line[4].split(":");
                        Task deadlineTask = new TimedTask(task.getTitle(),task.getPriority(),task.getDone(),LocalDate.parse(deadlineLine[1].trim()));
                        tasks.add(deadlineTask);
                    }
                    else{
                        tasks.add(task);
                    }
                }
            }
        }
        catch (IOException ex){
            System.out.println(ex.getMessage());
        }
    }

    void deleteTask(){
        System.out.println("Введите название задания для удаления: ");
        Scanner scanner = new Scanner(System.in);
        String taskName = scanner.nextLine();
        Task taskToRemove = getByTaskName(taskName);
        if(taskToRemove!=null) {
            tasks.remove(taskToRemove);
            System.out.println("Удалено!" + taskToRemove.getTitle());
        } else {
            System.out.println("Задача '" + taskName + "' не найдена!");
        }
    }
}
