// RM564317 - Brayan dos Santos Sousa
package com.fiap.ddd.resource;

import com.fiap.ddd.model.AlunoEntity;
import com.fiap.ddd.repository.AlunoRepository;

import javax.inject.Inject;
import javax.transaction.Transactional;
import javax.validation.Valid;
import javax.ws.rs.*;
import javax.ws.rs.core.*;
import java.net.URI;

@Path("/alunos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AlunoResource {

    @Inject
    AlunoRepository repo;

    @GET
    public java.util.List<AlunoEntity> listAll() {
        return repo.listAll();
    }

    @GET @Path("{id}")
    public Response find(@PathParam("id") Long id) {
        AlunoEntity a = repo.findById(id);
        if (a == null) return Response.status(404).build();
        return Response.ok(a).build();
    }

    @POST @Transactional
    public Response create(@Valid AlunoEntity a, @Context UriInfo ui) {
        repo.persist(a);
        URI uri = ui.getAbsolutePathBuilder().path(a.getCodigo().toString()).build();
        return Response.created(uri).entity(a).build();
    }

    @PUT @Path("{id}") @Transactional
    public Response update(@PathParam("id") Long id, @Valid AlunoEntity d) {
        AlunoEntity a = repo.findById(id);
        if (a == null) return Response.status(404).build();
        a.setNome(d.getNome());
        a.setIdade(d.getIdade());
        a.setDataDeNascimento(d.getDataDeNascimento());
        return Response.ok(a).build();
    }

    @DELETE @Path("{id}") @Transactional
    public Response delete(@PathParam("id") Long id) {
        if (!repo.deleteById(id)) return Response.status(404).build();
        return Response.noContent().build();
    }
}
