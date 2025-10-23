package com.example.ac_23_10_2025_googlemapsbasickmap;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptor;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;

public class MainActivity extends AppCompatActivity implements OnMapReadyCallback {

    private GoogleMap myMap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager().findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);
    }

    @Override
    public void onMapReady(GoogleMap googleMap){
        myMap = googleMap;
        LatLng warnes = new LatLng(-17.606355951867755, -63.15267057432504);

        myMap.moveCamera(CameraUpdateFactory.newLatLng(warnes));
        MarkerOptions options = new MarkerOptions().position(warnes).title("Mi casa");
        options.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_AZURE));
        myMap.addMarker(options);


        myMap = googleMap;
        LatLng warnes2 = new LatLng(-17.603972716404453, -63.1347963207109);

        myMap.moveCamera(CameraUpdateFactory.newLatLng(warnes2));
        MarkerOptions options2 = new MarkerOptions().position(warnes2).title("Casa de mi tia");
        options2.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_BLUE));
        myMap.addMarker(options2);

        myMap = googleMap;
        LatLng warnes3 = new LatLng(-17.60709654949651, -63.15412655155808);

        myMap.moveCamera(CameraUpdateFactory.newLatLng(warnes3));
        MarkerOptions options3 = new MarkerOptions().position(warnes3).title("Colegio anterior");
        options3.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET));
        myMap.addMarker(options3);
    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture){
        super.onPointerCaptureChanged(hasCapture);
    }
}