package com.example.listycity;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {

    ListView citiesListView;
    ArrayAdapter<String> citiesArrayAdapter;
    ArrayList<String> cityData;
    int selectedPosition = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        citiesListView = findViewById(R.id.city_list);
        final LinearLayout newCityEntryLayout = findViewById(R.id.add_city_layout);
        final EditText cityNameInput = findViewById(R.id.new_city_edit_text);
        Button showAddCityViewButton = findViewById(R.id.add_city_button);
        Button addNewCityButton = findViewById(R.id.confirm_button);
        Button removeCityButton = findViewById(R.id.delete_city_button);

        String[] initialCities = {"Karachi", "Lahore", "Islamabad", "Faisalabad", "Rawalpindi", "Peshawar", "Quetta", "Multan"};
        cityData = new ArrayList<>(Arrays.asList(initialCities));

        citiesArrayAdapter = new ArrayAdapter<>(this, R.layout.content, cityData);
        citiesListView.setAdapter(citiesArrayAdapter);

        showAddCityViewButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                newCityEntryLayout.setVisibility(View.VISIBLE);
            }
        });

        addNewCityButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String enteredCityName = cityNameInput.getText().toString();

                if (!enteredCityName.isEmpty()) {
                    cityData.add(enteredCityName);
                    citiesArrayAdapter.notifyDataSetChanged();
                    cityNameInput.setText("");
                }

                newCityEntryLayout.setVisibility(View.GONE);
            }
        });

        citiesListView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                selectedPosition = position;
            }
        });

        removeCityButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (selectedPosition != -1) {
                    cityData.remove(selectedPosition);
                    citiesArrayAdapter.notifyDataSetChanged();
                    selectedPosition = -1;
                }
            }
        });
    }
}