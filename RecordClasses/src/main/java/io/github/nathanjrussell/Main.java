package io.github.nathanjrussell;

import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ArrayList<RecordCourse> courses = new ArrayList<>();

        courses.add(new RecordCourse(
                3,
                310,
                "CSE",
                "Discrete Structures",
                "An introduction to mathematical reasoning for computer science.",
                "Alice",
                "Johnson",
                new ArrayList<>()
        ));

        courses.add(new RecordCourse(
                4,
                235,
                "CSE",
                "Data Structures",
                "Covers linked lists, stacks, queues, trees, and graphs.",
                "Bob",
                "Smith",
                new ArrayList<>()
        ));

        courses.add(new RecordCourse(
                3,
                101,
                "MATH",
                "Calculus I",
                "Limits, derivatives, and applications of differential calculus.",
                "Carol",
                "Davis",
                new ArrayList<>()
        ));

        courses.add(new RecordCourse(
                3,
                201,
                "ENG",
                "Technical Writing",
                "Focuses on communication of technical concepts in clear written form.",
                "David",
                "Thompson",
                new ArrayList<>()
        ));



        courses.add(new RecordCourse(
                4,
                412,
                "CSE",
                "Algorithms",
                "Design and analysis of algorithms including sorting, searching, and graph problems.",
                "Eve",
                "Williams",
                new ArrayList<>()
        ));

        courses.add(new RecordCourse(
                3,
                101,
                "MATH",
                "Calculus I",
                "Limits, derivatives, and applications of differential calculus.",
                "Carol",
                "Davis",
                new ArrayList<>()
        ));



        for (RecordCourse course : courses) {
            System.out.println(course);
        }

        courses.getLast().stringArray().add("Nathan");
        courses.getLast().stringArray().add("Russell");
        courses.get(2).stringArray().add("Something Different");

        System.out.println(
                courses.getLast().equals(courses.get(2))
        );

        System.out.println(courses.getLast().hashCode());
        System.out.println(courses.get(2).hashCode());


    }
}