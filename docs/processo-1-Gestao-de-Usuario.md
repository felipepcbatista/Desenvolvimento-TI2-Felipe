### 3.3.1 Processo 1 – Gestão de Clientes/Usuários

# Oportunidades de melhoria
  A análise do processo de Gestão de Clientes/Usuários revelou diversas oportunidades de melhoria que, quando implementadas, podem transformar a operação do pesque e pague. O cenário atual, caracterizado por práticas manuais e informais, com o cadastro e o acompanhamento das atividades dos clientes sendo realizados em anotações e planilhas avulsas, gera fragilidades como a dificuldade de análise e tomada de decisão.

  A solução proposta, por meio de um sistema de gestão integrado, irá mitigar os problemas desse processo. O sistema permitirá a criação de um cadastro digital e centralizado, que registrará automaticamente o histórico completo de cada cliente em um único lugar, eliminando a dependência de anotações manuais e planilhas isoladas. Isso possibilitará a análise de dados e a geração de relatórios de forma automatizada, garantindo maior organização, confiabilidade e redução de erros.

![Exemplo de um Modelo BPMN do PROCESSO 1](images/Processo1.png "Modelo BPMN do Processo 1.")

#### Detalhamento das atividades

_Descreva aqui cada uma das propriedades das atividades do processo 1. 
Devem estar relacionadas com o modelo de processo apresentado anteriormente._

_Os tipos de dados a serem utilizados são:_

_* **Área de texto** - campo texto de múltiplas linhas_

_* **Caixa de texto** - campo texto de uma linha_

_* **Número** - campo numérico_

_* **Data** - campo do tipo data (dd-mm-aaaa)_

_* **Hora** - campo do tipo hora (hh:mm:ss)_

_* **Data e Hora** - campo do tipo data e hora (dd-mm-aaaa, hh:mm:ss)_

_* **Imagem** - campo contendo uma imagem_

_* **Seleção única** - campo com várias opções de valores que são mutuamente exclusivas (tradicional radio button ou combobox)_

_* **Seleção múltipla** - campo com várias opções que podem ser selecionadas mutuamente (tradicional checkbox ou listbox)_

_* **Arquivo** - campo de upload de documento_

_* **Link** - campo que armazena uma URL_

_* **Tabela** - campo formado por uma matriz de valores_


**Atividade 1: Acessar Sistema**

| **Campo**       | **Tipo**         | **Restrições** | **Valor default** |
| ---             | ---              | ---            | ---               |
| Login           | Caixa de Texto   | formato de e-mail |                |
| Senha           | Caixa de Texto   | mínimo de 8 caracteres |           |

| **Comandos**         |  **Destino**                   | **Tipo** |
| ---                  | ---                            | ---               |
| entrar               | Fim do Processo 1              | default           |
| cadastrar            | Início do proceso de cadastro  |                   |


**Atividade 2: Buscar eventos disponíveis**

| **Campo**       | **Tipo**         | **Restrições** | **Valor default** |
| ---             | ---              | ---            | ---               |
| Nome do Evento  | Caixa de texto   | Não obrigatório|                   |
| Data	          | Data	           | Formato dd/mm/aaaa|	Data atual    |
| Categoria	      | Seleção única	   | Obrigatório	  |Pesca Esportiva    |

| **Comandos**         |  **Destino**                   | **Tipo**          |
| ---                  | ---                            | ---               |
| Buscar	             | Fazer listagem de eventos por categoria|	Usuário   |
| Ver detalhes         | Mostrar os detalhes do evento selecionado|	Usuário |


**Atividade 3: Realizar Inscrição/Reserva**

| **Campo**       | **Tipo**         | **Restrições** | **Valor default** |
| ---             | ---              | ---            | ---               |
| Nome Completo   | Número           | Apenas 11 dígitos|                 |
| CPF 	          | Data	           | Formato dd/mm/aaaa|                |
| E-mail  	      | Caixa de texto   | Formato de e-mail |                |
| Evento selecionado| Seleção única  | Obrigatório       |                |
| Data e hora da reserva| Data e hora| Data e hora válidas dentro da disponibilidade do evento|   |
| Número de participantes| Número    | Máximo de 20 pessoas|   1          |
| Forma de pagamento| Seleção única  | Obrigatório    |  Cartão de crédito|


| **Comandos**         |  **Destino**                   | **Tipo**          |
| ---                  | ---                            | ---               |
| Confirmar            | Fazer aluguel de equipamentos de pesca| Usuário    |
| Cancelar             | Sair                           | Usuário           |


**Atividade 4: Fazer o aluguel de equipamentos de pesca**

| **Campo**       | **Tipo**         | **Restrições** | **Valor default** |
| ---             | ---              | ---            | ---               |
| Itens alugados  | Tabela           | Obrigatório    |                   |
| Data da retirada| Data e hora	     | Não pode ser anterior à data atual| Data e hora atual|
| Data de devolução| Data e hora     | Deve ser posterior à data de retirada|               |
| Termos de acordo| Área de texto    | Aceite obrigatório|                |
| Comprovante de pagamento| Arquivo  |Somente arquivos PDF ou JPG|        |


| **Comandos**         |  **Destino**                   | **Tipo**          |
| ---                  | ---                            | ---               |
| Confirmar Aluguel    | Fim                            | Usuário           |
| Cancelar Aluguel     | Sair                           | Usuário           |


**Atividade 5: Editar/Excluir Cliente**

| **Campo**       | **Tipo**         | **Restrições** | **Valor default** |
| ---             | ---              | ---            | ---               |
| ID do cliente   | Número           | Valor numérico único|              |
| Nome do cliente | Caixa de texto   | Mínimo 5 caracteres |              |
| E-mail          | Caixa de texto   | Formato de e-mail   |              |
| Status da conta | Seleção única    | Obrigatório         | Ativa        |


| **Comandos**         |  **Destino**                   | **Tipo**          |
| ---                  | ---                            | ---               |
| Salvar alterações    | Gerar relatórios               | Usuário           |
| Excluir clinete      | Gerar relatórios               | Usuário           |
| Cancelar             | Gerar relatórios               | Usuário           |


**Atividade 6: Gerar Relatórios Gerenciais**

| **Campo**       | **Tipo**         | **Restrições** | **Valor default** |
| ---             | ---              | ---            | ---               |
| Período de análise| Seleção única  | Obrigatório    |                   |
| Data de início  | Data             | Obrigatório    | Data do primeiro dia do mês|
| Data de fim     | Data             | Obrigatório    | Data de hoje      |
| Tipo de relatório| Seleção múltipla| Obrigatório   | Relatório de vendas|


| **Comandos**         |  **Destino**                   | **Tipo**          |
| ---                  | ---                            | ---               |
| Gerar relatórios     | Acompanhar reservas e aluguéis | Usuário           |
| Cancelar             | Acompanhar reservas e aluguéis | Usuário           |



**Atividade 7: Acompanhar reservas e aluguéis**

| **Campo**       | **Tipo**         | **Restrições** | **Valor default** |
| ---             | ---              | ---            | ---               |
| Status de reserva| Seleção múltipla| Obrigatório    | Em andamento      |
| Período de visualização| Seleção única| Obrigatório | Últimos 7 dias    |


| **Comandos**         |  **Destino**                   | **Tipo**          |
| ---                  | ---                            | ---               |
| Voltar ao menu       | Início                         | Usuário           |
| FInalizar            | Fim                            | Usuário           |

