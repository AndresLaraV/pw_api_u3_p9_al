package uce.edu.ec.web.api.matricula.application;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uce.edu.ec.web.api.matricula.domain.Materia;
import uce.edu.ec.web.api.matricula.infraestructure.MateriaRepository;

@ApplicationScoped
public class MateriaService {

    @Inject
    private MateriaRepository materiaRepository;

    public List<Materia> listarTodos() {
        return this.materiaRepository.listAll();

    }

    public Materia consultarPorId(Integer id) {
        return this.materiaRepository.findById(id.longValue());
    }

    @Transactional
    public void crear(Materia materia) {
        this.materiaRepository.persist(materia);
    }

    @Transactional
    public void actualizar(Integer id, Materia materia) {
        Materia m = this.consultarPorId(id);
        m.setNombre(materia.getNombre());
        m.setDescripcion(materia.getDescripcion());
        m.setCreditos(materia.getCreditos());
    }

    @Transactional
    public void actualizarParcial(Integer id, Materia materia) {
        Materia m = this.consultarPorId(id);
        if (materia.getNombre() != null) {
            m.setNombre(materia.getNombre());
        }
        if (materia.getDescripcion() != null) {
            m.setDescripcion(materia.getDescripcion());
        }
        if (materia.getCreditos() != null) {
            m.setCreditos(materia.getCreditos());
        }

    }

    @Transactional
    public void eliminar(Integer id) {
        this.materiaRepository.deleteById(id.longValue());
    }

    public List<Materia> buscarPorNombre(String nombre) {
        return this.materiaRepository.find("nombre", nombre).list();
    }

    public Materia buscarPorCodigo(String codigo) {
        return this.materiaRepository.find("codigo", codigo).firstResult();
    }

}
