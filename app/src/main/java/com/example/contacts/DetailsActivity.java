package com.example.contacts;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

import com.example.contacts.databinding.ActivityDetailsBinding;

public class DetailsActivity extends AppCompatActivity {
    public static final String EXTRA_ID = "com.example.contacts.ID";
    public static final String EXTRA_NAME = "com.example.contacts.NAME";
    public static final String EXTRA_PHONE = "com.example.contacts.PHONE";
    public static final String EXTRA_EMAIL = "com.example.contacts.EMAIL";
    public static final String EXTRA_NOTES = "com.example.contacts.NOTES";

    public static ActivityDetailsBinding detailsBinding;
    private ContactViewModel mContactViewModel;
    int contactId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        detailsBinding = ActivityDetailsBinding.inflate(getLayoutInflater());
        setContentView(detailsBinding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(detailsBinding.main, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        mContactViewModel = new ViewModelProvider(this).get(ContactViewModel.class);

        Intent intent = getIntent();
        if (intent.hasExtra(EXTRA_ID)) {
            contactId = intent.getIntExtra(EXTRA_ID, -1);
            detailsBinding.textTitle.setText(R.string.contact_details);
            detailsBinding.editTextName.setText(intent.getStringExtra(EXTRA_NAME));
            detailsBinding.editTextPhone.setText(intent.getStringExtra(EXTRA_PHONE));
            detailsBinding.editTextEmail.setText(intent.getStringExtra(EXTRA_EMAIL));
            detailsBinding.editTextNotes.setText(intent.getStringExtra(EXTRA_NOTES));
            String name = intent.getStringExtra(EXTRA_NAME);
            if (name != null && !name.isEmpty()) {
                detailsBinding.textAvatar.setText(name.substring(0, 1).toUpperCase());
            }
        } else {
            detailsBinding.textTitle.setText(R.string.add_contact);
            detailsBinding.buttonDelete.setVisibility(View.GONE);
            detailsBinding.buttonCall.setVisibility(View.GONE);
            detailsBinding.buttonEmail.setVisibility(View.GONE);
        }

        detailsBinding.buttonSave.setOnClickListener(v -> saveContact());

        detailsBinding.buttonDelete.setOnClickListener(v -> {
            Contact contact = getContactFromInput();
            if (contact != null) {
                mContactViewModel.deleteContact(contact);
                Toast.makeText(this, R.string.contact_deleted, Toast.LENGTH_LONG).show();
                finish();
            }
        });

        detailsBinding.buttonCall.setOnClickListener(v -> {
            String phone = detailsBinding.editTextPhone.getText().toString().trim();
            Intent callIntent = new Intent(Intent.ACTION_DIAL);
            callIntent.setData(Uri.parse("tel:" + phone));
            startActivity(callIntent);
        });

        detailsBinding.buttonEmail.setOnClickListener(v -> {
            String email = detailsBinding.editTextEmail.getText().toString().trim();
            Intent emailIntent = new Intent(Intent.ACTION_SENDTO);
            emailIntent.setData(Uri.parse("mailto:" + email));
            startActivity(emailIntent);
        });
    }

    public Contact getContactFromInput() {
        String name = detailsBinding.editTextName.getText().toString().trim();
        String phone = detailsBinding.editTextPhone.getText().toString().trim();
        String email = detailsBinding.editTextEmail.getText().toString().trim();
        String notes = detailsBinding.editTextNotes.getText().toString().trim();
        if (name.isEmpty() || phone.isEmpty()) {
            Toast.makeText(this, R.string.empty_not_saved, Toast.LENGTH_LONG).show();
            return null;
        }
        Contact contact = new Contact(name, phone, email, notes);
        if (contactId != -1) {
            contact.setId(contactId);
        }
        return contact;
    }

    public void saveContact() {
        Contact contact = getContactFromInput();
        if (contact == null) {
            return;
        }
        if (contactId == -1) {
            mContactViewModel.insert(contact);
            Toast.makeText(this, R.string.contact_added, Toast.LENGTH_LONG).show();
        } else {
            mContactViewModel.update(contact);
            Toast.makeText(this, R.string.contact_updated, Toast.LENGTH_LONG).show();
        }
        finish();
    }
}
