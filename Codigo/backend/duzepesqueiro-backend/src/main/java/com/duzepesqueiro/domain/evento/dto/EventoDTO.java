// DTO para transporte de dados de itens de estoque
package com.duzepesqueiro.domain.evento.dto;

import com.duzepesqueiro.domain.evento.model.EventoModel;

public class EventoDTO {

    private Long id;
    private String title;
    private String date;
    private String time;
    private String location;
    private String description;
    private String rules;
    private int currentAttendees;
    private int totalCapacity;
    private String image;

    // --- Conversão Entity → DTO ---
    public static EventoDTO fromEntity(EventoModel evento) {
        EventoDTO dto = new EventoDTO();
        dto.setId(evento.getId());
        dto.setTitle(evento.getTitle());
        dto.setDate(evento.getDate());
        dto.setTime(evento.getTime());
        dto.setLocation(evento.getLocation());
        dto.setDescription(evento.getDescription());
        dto.setRules(evento.getRules());
        dto.setCurrentAttendees(evento.getCurrentAttendees());
        dto.setTotalCapacity(evento.getTotalCapacity());
        dto.setImage(evento.getImage());
        return dto;
    }

    // --- Conversão DTO → Entity ---
    public EventoModel toEntity() {
        EventoModel evento = new EventoModel();
        evento.setId(this.id);
        evento.setTitle(this.title);
        evento.setDate(this.date);
        evento.setTime(this.time);
        evento.setLocation(this.location);
        evento.setDescription(this.description);
        evento.setRules(this.rules);
        evento.setCurrentAttendees(this.currentAttendees);
        evento.setTotalCapacity(this.totalCapacity);
        evento.setImage(this.image);
        return evento;
    }

    // --- Getters e Setters completos ---
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }

    public String getDate() {
        return date;
    }
    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }
    public void setTime(String time) {
        this.time = time;
    }

    public String getLocation() {
        return location;
    }
    public void setLocation(String location) {
        this.location = location;
    }

    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }

    public String getRules() {
        return rules;
    }
    public void setRules(String rules) {
        this.rules = rules;
    }

    public int getCurrentAttendees() {
        return currentAttendees;
    }
    public void setCurrentAttendees(int currentAttendees) {
        this.currentAttendees = currentAttendees;
    }

    public int getTotalCapacity() {
        return totalCapacity;
    }
    public void setTotalCapacity(int totalCapacity) {
        this.totalCapacity = totalCapacity;
    }

    public String getImage() {
        return image;
    }
    public void setImage(String image) {
        this.image = image;
    }
}
