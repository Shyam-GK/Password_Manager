package com.passwordmanager;

public class NoteItem extends VaultItem {
    private String noteText;

    public NoteItem() { super(0, "", false, "", "note"); }

    public NoteItem(int userId, String name, String noteText, boolean favorite, String notes) {
        super(userId, name, favorite, notes, "note");
        this.noteText = encrypt(noteText);
    }

    public String getNoteText() { return decrypt(noteText); }
    public void setNoteText(String noteText) { this.noteText = encrypt(noteText); }
}