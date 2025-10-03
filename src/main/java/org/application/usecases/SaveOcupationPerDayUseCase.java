package org.application.usecases;

import org.domain.entities.DailyRecord;
import org.infrastructure.BinaryDailyRecordRepository;

import java.io.IOException;
import java.util.ArrayList;

public class SaveOcupationPerDayUseCase {

    private final BinaryDailyRecordRepository _repository;

    public SaveOcupationPerDayUseCase(BinaryDailyRecordRepository _repository) {
        this._repository = _repository;
    }

    public void execute(ArrayList<DailyRecord> records) throws IOException {
            _repository.saveDailyRecords(records,"maxDaily.dat");

    }
}
