package com.taxtracker.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.taxtracker.entity.UploadedDocument;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

@Repository
@Transactional
public interface DocumentRepository {
	//	private EntityManager entityManager;
//	
//	public UploadedDocument save(UploadedDocument document) {
//		entityManager.persist(document);
//		return document;
//		
//	}
//	public List<UploadedDocument> findByFormId(Long formId){
//		return entityManager.createQuery(
//				"SELECT d FROM UploadedDocument d WHERE d.form90c.id= :formId",
//				UploadedDocument.class
//				)
//				.setParameter("formId", formId)
//				.getResultList();
//	}
}
