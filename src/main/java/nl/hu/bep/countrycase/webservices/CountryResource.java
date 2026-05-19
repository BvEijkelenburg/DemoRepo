package nl.hu.bep.countrycase.webservices;

import nl.hu.bep.countrycase.model.Country;
import nl.hu.bep.countrycase.model.World;

import javax.json.*;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import java.io.StringReader;

@Path("countries")
public class CountryResource {

    @GET
    @Produces("application/json")
    public String getAll() {
        JsonArrayBuilder jab = Json.createArrayBuilder();
        World.getWorld().getAllCountries().forEach((Country c) -> jab.add(createCountryJsonObject(c)));

        return jab.build().toString();
    }

    private JsonObject createCountryJsonObject(Country c) {
        JsonObjectBuilder job = Json.createObjectBuilder();

        job.add("code", c.getCode());
        job.add("iso3", c.getIso3());
        job.add("name", c.getName());

        return job.build();
    }

    @POST
    @Produces("application/json")
    public String createCountry(String jsonBody) {
        StringReader sr = new StringReader(jsonBody);
        JsonReader jr = Json.createReader(sr);

        JsonObject incomingObject = jr.readObject();
        String code = incomingObject.getString("code");
        String iso3 = incomingObject.getString("iso3");
        String name = incomingObject.getString("name");

        Country created = World.getWorld().addCountry(code, iso3, name);

        return createCountryJsonObject(created).toString();
    }
}
