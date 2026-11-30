# GestãoIoT — LP II
API REST adaptada da Agenda de sala (Java 17, Spring Boot 4.1.2, MySQL, Lombok, JPA).
## Executar
1. Crie o banco `gestao_iot_lp2` no MySQL (`CREATE DATABASE gestao_iot_lp2;`).
2. Configure DB_USER e DB_PASSWORD ou altere application.properties localmente. Não publique senhas.
3. Importe como Existing Maven Project no Eclipse e execute GestaoIotApplication (ou `mvnw.cmd spring-boot:run`).
4. Hibernate cria as tabelas. Se desejar testar relacionamentos, execute os INSERTs de sql/banco.sql depois de iniciar.
5. Importe insomnia/GestaoIoT.json. Cadastre, liste, confira os IDs e ajuste as variáveis do ambiente antes de alterar/remover. Os exemplos de cadastro não exigem referências; acrescente idFabricante e idUnidadeMedida (sensor) com IDs existentes para testá-las.
## Escopo
CRUDs Sensor, Atuador e Componente; Fabricante e UnidadeMedida são entidades auxiliares sem CRUD. Sensor e Atuador usam exclusão lógica como na Agenda; Componente usa exclusão física porque o DER original não contém ativo. PUT parcial, valores nulos não modificam campos nem removem relacionamentos. GET paginado. As operações de escrita retornam 200 no padrão da Agenda. Banco separado para não alterar o projeto original.
## Validação
Nome e tipo obrigatórios, estoque obrigatório e não negativo, tamanhos máximos, IDs positivos, referências existentes e faixa mínima/máxima coerente. Teste também ID inexistente e atualização parcial.
## Diagramas
Arquivos Mermaid em diagramas/ (renderizados pelo GitHub). DER representa o recorte de cinco tabelas, não o sistema completo. UML de domínio.
## Status
Código gerado a partir dos arquivos fornecidos, ainda não compilado nem testado contra MySQL ou Insomnia. Verifique a resolução das dependências Maven da versão usada em sala.

