package org.main;

import org.application.usecases.CalculateMaximumOcuppationOfCarUseCase;
import org.application.usecases.SaveOcupationPerDayUseCase;
import org.domain.entities.DailyRecord;
import org.infrastructure.BinaryDailyRecordRepository;
import org.infrastructure.BinaryTenoRecordRepository;
import org.infrastructure.CSVTenoRecordRepository;

import java.util.ArrayList;

public class Main {
    static void main() {
        BinaryDailyRecordRepository repo = new BinaryDailyRecordRepository();
        SaveOcupationPerDayUseCase useCase = new SaveOcupationPerDayUseCase(repo);
        CalculateMaximumOcuppationOfCarUseCase usecase2 = new CalculateMaximumOcuppationOfCarUseCase(new CSVTenoRecordRepository("teno-dataset.csv"),new BinaryTenoRecordRepository("TenoCars.dat"));

        ArrayList<DailyRecord> map = usecase2.execute();

        for (DailyRecord record : map) {

            System.out.println(record.toString());
        }



    }
}
