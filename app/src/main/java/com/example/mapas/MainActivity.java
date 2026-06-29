package com.example.mapas;

import android.os.Bundle;
import com.google.android.gms.maps.model.CameraPosition;
import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.maps.CameraUpdate;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;

import android.graphics.Color;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PolylineOptions;

public class MainActivity extends AppCompatActivity implements OnMapReadyCallback {

    private GoogleMap mapa;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        SupportMapFragment mapFragment = (SupportMapFragment)
                getSupportFragmentManager()
                        .findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        mapa = googleMap;

        mapa.setMapType(GoogleMap.MAP_TYPE_SATELLITE);
        mapa.getUiSettings().setZoomControlsEnabled(true);

        // Punto central (UTEQ)
        LatLng uteq = new LatLng(-1.0124400199663697, -79.46724050475193);

        // Marcador en el centro
        mapa.addMarker(new MarkerOptions()
                .position(uteq)
                .title("UTEQ"));


        PolylineOptions lineas = new PolylineOptions()
                .add(new LatLng(-1.0121140278970204, -79.46819421624208))
                .add(new LatLng(-1.0121410882411654, -79.46599288121855))
                .add(new LatLng(-1.0129709699523353, -79.46603798929593))
                .add(new LatLng(-1.013034112427699, -79.46812204103436))
                .add(new LatLng(-1.0121140278970204, -79.46819421624208));

        lineas.width(8);
        lineas.color(Color.RED);
        mapa.addPolyline(lineas);

        // Mover la cámara al centro (UTEQ)
        CameraUpdate camUpd = CameraUpdateFactory.newLatLngZoom(uteq, 17);
        mapa.moveCamera(camUpd);
    }
}