package br.com.fiap.brheroes.model;

public class Hero {

    private Long id;
    private String name;
    private String superPower;
    private int level;
    private Boolean isAlive;

    public Hero() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSuperPower() { return superPower; }
    public void setSuperPower(String superPower) { this.superPower = superPower; }

    public int getLevel() { return level; }
    public void setLevel(int level) { this.level = level; }

    public Boolean getIsAlive() { return isAlive; }
    public void setIsAlive(Boolean isAlive) { this.isAlive = isAlive; }
}
