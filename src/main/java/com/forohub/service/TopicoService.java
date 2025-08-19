package com.forohub.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.forohub.dto.DatosRegistroTopico;
import com.forohub.dto.DatosRespuestaTopico;
import com.forohub.model.Topico;
import com.forohub.repository.TopicoRepository;

@Service
public class TopicoService {

    @Autowired
    private TopicoRepository repository;

    public List<Topico> listarTodos() {
        return repository.findAll();
    }

    public DatosRespuestaTopico obtenerPorId(Long id) {
        Optional<Topico> topico = repository.findById(id);
        if (topico.isPresent()) {
            return new DatosRespuestaTopico(topico.get());
        }
        throw new RuntimeException("Tópico no encontrado");
    }

    public DatosRespuestaTopico registrar(DatosRegistroTopico datos) {
        Topico topico = new Topico();
        topico.setTitulo(datos.titulo());
        topico.setMensaje(datos.mensaje());
        topico.setAutor(datos.autor());
        topico.setCurso(datos.curso());
        
        return new DatosRespuestaTopico(repository.save(topico));
    }

    public DatosRespuestaTopico actualizar(Long id, DatosRegistroTopico datos) {
        Optional<Topico> topicoOptional = repository.findById(id);
        if (topicoOptional.isPresent()) {
            Topico topico = topicoOptional.get();
            topico.setTitulo(datos.titulo());
            topico.setMensaje(datos.mensaje());
            topico.setAutor(datos.autor());
            topico.setCurso(datos.curso());
            
            return new DatosRespuestaTopico(repository.save(topico));
        }
        throw new RuntimeException("Tópico no encontrado");
    }

    public void eliminar(Long id) {
        Optional<Topico> topico = repository.findById(id);
        if (topico.isPresent()) {
            repository.delete(topico.get());
            return;
        }
        throw new RuntimeException("Tópico no encontrado");
    }
}
