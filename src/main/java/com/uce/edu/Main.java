package com.uce.edu;

import java.time.LocalDate;

import com.uce.edu.application.ArchivoService;
import com.uce.edu.application.HashService;
import com.uce.edu.domain.model.Archivo;
import com.uce.edu.domain.model.Hash;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private ArchivoService archivoService;

    @Inject
    private HashService hashService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {
        System.out.println("[Main] Funciono");
        System.out.println("----------------------------------------------------------");

        Archivo arch = new Archivo();
        arch.setNombre("Logs.txt");
        arch.setFechaCreacion(LocalDate.now());
        arch.setTamanioMB(505.0);
        this.archivoService.insertar(arch);

        Hash hs = new Hash();
        hs.setAlgoritmo("SHA256");
        hs.setCodigo(Integer.toString(arch.hashCode()));
        hs.setArchivo(arch);
        this.hashService.insertar(hs);
        return 0;
    }

}
