/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.hibernate.orm;

import java.time.LocalDate;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateORM {

    public static void main(String[] args) {
        // Configura Hibernate
        Configuration configuration = new Configuration();
        configuration.configure("hibernate.cfg.xml");

        // Construye SessionFactory
        try (SessionFactory sessionFactory = configuration.buildSessionFactory()) {
            // Abre una sesión
            Session session = sessionFactory.openSession();
            session.beginTransaction();

            // Crea un nuevo paciente con los datos de la tabla
            Patient patient1 = new Patient("Nuevo Paciente", LocalDate.of(1990, 5, 15), "M", "3012345678", "Ninguna", "A+");
            session.persist(patient1); // Usa persist para entidades nuevas
            System.out.println("Paciente guardado: " + patient1);

            // Recupera el paciente
            Patient retrievedPatient = session.get(Patient.class, patient1.getIdPaciente());
            System.out.println("Paciente recuperado: " + retrievedPatient);

            session.getTransaction().commit();
            session.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
