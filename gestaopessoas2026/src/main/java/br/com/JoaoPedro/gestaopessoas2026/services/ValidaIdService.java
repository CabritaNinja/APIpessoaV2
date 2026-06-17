package br.com.JoaoPedro.gestaopessoas2026.services;
import org.springframework.stereotype.Service;

@Service
public class ValidaIdService {
public boolean validaId(String id) {
if (id == null || id.trim().isEmpty()) {

return false; } // Verifica se o ID é nulo ou vazio

    id = id.trim(); //

    if (!id.matches("\\d+")) {

    return false; }

    return (convertToLong(id) >= 1);
    }

    public Long convertToLong(String num) {
    return Long.parseLong(num);
}
}