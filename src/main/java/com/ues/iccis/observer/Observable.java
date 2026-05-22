/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ues.iccis.observer;

/**
 *
 * @author edwin
 */
public interface Observable {

    void agregarObserver(Observer observer);

    void removerObserver(Observer observer);

    void notificarObservers();
}
