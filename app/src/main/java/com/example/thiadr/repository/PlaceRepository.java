package com.example.thiadr.repository;

import com.example.thiadr.model.Place;

import java.util.ArrayList;
import java.util.List;

public class PlaceRepository {

    public static List<Place> getAllPlace() {

        List<Place> list = new ArrayList<>();

        list.add(new Place(
                "Hoi An",
                4.8,
                "https://upload.wikimedia.org/wikipedia/commons/9/9f/Hoi_An_Ancient_Town.jpg"
        ));

        list.add(new Place(
                "Da Nang",
                4.6,
                "https://upload.wikimedia.org/wikipedia/commons/5/5a/Da_Nang_City.jpg"
        ));

        list.add(new Place(
                "Ha Noi",
                4.7,
                "https://upload.wikimedia.org/wikipedia/commons/3/38/Hoan_Kiem_Lake_Hanoi.jpg"
        ));

        return list;
    }
}
