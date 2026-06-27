package com.vineetganti.chatapp.model;

public class ChatGroup {

    String groupName; // This is the name of the group

    public ChatGroup(String groupName) {
        this.groupName = groupName;
    }

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }
}
