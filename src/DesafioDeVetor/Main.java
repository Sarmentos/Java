package DesafioDeVetor;

import DesafioDeVetor.Room.Room;

import java.util.Scanner;

public class Main {
    private Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        new Main().run();
    }

    private void run(){
        Room[] rooms = new Room[10];

        System.out.print("How many rooms will be rented ? ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= n; i++){
            dataRen(i, rooms);
        }

        printRooms(rooms);
    }

    private void dataRen(int number, Room[] rooms){
        System.out.println();
        System.out.println("Rent #" + number + ":");

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("Room: ");
        int roomNumeber = sc.nextInt();
        sc.nextLine();

        rooms[roomNumeber] = new Room(name, email);
    }

    private void printRooms(Room[] rooms){
        System.out.println("");
        System.out.println("Busy rooms");

        for (int i =0; i < rooms.length; i++){
            if (rooms[i] != null){
                System.out.println(i + ": "
                + rooms[i].getName() + ","
                + rooms[i].getEmail());
            }
        }
    }
}
