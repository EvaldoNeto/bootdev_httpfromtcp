package com.eneto.bootdev.httpfromtcp;

import com.eneto.bootdev.httpfromtcp.chapter1.l2.HelloTheStartup;
import com.eneto.bootdev.httpfromtcp.chapter1.l3.L3ReadMessages;
import com.eneto.bootdev.httpfromtcp.chapter1.l4.L4ReadMessages;

import java.util.HashSet;


public class Main {

    public static String validArgumentsMessage(HashSet<String> validArguments) {
        StringBuilder out = new StringBuilder();

        out.append("\n");

        for (String s:validArguments) {
            out.append("\t* ").append(s).append("\n\n");
            out.append("Usage: java -jar ./httofromtcp.jar --lesson=1.3 (this executes lesson 3 from chapter 1)\n");
        }
        return out.toString();
    }

    public static void main(String[] args) {
        HashSet<String> validArguments = new HashSet<>();
        String[] lessonArgs;
        ILessons lesson = null;

        validArguments.add("--lesson");

        if (args.length != 1) {
            System.out.printf("should receive only one argument, valid arguments: %s", validArgumentsMessage(validArguments));
            System.exit(1);
        }

        lessonArgs = args[0].split("=");

        if (lessonArgs.length != 2) {
            System.out.printf("wrong argument format, should be arg=some_value. Example:\n\t %s", validArgumentsMessage(validArguments));
            System.exit(1);
        }

        if (!validArguments.contains(lessonArgs[0])) {
            System.out.printf("invalid argument, valid arguments are: %s", validArgumentsMessage(validArguments));
            System.exit(1);
        }

        try {
            lesson = LessonsFacctory.getLesson(lessonArgs[1]);
        } catch (LessonDoesNotExistsException err) {
            System.out.printf("lesson %s does not exists, valid lessons are:\n%s\n", lessonArgs[1], LessonsFacctory.lessonsAvailableMessage());
            System.exit(1);
        }

        if (lesson == null) {
            System.out.printf("Unexpected error, could not execute lesson %s\n", lessonArgs[1]);
            System.exit(1);
        }

        lesson.runLesson();
        System.exit(0);
    }
}