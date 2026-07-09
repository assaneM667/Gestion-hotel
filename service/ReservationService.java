package service;

import entity.ReservationEntity;
import entity.StatutReservation;

import java.util.ArrayList;
import java.util.List;

public class ReservationService {

    private static List<ReservationEntity> reservations = new ArrayList<>();
    private static int compteur = 0;

    public void ajouterReservation(ReservationEntity reservation){
        compteur++;
        reservation.setId(compteur);
        reservations.add(reservation);
    }

    public List<ReservationEntity> getReservationsActives() {
        List<ReservationEntity> liste = new ArrayList<>();
        for (ReservationEntity r : reservations) {
            if (r.getStatut().equals(StatutReservation.VALIDEE)) {
                liste.add(r);
            }
        }
        return liste;
    }

    public boolean annulerReservation(int id) {
        for (ReservationEntity r : reservations) {
            if (r.getId() == id) {
                r.setStatut(StatutReservation.ANNULEE);
                return true;
            }
        }
        return false;
    }