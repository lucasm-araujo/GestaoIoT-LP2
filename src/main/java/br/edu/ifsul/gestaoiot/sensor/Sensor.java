package br.edu.ifsul.gestaoiot.sensor;

import jakarta.persistence.*;
import lombok.*;

@Getter @Setter @AllArgsConstructor @NoArgsConstructor @ToString
@Entity @Table(name="Sensor")
public class Sensor {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
 @Column(name="idSensor")
 private Integer id;
 @Column(name="nome", nullable=false, length=100)
 private String nome;
 @Column(name="tipo_sensor", nullable=false, length=100)
 private String tipoSensor;
 @Column(name="fabricante", nullable=false, length=100)
 private String fabricante;
 @Column(name="unidade_medida", nullable=false, length=45)
 private String unidadeMedida;
 @Column(name="quantidade_estoque", nullable=false)
 private Integer quantidadeEstoque;
 @Column(nullable=false)
 private Boolean ativo;

 public Sensor(DadosCadastroSensor dados) {
  this.nome = dados.nome();
  this.tipoSensor = dados.tipoSensor();
  this.fabricante = dados.fabricante();
  this.unidadeMedida = dados.unidadeMedida();
  this.quantidadeEstoque = dados.quantidadeEstoque();
  this.ativo = true;
 }

 public void atualiza(DadosAlteraSensor dados) {
  if (dados.nome() != null) this.nome = dados.nome();
  if (dados.tipoSensor() != null) this.tipoSensor = dados.tipoSensor();
  if (dados.fabricante() != null) this.fabricante = dados.fabricante();
  if (dados.unidadeMedida() != null) this.unidadeMedida = dados.unidadeMedida();
  if (dados.quantidadeEstoque() != null) this.quantidadeEstoque = dados.quantidadeEstoque();
 }

 public void remover() { this.ativo = false; }
}
