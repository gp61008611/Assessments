package org.shvgp;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to the Skill Assessment System!");

        // Example flow
        User user = new User("John Doe");
        Skill skill = new Skill("Java Programming", "L1");
        Assessment assessment = new Assessment(skill);

        System.out.println("Starting assessment for " + user.getName() + " on " + skill.getName() + " at " + skill.getProficiencyLevel());
        Result result = assessment.start();
        System.out.println("Assessment completed. Result: " + result.getFeedback());
    }
}
