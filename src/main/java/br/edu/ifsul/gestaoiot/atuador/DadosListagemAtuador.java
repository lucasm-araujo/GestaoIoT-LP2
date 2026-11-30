package br.edu.ifsul.gestaoiot.atuador;

public record DadosListagemAtuador(
 Integer id,
 String nome,
 String tipoAtuador,
 String fabricante,
 String estadoAtual,
 Integer quantidadeEstoque,
 Boolean ativo
) {
 public DadosListagemAtuador(Atuador c) {
  this(c.getId(), c.getNome(), c.getTipoAtuador(), c.getFabricante(), c.getEstadoAtual(), c.getQuantidadeEstoque(), c.getAtivo());
 }
}
