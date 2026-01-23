package uce.edu.ec.web.api.matricula.interfaces;

import java.util.List;

import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PATCH;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import uce.edu.ec.web.api.matricula.application.MateriaService;
import uce.edu.ec.web.api.matricula.domain.Materia;

@Path("/materias")
public class MateriaResource {

    @Inject
    private MateriaService materiaService;

    @GET
    @Path("/")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Materia> listarTodos() {
        return this.materiaService.listarTodos();

    }

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_XML)
    public Materia consultarPorId(@PathParam("id") Integer iden) {
        return this.materiaService.consultarPorId(iden);
    }

    @POST
    @Path("")
    public Response guardar(Materia materia) {
        this.materiaService.crear(materia);
        return Response.status(Response.Status.CREATED).entity(materia).build();
    }

    @PUT
    @Path("/{id}")
    public Response actualizar(@PathParam("id") Integer id, Materia materia) {
        this.materiaService.actualizar(id, materia);
        return Response.status(209).entity(materia).build();
    }

    @PATCH
    @Path("/{id}")
    public void actualizarParcial(@PathParam("id") Integer id, Materia materia) {
        this.materiaService.actualizarParcial(id, materia);

    }

    @DELETE
    @Path("/{id}")
    public void borrar(@PathParam("id") Integer id) {
        this.materiaService.eliminar(id);
    }

    // Endpoint: buscar por nombre
    @GET
    @Path("/{nombre}")
    public List<Materia> buscarPorNombre(@PathParam("nombre") String nombre) {
        return this.materiaService.buscarPorNombre(nombre);
    }

    // Endpoint: contar materias
    @GET
    @Path("/{codigo}")
    public Materia buscarPorCodigo(@PathParam("codigo") String codigo) {
        return this.materiaService.buscarPorCodigo(codigo);
    }

}
