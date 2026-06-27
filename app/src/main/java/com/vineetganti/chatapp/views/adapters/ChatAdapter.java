package com.vineetganti.chatapp.views.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;

import com.vineetganti.chatapp.BR;
import com.vineetganti.chatapp.R;
import com.vineetganti.chatapp.databinding.RowChatBinding;
import com.vineetganti.chatapp.model.ChatMessage;

import java.util.List;

public class ChatAdapter extends RecyclerView.Adapter<ChatAdapter.MyViewHolder> {


    private List<ChatMessage> chatMessageList; // List of ChatMessage objects to be displayed in the RecyclerView
    private Context context; // Context of the activity or fragment that the adapter is being used in

    public ChatAdapter(List<ChatMessage> chatMessageList, Context context) {
        this.chatMessageList = chatMessageList;
        // Initialize the chatMessageList with the provided list of ChatMessage objects and context with the provided context object
        this.context = context;
        // Set the context with the provided context object to be used in the adapter later
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.row_chat,parent,false);
        // Inflate the row_chat layout and create a view object from it using the LayoutInflater class
        // and the context object of the adapter and the parent view group object and set the layout to be
        // inflated to false to avoid attaching to the root view group object

        RowChatBinding binding = DataBindingUtil.bind(view);
        // Bind the view object to the RowChatBinding class using the DataBindingUtil class and return the binding object
        // to the onCreateViewHolder method to be used later in the onBindViewHolder method to set the data to the views in the layout
        return new MyViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) { // Set the data to the views in the layout using the binding object and the chatMessageList object
        holder.getBinding().setVariable(BR.chatMessage, chatMessageList.get(position));
        // Set the data to the views in the layout using the binding object and the chatMessageList object using the setVariable method
        holder.getBinding().executePendingBindings();
        // Execute any pending data binding updates to the views in the layout and update the views with the new data
    }

    @Override
    public int getItemCount() {
        return chatMessageList.size();
    }


    public class MyViewHolder extends RecyclerView.ViewHolder{
        private RowChatBinding binding;

        public MyViewHolder( RowChatBinding binding) {
            super(binding.getRoot());
            setBinding(binding);
        }


        public RowChatBinding getBinding() {
            return binding;
        }

        public void setBinding(RowChatBinding binding) {
            this.binding = binding;
        }
    }
}
