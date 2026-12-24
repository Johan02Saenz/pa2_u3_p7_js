package com.uce.edu;

import java.time.LocalDate;

import com.uce.edu.application.ClienteService;
import com.uce.edu.application.PedidoService;
import com.uce.edu.domain.model.Cliente;
import com.uce.edu.domain.model.Pedido;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private PedidoService pedidoService;

    @Inject
    private ClienteService clienteService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {
        System.out.println("[Main] Funciono");
        System.out.println("----------------------------------------------------------");

        Cliente clt = new Cliente();
        clt.setCedula("1234567890");
        clt.setNombre("Johan");
        this.clienteService.insertar(clt);

        for (int i = 0; i < 3; i++) {
            Pedido p = new Pedido();
            p.setNumero("1234"+i);
            p.setFecha(LocalDate.now());
            p.setCliente(clt);
            this.pedidoService.insertar(p);
        }

        return 0;

    }
}
