package com.vineetganti.chatapp.viewmodel;

import android.app.Application;
import android.content.Context;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;

import com.vineetganti.chatapp.Repository.Repository;
import com.vineetganti.chatapp.model.ChatGroup;
import com.vineetganti.chatapp.model.ChatMessage;

import java.util.List;

/*
The ViewModel is a crucial component responsible for managing the presentation logic and UI related data.
It acts as a bridge between the view, typically an activity or fragment, and the model which represents
that data and business logic of the application.

Android ViewModel is designed to be aware of Android lifecycle, which means it can survive configuration
changes if, for example, screen rotations and be automatically cleaned up when the associated UI component
example, the activity is destroyed.

This ensures that data is retained and reconnected to the UI as needed */
public class MyViewModel extends AndroidViewModel {

    Repository repository;

    public MyViewModel(@NonNull Application application) {
        super(application);
        this.repository = new Repository();
    }

    // Auth
    public void signUpAnonymousUser() {
        Context c = this.getApplication(); // Get the application context
        repository.firebaseAnonymousAuth(c); // Call the firebaseAnonymousAuth method from the repository and pass the context
    }

    public String getCurrentUserId() {
        return repository.getCurrentUserId(); // Call the getCurrentUserId method from the repository
    }

    // SignOut
    public void signOUT() {
        repository.signOUT(); // Call the signOUT method from the repository
    }

    // Getting Chat groups
    public MutableLiveData<List<ChatGroup>> getGroupList() {
        return repository.getChatGroupMutableLiveData(); // Call the getChatGroupMutableLiveData method from the repository
    }
    // In order to listen to all the changes in the mutable live data, we need to use observers back in GroupsActivity.java

    public void createNewChatGroup(String groupName) {
        repository.createNewChatGroup(groupName);
        // Call the createNewChatGroup method from the repository and pass the group name as a parameter
        // to create a new chat group in Firebase Realtime Database with the specified name and key value.
    }

    // Messages
    public MutableLiveData<List<ChatMessage>> getMessagesLiveData(String groupName) {
        return repository.getMessagesLiveData(groupName);
        // Call the getMessagesLiveData method from the repository and pass the group name as a parameter
    }
    public void sendMessage(String messageText, String chatGroup){
        repository.sendMessage(messageText, chatGroup);
        // Call the sendMessage method from the repository and pass the message text and group name as parameters
    }
}
