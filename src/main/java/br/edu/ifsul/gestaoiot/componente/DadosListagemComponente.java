package br.edu.ifsul.gestaoiot.componente;

public record DadosListagemComponente(
 Integer id,
 String nome,
 String tipo,
 String fabricante,
 String modelo,
 Integer quantidadeEstoque
) {
 public DadosListagemComponente(Componente c) {
  this(c.getId(), c.getNome(), c.getTipo(), c.getFabricante(), c.getModelo(), c.getQuantidadeEstoque());
 }
}
