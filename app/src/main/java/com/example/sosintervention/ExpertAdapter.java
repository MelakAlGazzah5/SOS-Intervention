package com.example.sosintervention;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;

import java.text.DecimalFormat;
import java.util.List;

// classe ExpertAdapter : twarith men ArrayAdapter<Expert>
// role: t7ott les donnees mte3 kol expert fi ligne mte3 el ListView
public class ExpertAdapter extends ArrayAdapter<Expert> {

    // seuil mte3 el tarif lel regle mte3 el affichage (50 DT)
    private static final double SEUIL_TARIF = 50;

    private final LayoutInflater inflater;
    // formater tarif : 45 -> "45", 45.5 -> "45.5"
    private final DecimalFormat formatTarif = new DecimalFormat("0.##");

    // constructeur : na3tiwh context w liste mte3 les experts
    public ExpertAdapter(@NonNull Context context, @NonNull List<Expert> experts) {
        super(context, 0, experts);
        inflater = LayoutInflater.from(context);
    }

    // ViewHolder : n5abiw fih les vues bech ma n3awdouch findViewById kol mara
    static class ViewHolder {
        View layoutItem;
        ImageView imgIcone;
        TextView txtNom;
        TextView txtSpecialite;
        TextView txtTarif;
        View viewPastille;
        int couleurTarifDefaut; // el lon el asli mte3 el tarif
    }

    // getView : tet3ayet lkol ligne bech tsawer el expert
    @NonNull
    @Override
    public View getView(int position, View convertView, @NonNull ViewGroup parent) {
        ViewHolder holder;

        // 5.1 ken ma famech ligne 9dima n3awdou nesta3mlouha, nasn3ou wa7da jdida
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.item_expert, parent, false);
            holder = new ViewHolder();
            holder.layoutItem = convertView.findViewById(R.id.layoutItem);
            holder.imgIcone = convertView.findViewById(R.id.imgIcone);
            holder.txtNom = convertView.findViewById(R.id.txtNom);
            holder.txtSpecialite = convertView.findViewById(R.id.txtSpecialite);
            holder.txtTarif = convertView.findViewById(R.id.txtTarif);
            holder.viewPastille = convertView.findViewById(R.id.viewPastille);
            holder.couleurTarifDefaut = holder.txtTarif.getCurrentTextColor();
            convertView.setTag(holder); // n5abiw el holder fel ligne
        } else {
            // ligne 9dima (recyclage) : nrecuperiw el holder mte3ha
            holder = (ViewHolder) convertView.getTag();
        }

        // njibou el expert mte3 el position hedhi
        Expert expert = getItem(position);
        if (expert == null) {
            return convertView;
        }

        //n3abiw les donnees fel ligne
        holder.imgIcone.setImageResource(expert.getIconeResId());
        holder.txtNom.setText(expert.getNom());
        holder.txtSpecialite.setText(expert.getSpecialite());
        holder.txtTarif.setText(formatTarif.format(expert.getTarifHoraire()) + " DT/h");

        //el pastille : khadhra ken disponible, 7amra ken le
        if (expert.isEstDisponible()) {
            holder.viewPastille.setBackgroundResource(R.drawable.pastille_verte);
        } else {
            holder.viewPastille.setBackgroundResource(R.drawable.pastille_rouge);
        }

        //regle : indisponible W tarif > 50 -> fond gris clair + tarif a7mer barre
        boolean styleSpecial = !expert.isEstDisponible()
                && expert.getTarifHoraire() > SEUIL_TARIF;

        if (styleSpecial) {
            holder.layoutItem.setBackgroundColor(
                    ContextCompat.getColor(getContext(), R.color.gris_clair));
            holder.txtTarif.setTextColor(
                    ContextCompat.getColor(getContext(), R.color.rouge_tarif));
            holder.txtTarif.setPaintFlags(
                    holder.txtTarif.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        } else {
            //style par defaut : lezem nraj3ouh 5ater el ligne tnajem tkoun recyclee
            holder.layoutItem.setBackgroundColor(Color.TRANSPARENT);
            holder.txtTarif.setTextColor(holder.couleurTarifDefaut);
            holder.txtTarif.setPaintFlags(
                    holder.txtTarif.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG);
        }

        return convertView;
    }

    //mettreAJour : tbadel el contenu mte3 nafs el adapter (ma8ir new ExpertAdapter)
    public void mettreAJour(List<Expert> nouvelleListe) {
        setNotifyOnChange(false);   // ma n3aytouch notify 2 marat
        clear();                    // nfar8ou el liste el 9dima
        addAll(nouvelleListe);      // n7ottou el liste el jdida
        notifyDataSetChanged();     // n9oulou lel ListView t3awed tsawer
    }
}