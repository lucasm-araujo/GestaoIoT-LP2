package br.edu.ifsul.gestaoiot.atuador;

import jakarta.validation.constraints.*;

public record DadosAlteraAtuador(
 @NotNull @Positive Integer id,
 @Pattern(regexp=".*\\S.*") @Size(max=100) String nome,
 @Pattern(regexp=".*\\S.*") @Size(max=45) String tipoAtuador,
 @Pattern(regexp=".*\\S.*") @Size(max=100) String fabricante,
 @Pattern(regexp=".*\\S.*") @Size(max=45) String estadoAtual,
 @PositiveOrZero Integer quantidadeEstoque
) {}
