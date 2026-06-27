package com.vineetganti.chatapp.views.adapters;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;

import com.vineetganti.chatapp.R;
import com.vineetganti.chatapp.databinding.ItemCardBinding;
import com.vineetganti.chatapp.model.ChatGroup;
import com.vineetganti.chatapp.views.ChatActivity;

import java.util.ArrayList;

// The adapter class allowing us to display the data in the custom layout.
public class GroupAdapter extends RecyclerView.Adapter<GroupAdapter.GroupViewHolder> {

    private ArrayList<ChatGroup> groupArrayList;

    public GroupAdapter(ArrayList<ChatGroup> groupArrayList) {
        this.groupArrayList = groupArrayList;
    }

    @NonNull
    @Override
    public GroupViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemCardBinding binding = DataBindingUtil // used to inflate a layout resource and create a binding object for that layout
                .inflate(
                        LayoutInflater.from(parent.getContext()), // It obtains a layout inflator from the context of the parent view.
                        R.layout.item_card, // ID of the resource layout you want to inflate or you want to display
                        parent, // parameter specified that the inflated layout will be attached to
                        false); // indicates whether the inflated layout should be attached to the parent view immediately
        return new GroupViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull GroupViewHolder holder, int position) {
        // binds data to an existing ViewHolder
        // Populates the Views in the ViewHolder with Data from the dataset
        ChatGroup currentUser = groupArrayList.get(position);
        holder.itemCardBinding.setChatGroup(currentUser);
    }

    @Override
    public int getItemCount() { // Returns how many items in the recycler view or the list to be displayed

        return groupArrayList.size();
    }

    public class GroupViewHolder extends RecyclerView.ViewHolder {
        // cache references to the individual views within an item layout of a recyclerView list

        private ItemCardBinding itemCardBinding; // Creating an instance from the ItemCardBinding class

        public GroupViewHolder(ItemCardBinding itemCardBinding) {
            super(itemCardBinding.getRoot()); // layout is using data binding
            this.itemCardBinding = itemCardBinding;

            itemCardBinding.getRoot().setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    // Handle item click event
                    int position = getAdapterPosition();

                    ChatGroup clickedChatGroup = groupArrayList.get(position);
                    // Get the clicked chat group from the list of chat groups using the position of the clicked item in the list

                    Intent i = new Intent(view.getContext(), ChatActivity.class); // Create an intent to start the ChatActivity and add context object as a parameter
                    i.putExtra("groupName", clickedChatGroup.getGroupName()); // Add the group name as an extra to the intent using the putExtra method and pass the group name as a parameter
                    view.getContext().startActivity(i); // Start the activity
                }
            });
        }
            }
        }
