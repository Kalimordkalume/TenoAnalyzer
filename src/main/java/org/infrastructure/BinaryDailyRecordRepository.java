package org.infrastructure;

import org.domain.entities.DailyRecord;
import org.domain.interfaces.DailyRecordRepositoryInterface;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class BinaryDailyRecordRepository implements DailyRecordRepositoryInterface {
    public BinaryDailyRecordRepository() {
    }

    @Override
    public boolean saveDailyRecords(List<DailyRecord> dailyRecords, String outputName) throws IOException {
        String outputPath = buildOutputPath(outputName);
        try {
            FileOutputStream fos = new FileOutputStream(outputPath);
            ObjectOutputStream oout = new ObjectOutputStream(fos);
            oout.writeInt(dailyRecords.size());
            for (DailyRecord record : dailyRecords) {
                oout.writeObject(record);
            }
            oout.close();
            fos.close();
            return true;
        } catch (FileNotFoundException e) {
            return false;
        } catch (IOException e) {
            return false;
        }
    }

    @Override
    public ArrayList<DailyRecord> retrieveAll() throws IOException, ClassNotFoundException {
        ArrayList<DailyRecord> records = new ArrayList<>();

        FileInputStream fis = new FileInputStream(buildOutputPath("maxDaily.dat"));
        ObjectInputStream inputStream = new ObjectInputStream(fis);

        int totalObjects = inputStream.readInt();


        for (int i = 0; i < totalObjects; i++) {
            DailyRecord record = (DailyRecord) inputStream.readObject();
            records.add(record);
        }
        inputStream.close();
        fis.close();
        return records;
    }

    private String buildOutputPath(String outputName) {
        String folder = "static";
        return folder + File.separator + outputName;
    }
}

