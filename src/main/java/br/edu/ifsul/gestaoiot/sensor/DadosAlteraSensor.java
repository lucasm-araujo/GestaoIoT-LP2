package br.edu.ifsul.gestaoiot.sensor;

import jakarta.validation.constraints.*;

public record DadosAlteraSensor(
 @NotNull @Positive Integer id,
 @Pattern(regexp=".*\\S.*") @Size(max=100) String nome,
 @Pattern(regexp=".*\\S.*") @Size(max=100) String tipoSensor,
 @Pattern(regexp=".*\\S.*") @Size(max=100) String fabricante,
 @Pattern(regexp=".*\\S.*") @Size(max=45) String unidadeMedida,
 @PositiveOrZero Integer quantidadeEstoque
) {}
