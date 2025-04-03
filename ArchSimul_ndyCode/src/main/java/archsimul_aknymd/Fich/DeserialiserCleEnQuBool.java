package Fich;
import circuit.*;
import com.fasterxml.jackson.databind.KeyDeserializer;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class DeserialiserCleEnQuBool extends KeyDeserializer {
    @Override
    public Object deserializeKey(String keyStr, com.fasterxml.jackson.databind.DeserializationContext ctxt) throws IOException {
        keyStr = keyStr.replaceAll("[\\[\\]]", ""); // Supprime les crochets
        String[] parts = keyStr.split(", ");
        List<QuBool> list = new ArrayList<>();
        for (String part : parts) {
            list.add(QuBool.valueOf(part.trim())); // Convertit chaque élément en QuBool
        }
        return list;
    }
}
