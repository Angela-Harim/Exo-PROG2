package entity;

import java.util.Set;

public class Promotion {
    private Set<String> groupes;

    public Promotion(Set<String> groupes) {
        this.groupes = groupes;
    }

    public Set<String> getGroupes() {
        return groupes;
    }
}
