package br.edu.ifsul.gestaoiot.componente;

import jakarta.validation.constraints.*;

public record DadosAlteraComponente(
 @NotNull @Positive Integer id,
 @Pattern(regexp=".*\\S.*") @Size(max=100) String nome,
 @Pattern(regexp=".*\\S.*") @Size(max=100) String tipo,
 @Pattern(regexp=".*\\S.*") @Size(max=100) String fabricante,
 @Pattern(regexp=".*\\S.*") @Size(max=100) String modelo,
 @PositiveOrZero Integer quantidadeEstoque
) {}
