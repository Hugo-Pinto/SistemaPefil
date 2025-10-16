package br.com.github.hugo.pinto.Perfil.repository;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;

@Entity
public class PerfilEntity extends PanacheEntity{
    public String nome;
    public int idade;
}
