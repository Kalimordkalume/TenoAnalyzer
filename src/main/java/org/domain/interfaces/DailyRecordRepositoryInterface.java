package org.domain.interfaces;

import org.domain.entities.DailyRecord;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

public interface DailyRecordRepositoryInterface {
    boolean saveDailyRecords(List<DailyRecord> dailyRecords, String outputName) throws IOException;
    List<DailyRecord> retrieveAll() throws IOException, ClassNotFoundException;
}
