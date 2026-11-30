package br.edu.ifsul.gestaoiot.sensor;

public record DadosListagemSensor(
 Integer id,
 String nome,
 String tipoSensor,
 String fabricante,
 String unidadeMedida,
 Integer quantidadeEstoque,
 Boolean ativo
) {
 public DadosListagemSensor(Sensor c) {
  this(c.getId(), c.getNome(), c.getTipoSensor(), c.getFabricante(), c.getUnidadeMedida(), c.getQuantidadeEstoque(), c.getAtivo());
 }
}
