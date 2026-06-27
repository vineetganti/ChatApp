package com.vineetganti.chatapp.views;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.vineetganti.chatapp.R;
import com.vineetganti.chatapp.databinding.ActivityGroupsBinding;
import com.vineetganti.chatapp.databinding.DialogLayoutBinding;
import com.vineetganti.chatapp.model.ChatGroup;
import com.vineetganti.chatapp.viewmodel.MyViewModel;
import com.vineetganti.chatapp.views.adapters.GroupAdapter;

import java.util.ArrayList;
import java.util.List;

public class GroupsActivity extends AppCompatActivity {
    private ArrayList<ChatGroup> chatGroupArrayList;

    private RecyclerView recyclerView;
    private GroupAdapter groupAdapter;
    private ActivityGroupsBinding binding;
    private MyViewModel myViewModel;
    private Dialog chatGroupDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = DataBindingUtil.setContentView(this, R.layout.activity_groups);
        // Set the content view using DataBindingUtil to bind the layout to the activity and set the binding variable to the activity groups binding

        myViewModel = new ViewModelProvider(this).get(MyViewModel.class);
        // Define the ViewModel instance using ViewModelProvider and MyViewModel class as the parameter

        recyclerView = binding.recyclerView;
        // Initialize the RecyclerView instance using the binding variable
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        // Set the layout manager for the RecyclerView to a LinearLayoutManager with the context of the activity as the parameter

        binding.fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showDialog();
            }
        });

        myViewModel.getGroupList().observe(this, new Observer<List<ChatGroup>>() {
            @Override
            public void onChanged(List<ChatGroup> chatGroups) {
                chatGroupArrayList = new ArrayList<>(); // Create a new array list of chat groups and add the received chat groups
                chatGroupArrayList.addAll(chatGroups); // Add all the chat groups to the array list of chat groups and update the adapter

                groupAdapter = new GroupAdapter(chatGroupArrayList); // Create a new instance of the group adapter and update the adapter

                recyclerView.setAdapter(groupAdapter); // Set the adapter for the recycler view with the new adapter instance
                groupAdapter.notifyDataSetChanged(); // Notify the adapter that the data has changed and update the view

                // Setup and observer to listen for changes in a "Live Data" object

            }
        });
    }
    public void showDialog() {
        chatGroupDialog = new Dialog(this);
        chatGroupDialog.requestWindowFeature(Window.FEATURE_NO_TITLE);

        DialogLayoutBinding dialogBinding = DataBindingUtil.inflate(
                LayoutInflater.from(this),
                R.layout.dialog_layout,
                null,
                false
        );

        chatGroupDialog.setContentView(dialogBinding.getRoot());
        chatGroupDialog.show();

        dialogBinding.submitBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String groupName = dialogBinding.chatGroupEdt.getText().toString();
                if (!groupName.trim().isEmpty()) {
                    Toast.makeText(GroupsActivity.this,
                            "Your Chat Group: " + groupName, Toast.LENGTH_SHORT).show();
                    myViewModel.createNewChatGroup(groupName);
                    chatGroupDialog.dismiss();
                } else {
                    Toast.makeText(GroupsActivity.this, "Please enter a group name", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}


