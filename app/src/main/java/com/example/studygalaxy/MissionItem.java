package com.example.studygalaxy;

public class MissionItem {
    private final String title;   // primary text
    private final String detail;  // secondary text
    private final String tag;     // chip on the right (credit hours / priority / NEW)

    public MissionItem(String title, String detail, String tag) {
        this.title = title;
        this.detail = detail;
        this.tag = tag;
    }

    public String getTitle()  { return title; }
    public String getDetail() { return detail; }
    public String getTag()    { return tag; }
}
