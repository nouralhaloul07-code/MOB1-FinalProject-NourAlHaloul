package com.example.contacts;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.contacts.databinding.ActivityMainBinding;
import com.google.android.material.snackbar.Snackbar;

import java.util.List;

public class MainActivity extends AppCompatActivity {
    public static ActivityMainBinding mainBinding;
    private ContactViewModel mContactViewModel;
    private SharedPreferences preferences;
    private SharedPreferences.Editor editor;
    private final String LAYOUT_KEY = "layout";
    private final String packageName = "com.example.contacts";
    boolean isGridLayout = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        mainBinding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(mainBinding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(mainBinding.main, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        preferences = getSharedPreferences(packageName, MODE_PRIVATE);
        editor = preferences.edit();
        isGridLayout = preferences.getBoolean(LAYOUT_KEY, false);
        setLayoutManager();

        ContactListAdapter adapter = new ContactListAdapter(this, contact -> {
            Intent intent = new Intent(MainActivity.this, DetailsActivity.class);
            intent.putExtra(DetailsActivity.EXTRA_ID, contact.getId());
            intent.putExtra(DetailsActivity.EXTRA_NAME, contact.getName());
            intent.putExtra(DetailsActivity.EXTRA_PHONE, contact.getPhone());
            intent.putExtra(DetailsActivity.EXTRA_EMAIL, contact.getEmail());
            intent.putExtra(DetailsActivity.EXTRA_NOTES, contact.getNotes());
            startActivity(intent);
        });
        mainBinding.recyclerView.setAdapter(adapter);

        mContactViewModel = new ViewModelProvider(this).get(ContactViewModel.class);
        mContactViewModel.getAllContacts().observe(this, new Observer<List<Contact>>() {
            @Override
            public void onChanged(List<Contact> contacts) {
                adapter.setContacts(contacts);
            }
        });

        mainBinding.buttonToggleLayout.setOnClickListener(v -> {
            isGridLayout = !isGridLayout;
            setLayoutManager();
            editor.putBoolean(LAYOUT_KEY, isGridLayout);
            editor.apply();
        });

        mainBinding.addButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, DetailsActivity.class);
            startActivity(intent);
        });

        mainBinding.editTextSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                mContactViewModel.searchContacts(s.toString()).observe(MainActivity.this,
                        contacts -> adapter.setContacts(contacts));
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        ItemTouchHelper helper = new ItemTouchHelper(
                new ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT | ItemTouchHelper.RIGHT) {
                    @Override
                    public boolean onMove(@NonNull RecyclerView recyclerView,
                                          @NonNull RecyclerView.ViewHolder viewHolder,
                                          @NonNull RecyclerView.ViewHolder target) {
                        return false;
                    }

                    @Override
                    public void onSwiped(@NonNull RecyclerView.ViewHolder viewHolder, int direction) {
                        int position = viewHolder.getAdapterPosition();
                        Contact myContact = adapter.getContactAtPosition(position);
                        mContactViewModel.deleteContact(myContact);
                        Snackbar.make(mainBinding.recyclerView,
                                        getString(R.string.delete_contact_preamble) + " " + myContact.getName(),
                                        Snackbar.LENGTH_LONG)
                                .setAction(R.string.undo, v -> mContactViewModel.insert(myContact))
                                .show();
                    }
                });
        helper.attachToRecyclerView(mainBinding.recyclerView);
    }

    public void setLayoutManager() {
        if (isGridLayout) {
            mainBinding.recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
            mainBinding.buttonToggleLayout.setText(R.string.linear_layout);
        } else {
            mainBinding.recyclerView.setLayoutManager(new LinearLayoutManager(this));
            mainBinding.buttonToggleLayout.setText(R.string.grid_layout);
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        editor.putBoolean(LAYOUT_KEY, isGridLayout);
        editor.apply();
    }
}
