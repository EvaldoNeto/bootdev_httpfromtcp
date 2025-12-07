package com.eneto.bootdev.httpfromtcp.chapter1.l4;

import com.eneto.bootdev.httpfromtcp.ILessons;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;

public class L4ReadMessages implements ILessons {

    public void runLesson() {
        readLine8();
    }

    /**
     * read file 8 bytes at a time and print lines
     */
    public void readLine8() {
        String filePath = "messages.txt";

        byte[] b = new byte[8];
        int n;

        try (
                InputStream is = getClass().getClassLoader().getResourceAsStream(filePath);
                ByteArrayOutputStream bos = new ByteArrayOutputStream()
        ){
            while ((n = is.read(b)) != -1) {
                if (n < 8) {
                    for (int i = n; i < 8; i++) {
                        b[i] = '\0';
                    }
                }

                for (int i = 0; i < n; i++) {
                    if (b[i] == '\n') {
                        System.out.printf("read: %s\n", new String(bos.toByteArray()));
                        bos.reset();
                    } else {
                        bos.write(b[i]);
                    }
                }
            }
            System.out.printf("read: %s\n", new String(bos.toByteArray()));
        } catch (IOException err) {
            System.err.println(err);
        }
    }
}
