package org.infrastructure;

import org.domain.entities.TenerifePlace;
import org.domain.exceptions.InvalidTenerifePlaceException;
import org.domain.interfaces.TenerifePlaceRepositoryInterface;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;

public class RandomAccessFileTenerifePlaceRepository implements TenerifePlaceRepositoryInterface {

    String sourceFileName;
    final int NAME_LENGTH = TenerifePlace.NAME_LENGTH;
    public RandomAccessFileTenerifePlaceRepository(String sourceFileName) {
        this.sourceFileName = sourceFileName;
    }

    @Override
    public boolean save(TenerifePlace tenerifePlace) throws IOException, InvalidTenerifePlaceException {

        validate(tenerifePlace);

        RandomAccessFile randomAccessFile = new RandomAccessFile(buildSourcePath(),"rw");
        randomAccessFile.seek(randomAccessFile.length());

        writeFixedString(tenerifePlace.getIslandPlace(), randomAccessFile);
        randomAccessFile.writeInt(tenerifePlace.getVisitors());

        randomAccessFile.writeFloat(tenerifePlace.getRevenue());
        randomAccessFile.close();
        return true;
    }


    private void validate(TenerifePlace tenerifePlace) throws InvalidTenerifePlaceException {
        if (tenerifePlace == null) {
            throw new InvalidTenerifePlaceException(null);
        }

        String name = tenerifePlace.getIslandPlace();
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidTenerifePlaceException(tenerifePlace);
        }
        if (name.length() > 50) {
            throw new InvalidTenerifePlaceException(tenerifePlace);
        }

        if (tenerifePlace.getVisitors() < 0) {
            throw new InvalidTenerifePlaceException(tenerifePlace);
        }

        if (tenerifePlace.getRevenue() < 0) {
            throw new InvalidTenerifePlaceException(tenerifePlace);
        }
    }

    @Override
    public TenerifePlace retrieveById(int id) throws IOException {


        RandomAccessFile accessor = new RandomAccessFile(buildSourcePath(),"r");
        long bytesLoaded = accessor.length();
        int NAME_LENGTH = 50;
        int bytesPerRecord = NAME_LENGTH * 2 + 4 + 4; // 50*2 + int + float = 108
        long numberOfObjects = (bytesLoaded / bytesPerRecord);
        if (bytesLoaded == 0 || numberOfObjects == 0) return null;

        int adjustedPointer = id * bytesPerRecord;

        if (adjustedPointer >= bytesLoaded) {
            return null;
        }

        accessor.seek(adjustedPointer);
        char[] chars = new char[NAME_LENGTH];
        for (int i = 0; i < NAME_LENGTH; i++) {
            chars[i] = accessor.readChar();
        }

        String islandPlace = new String(chars).trim();
        int visitors = accessor.readInt();
        float revenue = accessor.readFloat();


        TenerifePlace tenerifePlace = new TenerifePlace(islandPlace, visitors, revenue);
        accessor.close();

        return tenerifePlace;
    }

    @Override
    public ArrayList<TenerifePlace> retrieveAll() throws IOException {
        ArrayList<TenerifePlace> output = new ArrayList<>();
        RandomAccessFile accessor = new RandomAccessFile(buildSourcePath(),"r");

        long bytesLoaded = accessor.length();

        if  (bytesLoaded == 0){
            return output;
        }

        int bytesPerRecord = NAME_LENGTH * 2 + 4 + 4; // 50*2 + int + float = 108
        int numberOfObjects = (int)(bytesLoaded / bytesPerRecord);

        accessor.seek(0);
        for (int i = 0; i < numberOfObjects; i++) {
            char[] chars = new char[NAME_LENGTH];
            for (int j = 0; j < NAME_LENGTH; j++) {
                chars[j] = accessor.readChar();
            }
            String islandPlace = new String(chars).trim();
            int visitors = accessor.readInt();
            float revenue = accessor.readFloat();

            TenerifePlace tenerifePlace = new TenerifePlace(islandPlace, visitors, revenue);
            output.add(tenerifePlace);
        }
        accessor.close();
        return output;
    }

    @Override
    public boolean updateById(int id,TenerifePlace newTenerifePlace) throws InvalidTenerifePlaceException, IOException {
        validate(newTenerifePlace);

        RandomAccessFile accessor = new RandomAccessFile(buildSourcePath(),"rw");
        int bytesPerRecord = NAME_LENGTH * 2 + 4 + 4;
        long pointerPosition = id * bytesPerRecord;

        if (pointerPosition >= accessor.length()){
            accessor.close();
            return false;
        }

        accessor.seek(pointerPosition);
        writeFixedString(newTenerifePlace.getIslandPlace(), accessor);
        accessor.writeInt(newTenerifePlace.getVisitors());
        accessor.writeFloat(newTenerifePlace.getRevenue());
        accessor.close();
        return true;
    }

    private String buildSourcePath(){
        return "static" + File.separator + sourceFileName;
    }
    private void writeFixedString(String name,RandomAccessFile randomAccessFile) throws IOException{
        StringBuilder sb = new StringBuilder(name);
        if (sb.length() > NAME_LENGTH) sb.setLength(NAME_LENGTH);
        while (sb.length() < NAME_LENGTH){sb.append(' ');}

        for(int i = 0; i < NAME_LENGTH; i++){
            randomAccessFile.writeChar(sb.charAt(i));
        }
    }

}
