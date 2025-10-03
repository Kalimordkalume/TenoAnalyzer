package org.domain.interfaces;

import org.domain.entities.TenoRecord;

import java.io.IOException;
import java.util.List;

public interface TenoRecordRepositoryInterface {

    List<TenoRecord> retrieveAll() throws IOException;
    boolean saveRecords(List<TenoRecord> records,String fileOutputName) throws IOException;


}
