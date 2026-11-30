package br.edu.ifsul.gestaoiot.sensor;

import jakarta.validation.constraints.*;

public record DadosCadastroSensor(
 @NotBlank @Size(max=100) String nome,
 @NotBlank @Size(max=100) String tipoSensor,
 @NotBlank @Size(max=100) String fabricante,
 @NotBlank @Size(max=45) String unidadeMedida,
 @NotNull @PositiveOrZero Integer quantidadeEstoque
) {}
