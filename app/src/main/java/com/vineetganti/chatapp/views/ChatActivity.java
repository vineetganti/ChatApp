package com.vineetganti.chatapp.views;

import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;

import com.vineetganti.chatapp.R;
import com.vineetganti.chatapp.databinding.ActivityChatBinding;
import com.vineetganti.chatapp.model.ChatMessage;
import com.vineetganti.chatapp.viewmodel.MyViewModel;
import com.vineetganti.chatapp.views.adapters.ChatAdapter;

import java.util.ArrayList;
import java.util.List;

public class ChatActivity extends AppCompatActivity {
    private ActivityChatBinding binding; // DataBinding
    private MyViewModel myViewModel; // ViewModel
    private RecyclerView recyclerView; // RecyclerView
    private ChatAdapter myAdapter; // Adapter

    private List<ChatMessage> messagesList; // List of messages to be displayed in the RecyclerView

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = DataBindingUtil.setContentView(this, R.layout.activity_chat); // DataBinding

        myViewModel = new ViewModelProvider(this).get(MyViewModel.class); // ViewModel

        // RecyclerView with DataBinding
        recyclerView = binding.recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        // Set the layout manager for the RecyclerView to a LinearLayoutManager with the context of the activity as the parameter
        recyclerView.setHasFixedSize(true);
        // Set the hasFixedSize property of the RecyclerView to true to improve performance

        // Getting the Group Name from the Clicked Item in the GroupsActivity
        String groupName = getIntent().getStringExtra("groupName");

        myViewModel.getMessagesLiveData(groupName).observe(this, new Observer<List<ChatMessage>>() {
            @Override
            public void onChanged(List<ChatMessage> chatMessages) {
                messagesList = new ArrayList<>();
                messagesList.addAll(chatMessages);

                myAdapter = new ChatAdapter(messagesList,getApplicationContext());
                // Create a new instance of the adapter and update the adapter with the new data and context of the activity as the parameter

                recyclerView.setAdapter(myAdapter);
                // Set the adapter for the recycler view with the new adapter instance
                myAdapter.notifyDataSetChanged();
                // Notify the adapter that the data has changed and update the view

                // Scroll to the latest message added:
                int latestPosition = myAdapter.getItemCount() -1;
                if (latestPosition > 0) {
                    recyclerView.smoothScrollToPosition(latestPosition); // Scroll to the latest message added using the smoothScrollToPosition method of the RecyclerView
                }


            }
        });

        binding.setVModel(myViewModel); // Passing this variable view model to the variable in the data in the layout

        binding.sendBTN.setOnClickListener(new View.OnClickListener() {
            // Set the click listener for the send button in the layout using the setOnClickListener method of the Button class
            @Override
            public void onClick(View view) {

                String msg = binding.edittextChatMessage.getText().toString();
                // Get the text from the edit text and store it in a string variable
                myViewModel.sendMessage(msg, groupName);
                // Call the sendMessage method from the view model and pass the message and group name as parameters

                binding.edittextChatMessage.getText().clear();
            }
        });

    }
}