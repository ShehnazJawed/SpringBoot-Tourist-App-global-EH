package com.shehnaz.iservice;

import com.shehnaz.entity.Tourist;

import java.util.List;

public interface ITouristService
{
    public String addTourist(Tourist tourist);
    public String updateTourist(Integer id, double budget);
    public String updateTourist(Tourist tourist);
    public String deleteTourist(Integer id);
    public Tourist getTourist(Integer id);
    public List<Tourist> getAllTourists();
}
