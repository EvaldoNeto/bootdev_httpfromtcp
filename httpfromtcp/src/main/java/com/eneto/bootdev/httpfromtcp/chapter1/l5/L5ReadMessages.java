package com.eneto.bootdev.httpfromtcp.chapter1.l5;

import com.eneto.bootdev.httpfromtcp.ILessons;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class L5ReadMessages implements ILessons {

    private final int BYTES_READ = 8;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    private final Queue<String> channel = new LinkedList<>();

    public void runLesson(){
        Future<Queue<String>> future;

        try {
            future = new L5ReadMessages().readAsync();
        } catch (Exception err) {
            System.err.println(err.getMessage());
            return;
        }

        try {
            Queue<String> ch = future.get();

            while (!ch.isEmpty()) {
                System.out.printf("read: %s\n", ch.poll());
            }
        } catch (Exception err) {
            System.err.printf("err: %s\n", err.getMessage());
        }
    }

    public Future<Queue<String>> readAsync() throws Exception {
        return executor.submit(() -> {
            String filePath = "messages.txt";

            try (InputStream is = getClass().getClassLoader().getResourceAsStream(filePath)) {
                return read(is);
            } catch (Exception ignore) {}
            return channel;
        });
    }

    private Queue<String> read(InputStream is) throws Exception {
        byte[] buffer = new byte[BYTES_READ];
        int n;

        try (ByteArrayOutputStream bos = new ByteArrayOutputStream()) {

            while ((n = is.read(buffer)) != -1) {
                if ( n < 8) {
                    for (int i = n; i < BYTES_READ; i++) {
                        buffer[i] = '\0';
                    }
                }

                for (int i = 0; i < n; i++) {
                    if (buffer[i] == '\n') {
                        channel.add(bos.toString());
                        bos.reset();
                    } else {
                        bos.write(buffer[i]);
                    }
                }
            }

            if (bos.size() > 0) {
                channel.add(bos.toString());
            }
        }

        return channel;
    }
}
