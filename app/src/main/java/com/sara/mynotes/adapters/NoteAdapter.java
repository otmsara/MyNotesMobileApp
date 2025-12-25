package com.sara.mynotes.adapters;

import android.content.Context;
import android.view.*;
import android.widget.*;
import com.sara.mynotes.R;
import com.sara.mynotes.models.Note;
import java.util.List;

public class NoteAdapter extends BaseAdapter {

    private Context context;
    private List<Note> notes;

    public NoteAdapter(Context context, List<Note> notes) {
        this.context = context;
        this.notes = notes;
    }

    @Override
    public int getCount() { return notes.size(); }

    @Override
    public Object getItem(int position) { return notes.get(position); }

    @Override
    public long getItemId(int position) { return position; }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.item_note, parent, false);
        }

        TextView nom = convertView.findViewById(R.id.txtNom);
        TextView date = convertView.findViewById(R.id.txtDate);

        Note note = notes.get(position);
        nom.setText(note.getNom());
        date.setText(note.getDate());

        // Couleur selon priorité
        LinearLayout container = convertView.findViewById(R.id.noteContainer);

        switch (note.getPriorite()) {
            case "Haute":
                container.setBackgroundColor(
                        context.getResources().getColor(R.color.priority_high));
                break;
            case "Moyenne":
                container.setBackgroundColor(
                        context.getResources().getColor(R.color.priority_medium));
                break;
            default:
                container.setBackgroundColor(
                        context.getResources().getColor(R.color.priority_low));
        }


        return convertView;
    }
}
