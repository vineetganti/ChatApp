package com.vineetganti.chatapp.model;

import com.google.firebase.auth.FirebaseAuth;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

public class ChatMessage {
    String senderId; // ID of the sender of the message
    String text; // Text content of the message
    long time; // Timestamp for the message
    boolean isMine; // Flag to indicate if the message is sent by the current user

    public ChatMessage(String senderId, String text, long time) {
        this.senderId = senderId;
        this.text = text;
        this.time = time;
    }

    public ChatMessage() {
    }

    public String getSenderId() {
        return senderId;
    }

    public void setSenderId(String senderId) {
        this.senderId = senderId;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public boolean isMine() {
        String currentUid = FirebaseAuth.getInstance().getUid();
        if (senderId != null && currentUid != null && senderId.equals(currentUid)) {
            isMine = true;
        } else {
            isMine = false;
        }
        return isMine;
    }

    public void setMine(boolean mine) {
        isMine = mine;
    }

    public long getTime() {
        return time;
    }

    public void setTime(long time) {
        this.time = time;
    }

    public String convertTime(){
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm"); // Create a SimpleDateFormat object to format the timestamp into a string representation
        Date date = new Date(getTime()); // Create a Date object from the timestamp
        sdf.setTimeZone(TimeZone.getDefault());
        return sdf.format(date); // Format the Date object into a string using the SimpleDateFormat object and return the formatted string
    }
}
