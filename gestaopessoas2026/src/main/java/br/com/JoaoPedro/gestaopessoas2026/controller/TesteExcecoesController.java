package br.com.JoaoPedro.gestaopessoas2026.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.JoaoPedro.gestaopessoas2026.exceptions.RequisicaoInvalidaException;
import br.com.JoaoPedro.gestaopessoas2026.exceptions.AcessoNaoAutorizadoException;

@RestController
@RequestMapping("/teste")
public class TesteExcecoesController {

    @RequestMapping("/int/{v1}")
    public char InternalServerError(@PathVariable(value = "v1") char v1) throws Exception {
        if (v1 == 'e') {
            throw new Exception("Erro Interno Simulado (500)");
        }
        return v1;
    }

    @RequestMapping("/bad/{v1}")
    public char BadRequest(@PathVariable(value = "v1") char v1) {
        if (v1 == 'b') {
            throw new RequisicaoInvalidaException("Requisição Inválida (400)");
        }
        return v1;
    }

    @RequestMapping("/nao/{v1}")
    public char Unauthorized(@PathVariable(value = "v1") char v1) {
        if (v1 == 'n') {
            throw new AcessoNaoAutorizadoException("Acesso Não Autorizado (401)");
        }
        return v1;
    }
}