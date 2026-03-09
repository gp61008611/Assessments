package org.shvgp;

public class Assessment {
    private Skill skill;

    public Assessment(Skill skill) {
        this.skill = skill;
    }

    public Result start() {
        // Simulate assessment logic
        return new Result("Passed with 85%");
    }
}
