package dio.gustavo.padroes_projeto_spring.service;

import dio.gustavo.padroes_projeto_spring.model.Cliente;
import feign.Client;

public interface ClienteService {
    Iterable<Cliente> buscarTodos();

    Cliente buscarPorId(Long id);

    Cliente inserir(Cliente cliente);

    Cliente atualizar(Long id, Cliente cliente);

    void deletar(Long id);
}
