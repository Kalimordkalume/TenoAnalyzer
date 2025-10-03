package org.infrastructure;

import org.domain.entities.TenoRecord;
import org.domain.interfaces.TenoRecordRepositoryInterface;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CSVTenoRecordRepository implements TenoRecordRepositoryInterface {

    private String sourceName;

    public CSVTenoRecordRepository(String sourceName) {
        this.sourceName = sourceName;
    }

    @Override
    public ArrayList<TenoRecord> retrieveAll() throws IOException {
        String sourcePath = buildSourcePath();
        try (BufferedReader br = new BufferedReader(new FileReader(sourcePath))) {
            ArrayList<TenoRecord> output = new ArrayList<>();
            br.readLine();

            String dataLine;

            while ((dataLine = br.readLine()) != null) {
                String[] formattedData = dataLine.split(",");
                TenoRecord record = buildFromParsedData(formattedData);
                output.add(record);
            }
            return output;
        }

    }

    @Override
    public boolean saveRecords(List<TenoRecord> records, String fileOutputName) throws IOException {
        return false;
    }


    private TenoRecord buildFromParsedData(String[] formattedData) {

        LocalDate visitDate = LocalDateTime.parse(formattedData[0]).toLocalDate();
        int personsAmount = Integer.parseInt(formattedData[2]);
        int carsAmount = Integer.parseInt(formattedData[1]);
        return new  TenoRecord(visitDate, personsAmount, carsAmount);

    }


    private String buildOutputPath(String outputName) {
        String folder = "static";
        return folder + File.separator + outputName;
    }



    private String buildSourcePath(){
        String folder = "static";
        return folder + File.separator + sourceName;
    }
}
