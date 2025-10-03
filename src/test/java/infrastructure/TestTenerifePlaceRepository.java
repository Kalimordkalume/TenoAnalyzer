package infrastructure;

import org.domain.entities.TenerifePlace;
import org.domain.entities.TenoRecord;
import org.domain.exceptions.InvalidTenerifePlaceException;
import org.infrastructure.RandomAccessFileTenerifePlaceRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

public class TestTenerifePlaceRepository {
    private final String fileName = "lugaresT.dat";

    @BeforeEach
    public void setup() {
        File file = new File("static" + File.separator + fileName);
        if (file.exists()) {
            System.out.println("Eliminando fichero previo: " + file.getAbsolutePath());
            file.delete();
        } else {
            System.out.println("No existe fichero previo, comenzando limpio");
        }
    }
    @Test
    public void saveAndRetrieveAll() throws InvalidTenerifePlaceException, IOException {
        RandomAccessFileTenerifePlaceRepository repo = new RandomAccessFileTenerifePlaceRepository(fileName);

        TenerifePlace place1 = new TenerifePlace("L", 100, 5000f);
        TenerifePlace place2 = new TenerifePlace("La Matanza", 30, 1000f);

        System.out.println("Guardando registros...");
        Assertions.assertTrue(repo.save(place1), "Guardar place1 falló");
        System.out.println("Guardado: " + place1);

        Assertions.assertTrue(repo.save(place2), "Guardar place2 falló");
        System.out.println("Guardado: " + place2);

        ArrayList<TenerifePlace> data = repo.retrieveAll();
        System.out.println("\nRegistros recuperados: " + data.size());
        for (int i = 0; i < data.size(); i++) {
            System.out.println("Registro " + i + ": " + data.get(i));
        }

        Assertions.assertEquals(2, data.size(), "Número de registros incorrecto");
        Assertions.assertEquals(place1, data.get(0), "Primer registro no coincide");
        Assertions.assertEquals(place2, data.get(1), "Segundo registro no coincide");
    }
    @Test
    public void saveAndRetrievePartialById() throws IOException, InvalidTenerifePlaceException {
        RandomAccessFileTenerifePlaceRepository repo = new RandomAccessFileTenerifePlaceRepository(fileName);

        TenerifePlace[] places = new TenerifePlace[]{
                new TenerifePlace("L", 100, 5000f),
                new TenerifePlace("La Matanza", 30, 1000f),
                new TenerifePlace("Puerto de la Cruz", 50, 2000f),
                new TenerifePlace("Santa Cruz", 80, 4000f),
                new TenerifePlace("Icod de los Vinos", 20, 500f)
        };

        System.out.println("Guardando 5 registros...");
        for (TenerifePlace p : places) {
            Assertions.assertTrue(repo.save(p), "Fallo al guardar: " + p);
            System.out.println("Guardado: " + p);
        }

        System.out.println("\nRecuperando solo los primeros 3 registros por ID:");
        for (int i = 0; i < 3; i++) {
            TenerifePlace retrieved = repo.retrieveById(i);
            System.out.println("Registro " + i + ": " + retrieved);
            Assertions.assertEquals(places[i], retrieved, "Registro " + i + " no coincide");
        }

        System.out.println("\nIntentando recuperar registro fuera de rango (ID=10)");
        TenerifePlace outOfRange = repo.retrieveById(10);
        System.out.println("Resultado esperado: null, obtenido: " + outOfRange);
        Assertions.assertNull(outOfRange, "Registro fuera de rango debería ser null");
    }


}
