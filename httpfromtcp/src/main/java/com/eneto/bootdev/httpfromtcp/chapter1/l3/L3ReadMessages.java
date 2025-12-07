package com.eneto.bootdev.httpfromtcp.chapter1.l3;

import com.eneto.bootdev.httpfromtcp.ILessons;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;

public class L3ReadMessages implements ILessons {

    /**
     * read file 8 bytes at a time
     */

    public void runLesson() {
        read8();
    }

    public void read8() {
        String filePath = "messages.txt";

        byte[] b = new byte[8];
        int n;

        try (InputStream ios = getClass().getClassLoader().getResourceAsStream(filePath)){
            while ((n = ios.read(b)) != -1) {
                if ( n < 8) {
                    for (int i = n; i < 8; i++) {
                        b[i] = '\0';
                    }
                }
                String s = new String(b);
                System.out.printf("read: %s\n", s);
            }

        } catch (IOException err) {
            System.err.println(err);
        }
    }
}
