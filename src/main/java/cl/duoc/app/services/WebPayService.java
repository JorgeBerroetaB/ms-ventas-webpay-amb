package cl.duoc.app.services;

import cl.duoc.app.clients.IWebPayFeignClient;
import cl.duoc.app.model.dto.InitTransaction;
import cl.duoc.app.model.dto.InitTransactionResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *  Para las clases de tipo servicio, debemos agregar la anotación @Service
 */
@Service
public class WebPayService {

    //El autowired, nos sirve para poder instanciar alguna clase en particular, en este caso, nos permite el poder llamar a la interfaz IWebPayFeignClient
    @Autowired
    IWebPayFeignClient iWebPayFeignClient;

    public InitTransactionResponse iniciarTransaccion(InitTransaction initTransaction){

        /** Estos valores apiKeyId y apiKeySecret, son requeridos por la api de webpay y sus valores (en el entorno de desarrollo)
         * Estan indicados en la pagina oficial: https://www.transbankdevelopers.cl/referencia/webpay
         */
        String apiKeyId     = "597055555532";
        String apiKeySecret = "579B532A7440BB0C9079DED94D31EA1615BACEB56610332264630D42D0A36B1C";

        //Llamamos al método y obtenemos el resultado.
        InitTransactionResponse resultado = iWebPayFeignClient.initTransaction(apiKeyId, apiKeySecret, initTransaction);
        return resultado;
    }

}