package com.eneto.bootdev.httpfromtcp;

import com.eneto.bootdev.httpfromtcp.chapter1.l2.HelloTheStartup;
import com.eneto.bootdev.httpfromtcp.chapter1.l3.L3ReadMessages;
import com.eneto.bootdev.httpfromtcp.chapter1.l4.L4ReadMessages;
import com.eneto.bootdev.httpfromtcp.chapter1.l5.L5ReadMessages;

import java.util.HashMap;
import java.util.Map;

public class LessonsFacctory {
    static Map<String, ILessons> lessonsInterfaceMap = new HashMap<>();

    static {
        lessonsInterfaceMap.put("1.2", new HelloTheStartup());
        lessonsInterfaceMap.put("1.3", new L3ReadMessages());
        lessonsInterfaceMap.put("1.4", new L4ReadMessages());
        lessonsInterfaceMap.put("1.5", new L5ReadMessages());
    }

    public static String lessonsAvailableMessage() {
        StringBuilder lessons = new StringBuilder();

        for (String l:lessonsInterfaceMap.keySet()) {
            lessons.append("\t* ").append(l).append("\n");
        }
        return lessons.toString();
    }

    public static ILessons getLesson(String lesson) throws LessonDoesNotExistsException {

        if (!lessonsInterfaceMap.containsKey(lesson)) {
            throw new LessonDoesNotExistsException(lesson + " does not exist");
        }

        return lessonsInterfaceMap.get(lesson);
    }
}
