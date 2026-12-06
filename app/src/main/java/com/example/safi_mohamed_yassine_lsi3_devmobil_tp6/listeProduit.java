package com.example.safi_mohamed_yassine_lsi3_devmobil_tp6;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class listeProduit extends AppCompatActivity {

    private ListView ls;
    private Helper h;
    private SimpleCursorAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_liste_produit);

        ls = findViewById(R.id.lst);
        h = new Helper(this);

        afficherProduits();
    }

    private void afficherProduits() {
        Cursor c=h.getAllProducts();
        adapter=new SimpleCursorAdapter(this,R.layout.item,c,new String[]{c.getColumnName(0),(c.getColumnName(1)),c.getColumnName(2)},new int[]{R.id.id,R.id.nom,R.id.prix},1);
        ls.setAdapter(adapter);

        ls.setOnItemClickListener((parent, view, position, id) -> {
            Intent intent = new Intent(listeProduit.this, DetailProduit.class);
            intent.putExtra("id", (int) id);
            startActivity(intent);
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        if (adapter != null && adapter.getCursor() != null) {
            adapter.getCursor().close();
        }

        if (h != null) {
            h.close();
        }
    }
}