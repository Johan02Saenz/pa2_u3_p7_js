package com.uce.edu;

import java.time.LocalDate;

import com.uce.edu.application.PasaporteService;
import com.uce.edu.application.PersonaService;
import com.uce.edu.domain.model.Pasaporte;
import com.uce.edu.domain.model.Persona;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private PersonaService personaService;

    @Inject
    private PasaporteService pasaporteService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {
        System.out.println("[Main] Funciono");
        System.out.println("----------------------------------------------------------");
      
        Persona p2 = new Persona();
        p2.setNombre("Ernesto");
        p2.setCedula("1234567891");
        this.personaService.insertar(p2);

        Pasaporte pst = new Pasaporte();
        pst.setFechaEmision(LocalDate.now());
        pst.setNumero("123456");
        pst.setPersona(p2);
        this.pasaporteService.insertar(pst);

        Pasaporte pst2 = this.pasaporteService.buscarPorId(1);
        System.out.println(pst2.getNumero());
        System.out.println(pst2.getFechaEmision());

        return 0;

    }
}
