package br.edu.ifsul.gestaoiot.componente;

import jakarta.validation.constraints.*;

public record DadosCadastroComponente(
 @NotBlank @Size(max=100) String nome,
 @NotBlank @Size(max=100) String tipo,
 @NotBlank @Size(max=100) String fabricante,
 @NotBlank @Size(max=100) String modelo,
 @NotNull @PositiveOrZero Integer quantidadeEstoque
) {}
