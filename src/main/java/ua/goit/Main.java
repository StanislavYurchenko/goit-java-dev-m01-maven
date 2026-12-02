package ua.goit;

import com.google.gson.Gson;


public class Main {
    static void main() {
        Gson gson = new Gson();
        Person me = new Person("Stanislav", "Yurchenko");

        String fullNameJson = gson.toJson(me);

        System.out.println(fullNameJson);
    }
}
