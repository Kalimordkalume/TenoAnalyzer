package org.application.usecases;

import org.domain.entities.DailyRecord;
import org.domain.entities.TenoRecord;
import org.infrastructure.BinaryTenoRecordRepository;
import org.infrastructure.CSVTenoRecordRepository;

import java.io.IOException;
import java.time.LocalDate;
import java.util.*;

public class CalculateMaximumOcuppationOfCarUseCase {

    private CSVTenoRecordRepository csvTenoRecordRepository;
    private BinaryTenoRecordRepository binaryTenoRecordRepository;

    public CalculateMaximumOcuppationOfCarUseCase(CSVTenoRecordRepository csvTenoRecordRepository, BinaryTenoRecordRepository binaryTenoRecordRepository) {
        this.csvTenoRecordRepository = csvTenoRecordRepository;
        this.binaryTenoRecordRepository = binaryTenoRecordRepository;
    }

    private void publishDataIntoBinary() throws IOException {
        ArrayList<TenoRecord> records = csvTenoRecordRepository.retrieveAll();
        binaryTenoRecordRepository.saveRecords(records, "TenoCars.dat");
    }

    public ArrayList<DailyRecord> execute() {
        try {
            publishDataIntoBinary();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        ArrayList<TenoRecord> records = binaryTenoRecordRepository.retrieveAll();

        Map<LocalDate, TenoRecord> maxRecordPerDay = new HashMap<>();


        for (TenoRecord record : records) {

            LocalDate date = record.getVisitDate();
            if (record.getCarsAmount() == 0) continue;

            if (!maxRecordPerDay.containsKey(date) ||
                    record.maxOcupation() > maxRecordPerDay.get(date).maxOcupation()) {
                maxRecordPerDay.put(date, record);
            }
        }

        ArrayList<DailyRecord> dailyRecords = new ArrayList<>();
        List<LocalDate> sortedDates = new ArrayList<>(maxRecordPerDay.keySet());
        Collections.sort(sortedDates);

        for (LocalDate date : sortedDates) {
            TenoRecord r = maxRecordPerDay.get(date);
            dailyRecords.add(new DailyRecord(date, r.maxOcupation()));
        }

        return dailyRecords;
    }


}
