
package config;

import java.nio.file.Path;
import java.nio.file.Paths;


public interface RutasArchivos {
    static final String BASE = "src/data/";
    static final String FILE_CSV = "inventario.csv";
    static final String FILE_BIN = "inventario.dat";
    static final String FILE_JSON = "inventario.json";
    
    static Path getRutaCSV(){
        return Paths.get(BASE,FILE_CSV);
    }
    static Path getRutaBIN(){
        return Paths.get(BASE,FILE_BIN);
    }
    
    static Path getRutaJSON(){
        return Paths.get(BASE,FILE_JSON);
    }
    static String getRutaCSVString(){
        return getRutaCSV().toString();
    }
    static String getRutaBINString(){
        return getRutaBIN().toString();
    }
    static String getRutaJSONString(){
        return getRutaJSON().toString();
    }
    
}
