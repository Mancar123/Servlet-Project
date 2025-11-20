package com.man.repository;

public class project {

        private String name;

        public String getName() {
            return name;
        }


        public void setName(String name) {
            this.name = name;
        }

        public static void main(String[] args) {
            project p = new project();
            p.setName("Bob");
            System.out.println("Name: " + p.getName());
        }
    }

