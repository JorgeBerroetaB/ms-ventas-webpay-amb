package cl.duoc.app.services; // Asegúrate que el package sea el correcto

import cl.duoc.app.model.dto.InitTransaction;
import cl.duoc.app.model.dto.InitTransactionResponse;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class WebPayService {

    public InitTransactionResponse iniciarTransaccion(InitTransaction initTransaction) {
        // 1. Log para ver en consola que llegamos aquí
        System.out.println("AMB: Iniciando transacción para monto: " + initTransaction.getAmount());

        // 2. Crear una respuesta simulada (MOCK)
        InitTransactionResponse response = new InitTransactionResponse();

        // Generamos un token falso aleatorio
        String tokenFalso = UUID.randomUUID().toString();

        response.setToken("TOKEN-SIMULADO-" + tokenFalso);
        response.setUrl("http://localhost:8080/bff/retorno-webpay"); // URL de ejemplo

        // 3. Devolver la respuesta
        return response;
    }
}