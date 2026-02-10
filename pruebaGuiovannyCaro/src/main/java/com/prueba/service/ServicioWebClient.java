package com.prueba.service;

import com.prueba.dao.ClientDao;
import com.prueba.model.Client;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("prueba/client")
public class ServicioWebClient {

    public  final Log log = LogFactory.getLog(this.getClass());

@CrossOrigin(origins = {"http://localhost:4200"})
    @GetMapping(value = "ListClient")

public List<Client> ListarClient() throws Exception {
    ClientDao servicioClient = new ClientDao();
    return servicioClient.devolverListaClient();
}

}
