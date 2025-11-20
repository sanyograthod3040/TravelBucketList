package com.travel.model;

public class Place {
    private int id;
    private String name;
    private String country;
    private String description;
    private String visited;

    public Place() {}

    public Place(int id, String name, String country, String description, String visited) {
        this.id = id;
        this.name = name;
        this.country = country;
        this.description = description;
        this.visited = visited;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getVisited() { return visited; }
    public void setVisited(String visited) { this.visited = visited; }
}
