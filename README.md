

### Proyecto: TenoAnalyzer – Mapeo de requisitos a código

Este README mapea cada requerimiento del enunciado a clases/métodos concretos del proyecto. Los datos de entrada/salida se ubican en `static/`.

### Datos y rutas relevantes
- `static/teno-dataset.csv`: CSV de afluencia a Teno
- `static/TenoCars.dat`: copia binaria de registros de Teno
- `static/maxDaily.dat`: resultados diarios (ocupación por día)
- `static/lugaresT.dat`: fichero de acceso aleatorio con lugares de Tenerife

---

### 1) Clase InstanciaTeno (Serializable)
- Implementación equivalente: `org.domain.entities.TenoRecord`
- Campos: fecha (`visitDate`), personas (`personsAmount`), coches (`carsAmount`)
- Método relacionado con ocupación: `maxOcupation()`

---

### 2) GestorBinario: leerFichero(csv) y hacerCopiaSeguridad(binario)
- Interfaz: `org.domain.interfaces.TenoRecordRepositoryInterface`
- Lectura CSV → `ArrayList<TenoRecord>`: `org.infrastructure.CSVTenoRecordRepository#retrieveAll()`
- Guardar binario `TenoCars.dat`: `org.infrastructure.BinaryTenoRecordRepository#saveRecords(records, "TenoCars.dat")`
- Leer binario `TenoCars.dat`: `org.infrastructure.BinaryTenoRecordRepository#retrieveAll()`

---

### 3) Análisis de datos
- 3.1 Máxima ocupación personas/coche: `org.application.usecases.CalculateMaximumOcuppationOfCarUseCase#execute()`
- 3.2 Escribir por día (maxDaily.dat): `org.application.usecases.SaveOcupationPerDayUseCase#execute(records)` + `org.infrastructure.BinaryDailyRecordRepository#saveDailyRecords(records, "maxDaily.dat")`
- Test de integración asociado: `integration/TestSaveOcupationPerDay` (round-trip de guardar/recuperar con `BinaryDailyRecordRepository#retrieveAll()`)

Notas: el enunciado menciona “máximo de coches diario”; aquí se persiste la métrica de ocupación diaria (personas/coche), coherente con el análisis solicitado.

---

### 4)–5) Fichero de acceso aleatorio y clase LugarTenerife
- Clase: `org.domain.entities.TenerifePlace` (Serializable)
- Campos: lugar (`islandPlace`), visitantes (`visitors`), recaudación (`revenue`)
- Longitud fija del nombre: 50 caracteres (el enunciado sugiere 10; se adopta 50 para flexibilidad)

---

### 6) GestorAleatorio sobre `lugaresT.dat`
- Implementación: `org.infrastructure.RandomAccessFileTenerifePlaceRepository`
- Guardar al final (equiv. `guardarLugar`): `save(TenerifePlace)`
- Ver por posición (equiv. `verLugar`): `retrieveById(int)`
- Ver todos (equiv. `verTodosLugares`): `retrieveAll()`
- Modificar por posición (equiv. `modificarLugar`): `updateById(int, TenerifePlace)`
- Validación de entrada: `InvalidTenerifePlaceException`

---

### 7) Menú
Se prescinde de interfaz de usuario. Las operaciones se exponen como casos de uso y repositorios y están cubiertas por tests.

### Tests relacionados
- `infrastructure/TestExtractContentFromCsv`: lectura CSV
- `infrastructure/TestSaveCopy`: guardado binario de TenoRecords
- `integration/TestCalculateMinimumOccupation`: cálculo de ocupación diaria
- `integration/TestSaveOcupationPerDay`: persistencia y recuperación de `DailyRecord` en `maxDaily.dat`
- `infrastructure/TestTenerifePlaceRepository`: CRUD de acceso aleatorio

### Ejecución rápida (orientativa)
- Ocupación diaria: `org.application.usecases.CalculateMaximumOcuppationOfCarUseCase#execute`
- Guardar resultados diarios: `org.application.usecases.SaveOcupationPerDayUseCase#execute`

