package nl.hu.bep.countrycase.webservices;

import javax.json.Json;
import javax.json.JsonArrayBuilder;
import javax.json.JsonObject;
import javax.json.JsonObjectBuilder;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import java.util.List;
import java.util.Map;

@Path("/demo")
public class DemoResource {
    @GET
    @Produces("application/json")
    public String myInfo() {
        var data = Map.of(
                "naam", "Bart van Eijkelenburg",
                "adres", "Heidelberglaan 15",
                "klassen", List.of("SDU1A", "V1C"));


        JsonObjectBuilder job = Json.createObjectBuilder();
        job.add("klantnaam", data.get("naam").toString());
        job.add("huisadres", data.get("adres").toString());

        if (data.get("klassen") instanceof List<?> klassen) {
            JsonArrayBuilder jab = Json.createArrayBuilder();
            for (Object klas : klassen) {
                jab.add(klas.toString());
            }

            job.add("mijnklassen", jab);
        }

        return job.build().toString();
    }
}
