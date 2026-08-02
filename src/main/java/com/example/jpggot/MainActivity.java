package com.example.jpggot;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ImageAdapter imageAdapter; // для проверки локально менять адаптер везде

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<String> serverImages = new ArrayList<>(); //затычка

        // картинки с сервера сюда потом вставить типа вот так снизу (спиздил, хз будет ли работать)
        /*
        serverImages.add("https://picsum.photos/id/237/600/400");
        serverImages.add("https://picsum.photos/id/238/600/400");
        */

        imageAdapter = new ImageAdapter(serverImages);
        recyclerView.setAdapter(imageAdapter);

        //проверял локально не удалять картинки из drawable
        /*
        List<Integer> localImages = new ArrayList<>();
        localImages.add(R.drawable.img_1);
        localImages.add(R.drawable.img_2);
        localImages.add(R.drawable.img_3);
        // imageAdapter = new LocalImageAdapter(localImages);
        */
    }
}