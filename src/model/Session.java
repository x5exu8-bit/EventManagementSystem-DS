package model;

import datastructure.CustomSinglyLinkedList;

public class Session {

    private int sessionId;
    private String title;
    private String startTime;
    private String endTime;

    private CustomSinglyLinkedList<Speaker> speakers;

    public Session() {
        this.speakers = new CustomSinglyLinkedList<>();
    }

    public Session(int sessionId, String title, String startTime, String endTime) {
        this.sessionId = sessionId;
        this.title = title;
        this.startTime = startTime;
        this.endTime = endTime;
        this.speakers = new CustomSinglyLinkedList<>();
    }

    public void addSpeaker(Speaker speaker) {
        if (speaker != null) {
            speakers.add(speaker);
        }
    }

    public Speaker getFirstSpeaker() {
        return speakers.isEmpty() ? null : speakers.getHead().data;
    }

    public void setPrimarySpeaker(Speaker speaker) {
        speakers.clear();
        if (speaker != null) {
            speakers.add(speaker);
        }
    }

    public CustomSinglyLinkedList<Speaker> getSpeakers() {
        return speakers;
    }

    public int getSessionId() {
        return sessionId;
    }

    public void setSessionId(int sessionId) {
        this.sessionId = sessionId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public void displaySessionDetails() {
        System.out.println("Session: " + title + " (" + startTime + " - " + endTime + ")");
        System.out.println("Participating Speakers:");
        if (speakers.isEmpty()) {
            System.out.println("- No speakers registered currently.");
        } else {
            CustomSinglyLinkedList.Node<Speaker> current = speakers.getHead();
            while (current != null) {
                Speaker s = current.data;
                System.out.println(" - Dr. " + s.getFullName() + " (" + s.getSpecialization() + ")");
                current = current.next;
            }
        }
    }
}