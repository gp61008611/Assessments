package org.shvgp;

public class Skill {
    private String name;
    private String proficiencyLevel;

    public Skill(String name, String proficiencyLevel) {
        this.name = name;
        this.proficiencyLevel = proficiencyLevel;
    }

    public String getName() {
        return name;
    }

    public String getProficiencyLevel() {
        return proficiencyLevel;
    }
}
