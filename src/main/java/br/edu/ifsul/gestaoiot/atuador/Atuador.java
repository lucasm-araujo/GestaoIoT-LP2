package br.edu.ifsul.gestaoiot.atuador;

import jakarta.persistence.*;
import lombok.*;

@Getter @Setter @AllArgsConstructor @NoArgsConstructor @ToString
@Entity @Table(name="Atuador")
public class Atuador {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
 @Column(name="idAtuador")
 private Integer id;
 @Column(name="nome", nullable=false, length=100)
 private String nome;
 @Column(name="tipo_atuador", nullable=false, length=45)
 private String tipoAtuador;
 @Column(name="fabricante", nullable=false, length=100)
 private String fabricante;
 @Column(name="estado_atual", nullable=false, length=45)
 private String estadoAtual;
 @Column(name="quantidade_estoque", nullable=false)
 private Integer quantidadeEstoque;
 @Column(nullable=false)
 private Boolean ativo;

 public Atuador(DadosCadastroAtuador dados) {
  this.nome = dados.nome();
  this.tipoAtuador = dados.tipoAtuador();
  this.fabricante = dados.fabricante();
  this.estadoAtual = dados.estadoAtual();
  this.quantidadeEstoque = dados.quantidadeEstoque();
  this.ativo = true;
 }

 public void atualiza(DadosAlteraAtuador dados) {
  if (dados.nome() != null) this.nome = dados.nome();
  if (dados.tipoAtuador() != null) this.tipoAtuador = dados.tipoAtuador();
  if (dados.fabricante() != null) this.fabricante = dados.fabricante();
  if (dados.estadoAtual() != null) this.estadoAtual = dados.estadoAtual();
  if (dados.quantidadeEstoque() != null) this.quantidadeEstoque = dados.quantidadeEstoque();
 }

 public void remover() { this.ativo = false; }
}
