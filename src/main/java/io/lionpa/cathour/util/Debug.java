package io.lionpa.cathour.util;

public class Debug {

    private static final boolean debug = true;

    public static void log(String message){
        if (!debug) return;
        System.out.println(message);
    }
}
