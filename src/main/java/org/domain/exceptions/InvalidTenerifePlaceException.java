package org.domain.exceptions;

import org.domain.entities.TenerifePlace;

public class InvalidTenerifePlaceException extends Exception {
    private final TenerifePlace attemptedPlace;

    public InvalidTenerifePlaceException(TenerifePlace attemptedPlace) {
        String generatedMessage = generateErrorMessage(attemptedPlace);
        super(generatedMessage);
        this.attemptedPlace = attemptedPlace;

    }

    private static String generateErrorMessage(TenerifePlace place) {
        if (place == null) {
            return "TenerifePlace no puede ser null";
        }

        StringBuilder sb = new StringBuilder("TenerifePlace inválido: ");

        if (place.getIslandPlace() == null || place.getIslandPlace().trim().isEmpty()) {
            sb.append("[Nombre vacío] ");
        } else if (place.getIslandPlace().length() > 50) {
            sb.append("[Nombre demasiado largo: ").append(place.getIslandPlace().length()).append(" caracteres] ");
        }

        if (place.getVisitors() < 0) {
            sb.append("[Número de visitantes negativo: ").append(place.getVisitors()).append("] ");
        }

        if (place.getRevenue() < 0) {
            sb.append("[Revenue negativo: ").append(place.getRevenue()).append("] ");
        }

        if (sb.toString().equals("TenerifePlace inválido: ")) {
            return "TenerifePlace válido";
        }

        return sb.toString().trim();
    }


}
