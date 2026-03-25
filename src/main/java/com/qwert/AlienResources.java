package com.qwert;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;

@Path("aliens")
public class AlienResources {
    private final AlienDAO dao = new AlienDAO();

    @GET
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public List<Alien> getAliens() {
        return dao.getAliens();
    }

    @POST
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public Alien createAlien(Alien a) {
        dao.createAlien(a);
        return a;
    }

    @Path("{id}")
    public AlienSubResources getAlienSubResource(@PathParam("id") String id) {
        return new AlienSubResources(id, dao);
    }
}
