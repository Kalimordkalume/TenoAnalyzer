package org.infrastructure;

import org.domain.interfaces.TenoRecordRepositoryInterface;
import org.domain.entities.TenoRecord;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class BinaryTenoRecordRepository implements TenoRecordRepositoryInterface {
    private String sourceName;

    public BinaryTenoRecordRepository(String sourceName) {
        this.sourceName = sourceName;
    }

    @Override
    public ArrayList<TenoRecord> retrieveAll(){
        String sourcePathString = buildSourcePath();
        ArrayList<TenoRecord> output = new ArrayList<>();
        try {
            FileInputStream fis = new FileInputStream(sourcePathString);
            ObjectInputStream ois = new ObjectInputStream(fis);
            int recordsCount = ois.readInt();
            for (int i = 0; i < recordsCount; i++) {
                TenoRecord record = (TenoRecord) ois.readObject();
                output.add(record);
            }
            return output;
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }

    @Override
    public boolean saveRecords(List<TenoRecord> records, String outputName) {
        String outputPath = buildOutputPath(outputName);
        try {
            FileOutputStream fos = new FileOutputStream(outputPath);
            ObjectOutputStream oout = new ObjectOutputStream(fos);
            oout.writeInt(records.size());
            for (TenoRecord record : records) {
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

    public boolean saveFilteredRecords(List<TenoRecord> records, String outputName) {
        String outputPath = buildOutputPath(outputName);
        try {
            FileOutputStream fos = new FileOutputStream(outputPath);
            ObjectOutputStream oout = new ObjectOutputStream(fos);
            oout.writeInt(records.size());
            for (TenoRecord record : records) {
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

    private String buildOutputPath(String outputName) {
        String folder = "static";
        return folder + File.separator + outputName;
    }



    private String buildSourcePath(){
        String folder = "static";
        return folder + File.separator + sourceName;
    }


}
