package com.vineetganti.chatapp.Repository;

import android.content.Context;
import android.content.Intent;

import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.vineetganti.chatapp.model.ChatGroup;
import com.vineetganti.chatapp.model.ChatMessage;
import com.vineetganti.chatapp.views.GroupsActivity;

import java.util.ArrayList;
import java.util.List;

public class Repository {
    // Acts as a bridge between the ViewModel and the data source

    MutableLiveData<List<ChatGroup>> chatGroupMutableLiveData;
    // Hold and observe data changes in the UI. Allow us to get chat groups from Firebase Realtime Database

    FirebaseDatabase database;
    // Firebase Realtime Database instance

    DatabaseReference reference;
    // Database reference to access the Firebase Realtime Database

    DatabaseReference groupReference;

    MutableLiveData<List<ChatMessage>> messagesLiveData;


    public Repository() {
        this.chatGroupMutableLiveData = new MutableLiveData<>();
        database = FirebaseDatabase.getInstance();
        reference = database.getReference();

        messagesLiveData = new MutableLiveData<>();
    }

    public void firebaseAnonymousAuth(Context context){
        // Initialize Firebase Auth for anonymous users
        // After calling sign in anonymously method, you can handle the result in a callback or using asynchronous
        // methods to check if the sign in was successful and if needed, link the anonymous account to a permanent
        // account or perform other actions.
        // We'll start with add Oncomplete.
        // Listener pass and you Oncomplete listener in order to override the Oncomplete method.
        // So this method will be called when the authentication is successful.
        FirebaseAuth.getInstance().signInAnonymously()
                .addOnCompleteListener(new OnCompleteListener<AuthResult>(){
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        if (task.isSuccessful()) {
                            // Authentication is successful
                            Intent i = new Intent(context, GroupsActivity.class); // Create an intent to start the GroupsActivity and add context object as a parameter
                            i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK); // Indicates that the intent should be started as a new task rather than same task
                            /* Should use it when calling intents and when moving from one activity to another outside the activity.
                            So this repository is outside the main activity. We're not moving from this main activity to the groups activity.
                            but moving from the main activity to the groups activity in the Repository.java file. So we need to use this line of code,
                            and we use the context object to start the activity and launches
                            the new activity and a new task */
                            context.startActivity(i); // Start the activity
                        }
                    }
                });

    }

    // Getting Current User ID
    public String getCurrentUserId(){
        return FirebaseAuth.getInstance().getUid();
        /* .getInstance() - This part initializes the Firebase authentication system and returns an instance of Firebase auth class,
        which is the entry point for all Firebase authentication operations in the Android app.
        .getUid() - This part retrieves the current user's unique identifier assigned by Firebase authentication
        for each user when they sign up or authenticate in the app.. */
    }

    // SignOut Functionality
    public void signOUT(){
        FirebaseAuth.getInstance().signOut();
        // Sign out method is called when the Firebase authentication instance logs out the currently authenticated
        // user and terminating their session.
    }
    // We can move all these codes to a new class called Firebase Manager in order to make the repository more clean.

    // Getting chat groups available from firebase realtime DB


    public MutableLiveData<List<ChatGroup>> getChatGroupMutableLiveData() {
        // Fetch all the data from Firebase into RecyclerView that displays all the groups available for chatting
        List<ChatGroup> groupsList = new ArrayList<>();
        reference.addValueEventListener(new ValueEventListener() {
            /* Fetch the data from Firebase and add them to the mutable live data and this groups list
            A value event listener is used to listen for changes in data at a specific database reference in Firebase.
            This is the reference to a specific location in the Firebase Realtime database
            We'll attach a value event listener to this reference to listen for changes in the data located at that path and add value. */

            /* addValueEventListener - This is a method provided by Firebase Realtime Database that allows you to attach a listener to a database reference
            Will be triggered when the data at the reference changes. */

            /* Inside the curly braces, you should override two methods the Onchange on data change and on canceled
            methods inside anonymous class to define the behavior when data changes, or when an error occurs during
            the retrieval of data from Firebase real time database in on data change method, you can access and
            process the data received from the specified database reference and the on canceled method. */

                                            // This is mandatory to prevent any duplication of received data from Firebase.

                                            @Override
                                            public void onDataChange(@NonNull DataSnapshot snapshot) {
                                                groupsList.clear();
                                                for (DataSnapshot dataSnapshot : snapshot.getChildren()) { // returns an iterable of all the immediate children of the current snapshot
                                                    ChatGroup group = new ChatGroup(dataSnapshot.getKey());
                                                    // When called on the data snapshot object, it returns the key associated with the data at the location in the database
                                                    groupsList.add(group);
                                                }
                                                chatGroupMutableLiveData.postValue(groupsList); // add this group list to the mutable live data.
                                            }

                                            // Access and process the data received from the specified database reference

                                            @Override
                                            public void onCancelled(@NonNull DatabaseError error) {

                                            }
                                        });
        return chatGroupMutableLiveData;
            // Handle any errors that might occur during the data retrieval group list
        }

        public void createNewChatGroup(String groupName) {
            reference.child(groupName).setValue(groupName);
            // Create a new chat group in Firebase Realtime Database with the specified name and key value.
        }

        public MutableLiveData<List<ChatMessage>> getMessagesLiveData(String groupName) {
            groupReference = database.getReference().child(groupName); // Create a reference to the group in the database
            List<ChatMessage> messages = new ArrayList<>(); // Create a list to store the messages and add them to the mutable live data and return it to the view model
            groupReference.addValueEventListener(new ValueEventListener() {
                // Attach a value event listener to the group reference to listen for changes in the data located at that path and add value to the list of messages
                @Override
                public void onDataChange(@NonNull DataSnapshot snapshot) {
                    // Handle the data change event when the data at the group reference changes
                    messages.clear();
                    for (DataSnapshot dataSnapshot : snapshot.getChildren()) { // Iterate through the children of the snapshot and add them to the messages list
                        ChatMessage message = dataSnapshot.getValue(ChatMessage.class); // Get the value of the data snapshot and convert it to a ChatMessage object
                        messages.add(message); // Add the ChatMessage object to the messages list
                    }
                    messagesLiveData.postValue(messages); // Post the updated messages list to the messages live data
                }

                @Override
                public void onCancelled(@NonNull DatabaseError error) {
                    // Handle possible errors
                }
            });
            return messagesLiveData;
        }
        public void sendMessage(String messageText, String chatGroup){

        DatabaseReference ref = database
                .getReference(chatGroup); // Create a reference to the group in the database and add the message to it using the push method


        if (FirebaseAuth.getInstance().getCurrentUser() != null && !messageText.trim().isEmpty()){
            ChatMessage msg = new ChatMessage(
                    FirebaseAuth.getInstance().getCurrentUser().getUid(),
                    messageText,
                    System.currentTimeMillis()
            );
            // Create a new ChatMessage object with the sender's ID, text, and timestamp and add it to the database
            // using the push method of the reference object and get a random key for the message using the push method of the reference object

            String randomKey = ref.push().getKey(); // Get a random key for the message using the push method of the reference object

            if (randomKey != null) {
                ref.child(randomKey).setValue(msg); // Add the message to the database using the random key as the child node
            }

        }
    }
}
