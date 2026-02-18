package com.example.task16ya;

import java.util.ArrayList;

public class Costume {
    public int image;
    public String name;
    public String category;
    public int level;
    public ArrayList<String> accessories;

    public Costume(int image, String name, String category, int level, ArrayList<String> accessories) {
        this.image = image;
        this.name = name;
        this.category = category;
        this.level = level;
        this.accessories = accessories;
    }
}