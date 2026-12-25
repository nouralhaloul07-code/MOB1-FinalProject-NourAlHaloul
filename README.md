# ContactsApp

Final Project - Mobile App Development 1 (Al-Aqsa University)
Student: Noor Mousa Eid Al-Haloul

A contacts app (Java, Empty Views Activity, ViewBinding) that displays contacts in a RecyclerView and stores them locally with Room Database.

## Features
- RecyclerView with CardView items showing avatar, name, phone, and email
- Linear/Grid layout toggle saved in SharedPreferences
- Search contacts by name or phone
- Details Activity opened by tapping a contact (Explicit Intent with contact ID and data)
- Call and Email buttons using Implicit Intents (ACTION_DIAL / ACTION_SENDTO)
- Add, edit, and delete contacts, persisted in Room; swipe to delete with Undo
- Modern architecture: Room Entity/DAO/Database, Repository, ViewModel, and LiveData observed by the UI
- Toast messages and a custom circular avatar UI element

## Setup / Build
Open the project in Android Studio, let Gradle sync, then run on an emulator or a real device. To build the APK: Build > Build App Bundle(s) / APK(s) > Build APK(s).

## APK
The APK is attached in the GitHub Release of this repository (add the release link here).

## Demo Video
Add the 8-10 minute demo video link here (Google Drive or YouTube Unlisted).
