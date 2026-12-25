package com.example.contacts;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.contacts.databinding.ContactItemBinding;

import java.util.List;

public class ContactListAdapter extends RecyclerView.Adapter<ContactListAdapter.ContactViewHolder> {
    public interface OnContactClickListener {
        void onContactClick(Contact contact);
    }

    private final LayoutInflater mInflater;
    private final OnContactClickListener listener;
    private List<Contact> mContacts;

    ContactListAdapter(Context context, OnContactClickListener listener) {
        mInflater = LayoutInflater.from(context);
        this.listener = listener;
    }

    @NonNull
    @Override
    public ContactViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ContactItemBinding itemBinding = ContactItemBinding.inflate(mInflater, parent, false);
        return new ContactViewHolder(itemBinding);
    }

    @Override
    public void onBindViewHolder(@NonNull ContactViewHolder holder, int position) {
        if (mContacts != null) {
            Contact current = mContacts.get(position);
            holder.itemBinding.textAvatar.setText(current.getName().substring(0, 1).toUpperCase());
            holder.itemBinding.textName.setText(current.getName());
            holder.itemBinding.textPhone.setText(current.getPhone());
            holder.itemBinding.textEmail.setText(current.getEmail());
            holder.itemBinding.getRoot().setOnClickListener(v -> listener.onContactClick(current));
        } else {
            holder.itemBinding.textName.setText("No Contact");
        }
    }

    void setContacts(List<Contact> contacts) {
        mContacts = contacts;
        notifyDataSetChanged();
    }

    Contact getContactAtPosition(int position) {
        return mContacts.get(position);
    }

    @Override
    public int getItemCount() {
        if (mContacts != null)
            return mContacts.size();
        else return 0;
    }

    public static class ContactViewHolder extends RecyclerView.ViewHolder {
        private final ContactItemBinding itemBinding;

        public ContactViewHolder(ContactItemBinding itemBinding) {
            super(itemBinding.getRoot());
            this.itemBinding = itemBinding;
        }
    }
}
