package org.example.model;

import jakarta.persistence.*;
import org.hibernate.envers.Audited;

@Entity
@Audited
public class SpaceMarine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String chapter;
    private String rank;

    public SpaceMarine() {}
    
    public SpaceMarine(String name, String chapter, String rank) {
        this.name = name;
        this.chapter = chapter;
        this.rank = rank;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getChapter() { return chapter; }
    public void setChapter(String chapter) { this.chapter = chapter; }

    public String getRank() { return rank; }
    public void setRank(String rank) { this.rank = rank; }
}
