package com.qwert;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

public class AlienSubResources {
    private String id;
    private AlienDAO dao;

    public AlienSubResources(String id, AlienDAO dao) {
        this.id = id;
        this.dao = dao;
    }

    @GET
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public Response getAlien() {
        Alien a = dao.getAlien(id);
        if (a == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(a).build();
    }

    @PUT
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public Alien updateAlien(Alien a) {
        a.setAlienId(id); // Ensure ID from path is used
        dao.updateAlien(a);
        return a;
    }

    @DELETE
    public void deleteAlien() {
        dao.deleteAlien(id);
    }
}
