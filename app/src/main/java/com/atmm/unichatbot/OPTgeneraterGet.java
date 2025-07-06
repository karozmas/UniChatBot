package com.atmm.unichatbot;

import android.graphics.MeshSpecification;

import java.util.Random;

public class OPTgeneraterGet {
    private String OPT;

    Random rand = new Random();
    public OPTgeneraterGet() {
        MeshSpecification RandomString;
        OPT = String.valueOf(1000+rand.nextInt(9000)); ;
    }

    public String getOPT() {
        return OPT;
    }
    public String getOPTtime() {
        String timestamp = String.valueOf(System.currentTimeMillis());
     return timestamp;
    }
}
