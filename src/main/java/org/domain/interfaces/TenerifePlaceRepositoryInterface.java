package org.domain.interfaces;

import org.domain.entities.TenerifePlace;
import org.domain.exceptions.InvalidTenerifePlaceException;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

public interface TenerifePlaceRepositoryInterface {
    boolean save(TenerifePlace tenerifePlace) throws IOException, InvalidTenerifePlaceException;
    TenerifePlace retrieveById(int id) throws IOException;
    List<TenerifePlace> retrieveAll() throws IOException;
    boolean updateById(int id,TenerifePlace newTenerifePlace) throws InvalidTenerifePlaceException, IOException;
}
