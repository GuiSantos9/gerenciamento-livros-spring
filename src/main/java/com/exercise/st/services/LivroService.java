package com.exercise.st.services;

import com.exercise.st.models.LivroModel;
import com.exercise.st.repositories.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LivroService {

    @Autowired
    private LivroRepository livroRepository;

    //metodo para listar livros
    public List<LivroModel> findAll(){
        return livroRepository.findAll();
    }

    //metodo para criar livros
    public LivroModel criarLivro(LivroModel livroModel){
        return livroRepository.save(livroModel);
    }

    //metodo para deletar livros
    public void deletarLivro(Long id){
        livroRepository.deleteById(id);
    }

    //metodo para buscar livros pelo id
    public LivroModel buscarLivro(Long id){
        return livroRepository.findById(id).get();
    }

    //metodo para atualizar livros
    public LivroModel atualizarLivro(Long id, LivroModel livroModel){
        LivroModel newLivroModel = livroRepository.findById(id).get();
        newLivroModel.setTitulo(livroModel.getTitulo());
        return livroRepository.save(newLivroModel);
    }

}
