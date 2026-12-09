package com.example.seminar10;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface SportivDao {

    // 1. inserare
    @Insert
    void insert(Sportiv sportiv);

    // 2. selectie toate inregistrarile
    @Query("SELECT * FROM sportivi")
    List<Sportiv> getAll();

    // 3. selectie pe baza unui criteriu (nume)
    @Query("SELECT * FROM sportivi WHERE nume = :nume COLLATE NOCASE LIMIT 1")
    Sportiv getByNume(String nume);

    // 4. alte metode
    @Query("SELECT * FROM sportivi WHERE id = :id")
    Sportiv getById(int id);

    @Query("SELECT * FROM sportivi WHERE varsta BETWEEN :min AND :max")
    List<Sportiv> getByVarsta(int min, int max);

    @Query("SELECT COUNT(*) FROM sportivi")
    int count();

    @Update
    void update(Sportiv sportiv);

    @Delete
    void delete(Sportiv sportiv);

    @Query("DELETE FROM sportivi")
    void deleteAll();
}