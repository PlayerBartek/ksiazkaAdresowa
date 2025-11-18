package com.example.ksiazkaadresowa;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ContactAdapter extends RecyclerView.Adapter<ContactAdapter.ContactViewHolder> {

    private List<Contact> contactList;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(long id);
    }

    public ContactAdapter(List<Contact> contactList, OnItemClickListener listener) {
        this.contactList = contactList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ContactViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.list_item_contact, parent, false);
        return new ContactViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ContactViewHolder holder, int position) {
        Contact contact = contactList.get(position);
        holder.contactId.setText("ID: " + contact.getId());
        holder.contactName.setText("Imię: " + contact.getName());
        holder.contactPhone.setText("Telefon: " + contact.getPhone());

        // Klikalny wiersz
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(contact.getId());
            }
        });
    }

    @Override
    public int getItemCount() {
        return contactList.size();
    }

    public static class ContactViewHolder extends RecyclerView.ViewHolder {
        TextView contactId, contactName, contactPhone;

        public ContactViewHolder(@NonNull View itemView) {
            super(itemView);
            contactId = itemView.findViewById(R.id.contactId);
            contactName = itemView.findViewById(R.id.contactName);
            contactPhone = itemView.findViewById(R.id.contactPhone);
        }
    }
}
