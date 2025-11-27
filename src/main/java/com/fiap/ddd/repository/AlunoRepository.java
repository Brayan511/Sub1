// RM564317 - Brayan dos Santos Sousa
package com.fiap.ddd.repository;

import com.fiap.ddd.model.AlunoEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import javax.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class AlunoRepository implements PanacheRepository<AlunoEntity> {}
