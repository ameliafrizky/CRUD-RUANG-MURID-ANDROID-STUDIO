package com.example.pastibisa;

public class Forum {
    private int id;
    private String content;

    public Forum(int id, String content){
        this.id = id;
        this.content = content;
    }

    public int getId(){ return id; }
    public String getContent(){ return content; }
    public void setContent(String content){ this.content = content; }
}
