package com.example.sosintervention;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    // 1. ضعوا هنا الاسم واللقب الكاملين لإمضاء طلب التسعيرة
    private static final String SIGNATURE = "Trabelsi Med Haroun,Soua Adem,Idoudi Mahmoud ";

    private String nom, specialite, telephone, email;
    private double latitude, longitude;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // 2. استرجاع المعطيات المرسلة من الشاشة الرئيسية
        Intent data = getIntent();
        nom = data.getStringExtra(Constants.EXTRA_NOM);
        specialite = data.getStringExtra(Constants.EXTRA_SPECIALITE);
        telephone = data.getStringExtra(Constants.EXTRA_TELEPHONE);
        email = data.getStringExtra(Constants.EXTRA_EMAIL);
        latitude = data.getDoubleExtra(Constants.EXTRA_LATITUDE, 0);
        longitude = data.getDoubleExtra(Constants.EXTRA_LONGITUDE, 0);
        double tarif = data.getDoubleExtra(Constants.EXTRA_TARIF, 0);
        boolean disponible = data.getBooleanExtra(Constants.EXTRA_DISPONIBLE, false);
        int icone = data.getIntExtra(Constants.EXTRA_ICONE, 0);
        int position = data.getIntExtra(Constants.EXTRA_POSITION, 0);
        int total = data.getIntExtra(Constants.EXTRA_TOTAL, 0);

        // 3. عرض المعلومات. الموضع المرسل يبدأ من 1
        ((TextView) findViewById(R.id.tvPosition))
                .setText("Intervenant n°" + position + " sur " + total);
        ((ImageView) findViewById(R.id.ivIcone)).setImageResource(icone);
        ((TextView) findViewById(R.id.tvNom)).setText(nom);
        ((TextView) findViewById(R.id.tvSpecialite)).setText(specialite);
        ((TextView) findViewById(R.id.tvTarif)).setText(tarif + " DT/h");
        ((TextView) findViewById(R.id.tvDisponible))
                .setText(disponible ? "Disponible" : "Indisponible");
        ((TextView) findViewById(R.id.tvTelephone)).setText(telephone);
        ((TextView) findViewById(R.id.tvEmail)).setText(email);

        // 4. ربط الأزرار بالأحداث
        findViewById(R.id.btnAppeler).setOnClickListener(v -> appeler());
        findViewById(R.id.btnLocaliser).setOnClickListener(v -> localiser());
        findViewById(R.id.btnDevis).setOnClickListener(v -> demanderDevis());
    }

    // 5. فتح لوحة الاتصال دون إجراء المكالمة مباشرة
    private void appeler() {
        lancer(new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + telephone)));
    }

    // 6. فتح الخريطة مع علامة على موقع الخبير
    private void localiser() {
        String coords = latitude + "," + longitude;
        Uri uri = Uri.parse("geo:" + coords + "?q=" + coords
                + "(" + Uri.encode(nom) + ")");
        lancer(new Intent(Intent.ACTION_VIEW, uri));
    }

    // 7. تحضير رسالة إلكترونية لطلب التسعيرة مع الإمضاء في الآخر
    private void demanderDevis() {
        String objet = "Demande de devis - " + specialite;
        String message = "Bonjour " + nom + ",\n\n"
                + "J'ai besoin d'une intervention en " + specialite + ". "
                + "Pouvez-vous m'envoyer un devis ?\n\n"
                + "Cordialement,\n" + SIGNATURE;

        // 8. نضع الموضوع والنص في الرابط وفي المعطيات لتتوافق مع كل التطبيقات
        Uri uri = Uri.parse("mailto:" + email
                + "?subject=" + Uri.encode(objet)
                + "&body=" + Uri.encode(message));
        Intent intent = new Intent(Intent.ACTION_SENDTO, uri);
        intent.putExtra(Intent.EXTRA_SUBJECT, objet);
        intent.putExtra(Intent.EXTRA_TEXT, message);
        lancer(intent);
    }

    // 9. التحقق من وجود تطبيق مناسب قبل التشغيل
    private void lancer(Intent intent) {
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            Toast.makeText(this, "Aucune application disponible", Toast.LENGTH_SHORT).show();
        }
    }
}
