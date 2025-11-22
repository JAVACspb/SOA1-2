package com.soa.labwork.resource;

import com.soa.labwork.model.LabWork;
import com.soa.labwork.model.LabWorkInput;
import com.soa.labwork.service.LabWorkService;

import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Path("/labworks")  
@Produces(MediaType.APPLICATION_XML)  
@Consumes(MediaType.APPLICATION_XML)  
public class LabWorkResource {

    private final LabWorkService labWorkService;

    @Inject
    public LabWorkResource(LabWorkService labWorkService) {
        this.labWorkService = labWorkService;
    }

    @GET
    public List<LabWork> getAllLabWorks(
            @QueryParam("sortBy") String sortBy,
            @QueryParam("order") @DefaultValue("asc") String order,
            @QueryParam("page") @DefaultValue("1") int page,
            @QueryParam("size") @DefaultValue("10") int size,
            @QueryParam("id") String id,
            @QueryParam("name") String name,
            @QueryParam("minimalPoint") String minimalPoint,
            @QueryParam("difficulty") String difficulty,
            @QueryParam("disciplineName") String disciplineName,
            @QueryParam("x") String x,
            @QueryParam("y") String y) {
        
        Map<String, String> filters = new HashMap<>();
        
        if (id != null && !id.trim().isEmpty()) {
            filters.put("id", id);
        }
        if (name != null && !name.trim().isEmpty()) {
            filters.put("name", name);
        }
        if (minimalPoint != null && !minimalPoint.trim().isEmpty()) {
            filters.put("minimalPoint", minimalPoint);
        }
        if (difficulty != null && !difficulty.trim().isEmpty()) {
            filters.put("difficulty", difficulty);
        }
        if (disciplineName != null && !disciplineName.trim().isEmpty()) {
            filters.put("discipline.name", disciplineName);  
        }
        if (x != null && !x.trim().isEmpty()) {
            filters.put("coordinates.x", x);  
        }
        if (y != null && !y.trim().isEmpty()) {
            filters.put("coordinates.y", y);  
        }
        
        if (page < 1) {
            page = 1;  
        }
        if (size < 1) {
            size = 10;  
        }
        
        return labWorkService.getAllLabWorks(filters, sortBy, order, page, size);
    }

    @POST
    public Response createLabWork(@Valid LabWorkInput input) {
        
        LabWork created = labWorkService.createLabWork(input);
        
        return Response.status(Response.Status.CREATED)
                .entity(created)
                .build();
    }

    @GET
    @Path("/{id}")
    public LabWork getLabWorkById(@PathParam("id") int id) {
        
        return labWorkService.getLabWorkById(id);
    }

    @PUT
    @Path("/{id}")
    public LabWork updateLabWork(
            @PathParam("id") int id,
            @Valid LabWorkInput input) {
        
        return labWorkService.updateLabWork(id, input);
    }

    @DELETE
    @Path("/{id}")
    public Response deleteLabWork(@PathParam("id") int id) {
        
        labWorkService.deleteLabWork(id);
        
        return Response.ok().build();
    }
}
