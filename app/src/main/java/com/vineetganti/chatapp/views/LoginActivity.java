package com.vineetganti.chatapp.views;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.ViewModelProvider;

import com.vineetganti.chatapp.R;
import com.vineetganti.chatapp.databinding.ActivityLoginBinding;
import com.vineetganti.chatapp.viewmodel.MyViewModel;

public class LoginActivity extends AppCompatActivity {

    MyViewModel viewModel;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);


        viewModel = new ViewModelProvider(this).get(MyViewModel.class);
        /* This part creates a view model provider instance that this parameter is typically an Android component,
        like an activity or fragment, and in this case the login activity that the view model is associated with.
        The view model provider is responsible for creating and managing view model instances.
        Get method.
        This part retrieves the an instance of the view model class you specify in this case my view model.
        The view model provider will create a new instance of my view model if one it doesn't exist for the
        associated component, or it will return the existing instance if it already exists.
        This helps ensure that you have a single view model instance associated with a specific component.
         */

        ActivityLoginBinding activityLoginBinding = DataBindingUtil.setContentView(this, R.layout.activity_login);
        activityLoginBinding.setVModel(viewModel); // Passing this variable view model to the variable in the data in the layout
    }
}