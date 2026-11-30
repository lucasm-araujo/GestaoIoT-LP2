package br.edu.ifsul.gestaoiot.atuador;

import jakarta.validation.constraints.*;

public record DadosCadastroAtuador(
 @NotBlank @Size(max=100) String nome,
 @NotBlank @Size(max=45) String tipoAtuador,
 @NotBlank @Size(max=100) String fabricante,
 @NotBlank @Size(max=45) String estadoAtual,
 @NotNull @PositiveOrZero Integer quantidadeEstoque
) {}
