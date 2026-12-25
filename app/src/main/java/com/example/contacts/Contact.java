package com.example.contacts;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "contact_table")
public class Contact {
    @PrimaryKey(autoGenerate = true)
    private int id;

    @NonNull
    @ColumnInfo(name = "name")
    private String mName;

    @NonNull
    @ColumnInfo(name = "phone")
    private String mPhone;

    @ColumnInfo(name = "email")
    private String mEmail;

    @ColumnInfo(name = "notes")
    private String mNotes;

    public Contact(@NonNull String name, @NonNull String phone, String email, String notes) {
        this.mName = name;
        this.mPhone = phone;
        this.mEmail = email;
        this.mNotes = notes;
    }

    @Ignore
    public Contact(int id, @NonNull String name, @NonNull String phone, String email, String notes) {
        this.id = id;
        this.mName = name;
        this.mPhone = phone;
        this.mEmail = email;
        this.mNotes = notes;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @NonNull
    public String getName() {
        return mName;
    }

    public void setName(@NonNull String name) {
        this.mName = name;
    }

    @NonNull
    public String getPhone() {
        return mPhone;
    }

    public void setPhone(@NonNull String phone) {
        this.mPhone = phone;
    }

    public String getEmail() {
        return mEmail;
    }

    public void setEmail(String email) {
        this.mEmail = email;
    }

    public String getNotes() {
        return mNotes;
    }

    public void setNotes(String notes) {
        this.mNotes = notes;
    }
}
