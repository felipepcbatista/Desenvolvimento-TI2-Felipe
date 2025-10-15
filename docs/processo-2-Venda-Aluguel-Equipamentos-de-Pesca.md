### 3.3.2 Processo 2 – Venda e Aluguel de Equipamentos de Pesca

## Oportunidades de Melhoria

- **Aumentar receita** com **venda e aluguel de equipamentos de pesca**, adicionando ao processo a opção de alugar itens além de comprar.

- **Melhorar experiência do cliente** com um **sistema integrado de reservas e pagamentos online**, eliminando etapas manuais e filas no local.

- **Reduzir erros humanos** ao **automatizar a gestão de estoque**, garantindo atualização automática de disponibilidade em tempo real.

- **Automatizar notificações** para clientes sobre status de reserva, confirmações de pagamento e prazos de devolução, via SMS, e-mail ou aplicativo.

- **Integrar o processo a um CRM**, possibilitando melhor acompanhamento do histórico do cliente, preferências e fidelização.

- **Fornecer relatórios gerenciais detalhados** sobre vendas, aluguéis e utilização de equipamentos, apoiando a tomada de decisões estratégicas.


![Exemplo de um Modelo BPMN do PROCESSO 2](images/Processo2.png "Modelo BPMN do Processo 2.")


####Detalhamento das atividades

_Descreva aqui cada uma das propriedades das atividades do processo 2. 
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

**Login**

| **Campo**       | **Tipo**         | **Restrições** | **Valor default** |
| ---             | ---              | ---            | ---               |
| Email           | Caixa de Texto   | e-mail válido  |                   |
| senha           | Caixa de Texto   | mínimo de 8 caracteres |           |

| **Comandos**         |  **Destino**                   | **Tipo** |
| ---                  | ---                            | ---               |
| Entrar               | Acessar página de produtos     | (default)         |
| Registrar            | Registro                       | (cancelar)        |


**Registro**

| **Campo**        | **Tipo**           | **Restrições**         |**Valor default** |
| ------------- | -------------- | ----------------------------- | -------------    |
| nome completo | Caixa de Texto | obrigatório                   | —                |
| email         | Caixa de Texto | formato válido e não repetido | —                |
| senha         | Caixa de Texto | mínimo de 8 caracteres        | —                |
| telefone      | Caixa de Texto | formato (xx) xxxxx-xxxx       | —                |

| **Comandos** |  **Destino**               | **Tipo**  |
| ---------    | -------------------------- | -------   |
| cadastrar    | Acessar página de produtos | default   |
| cancelar     | Início                     | cancel    |


**Acessar página de produtos**

| **Campo**        | **Tipo**           | **Restrições**         |**Valor default** |
| ------------     | ----               | ----------             | ------------- |
| url produtos     | Link               | —                      | /produtos     |

| **Comandos** |  **Destino**               | **Tipo**  |
| ---------    | ---------------------      | -------   |
| ver lista    | Ver lista de produtos      | default   |


**Ver lista de produtos**

| Campo             | Tipo   | Restrições                          | Valor default |
| ----------------- | ------ | ----------------------------------- | ------------- |
| lista de produtos | Tabela | gerada automaticamente pelo estoque | —             |

| Comandos          | Destino           | Tipo    |
| ----------------- | ----------------- | ------- |
| solicitar compra  | Solicitar compra  | default |
| solicitar reserva | Solicitar reserva | default |


**Solicitar compra**

| Campo      | Tipo          | Restrições                        | Valor default |
| ---------- | ------------- | --------------------------------- | ------------- |
| produto    | Seleção única | escolher apenas 1 item disponível | —             |
| quantidade | Número        | ≥1, ≤estoque disponível           | 1             |

| **Comandos**      |  **Destino**               | **Tipo**  |
| ----------------- | -----------------          | ------- |
| continuar         | Verificar estoque          | default |
| cancelar          | Ver lista de produtos      | cancel  |


**Solicitar reserva**

| Campo              | Tipo          | Restrições                                     | Valor default |
| ------------------ | ------------- | ---------------------------------------------- | ------------- |
| produto            | Seleção única | escolher apenas 1 item disponível para aluguel | —             |
| período de reserva | Data e Hora   | início e término válidos                       | —             |

| **Comandos**      |  **Destino**               | **Tipo**  |
| ---------         | ---------------------      | ------- |
| continuar         | Verificar estoque          | default |
| cancelar          | Ver lista de produtos      | cancel  |


**Verificar estoque**

| **Campo**           | **Tipo**           | **Restrições**            |**Valor default** |
| ------------------- | --------------     | ------------------------- | ------------- |
| produto selecionado | Caixa de Texto     | obrigatório               | —             |
| disponibilidade     | Seleção única      | disponível / indisponível | —             |

| **Comandos**      |  **Destino**               | **Tipo**  |
| ----------------- | -------------------------- | ------- |
| confirmar item    | Confirmar item para compra | default |
| confirmar reserva | Confirmar reserva          | default |


**Confirmar item para compra**

| **Campo**       | **Tipo**           | **Restrições**                | **Valor default** |
| -----------     | --------------     | -------------------------     | ------------- |
| produto         | Caixa de Texto     | obrigatório                   | —             |
| quantidade      | Número             | ≥1, ≤estoque                  | —             |
| valor total     | Número             | calculado automaticamente     | —             |

| Comandos | Destino               | Tipo    |
| -------- | --------------------- | ------- |
| pagar    | Pagar no local        | default |
| cancelar | Ver lista de produtos | cancel  |


**Confirmar reserva**
| Campo       | Tipo           | Restrições                | Valor default |
| ----------- | -------------- | ------------------------- | ------------- |
| produto     | Caixa de Texto | obrigatório               | —             |
| período     | Data e Hora    | início e fim válidos      | —             |
| valor total | Número         | calculado automaticamente | —             |

| Comandos | Destino               | Tipo    |
| -------- | --------------------- | ------- |
| pagar    | Pagar no local        | default |
| cancelar | Ver lista de produtos | cancel  |


**Pagar no local**
| Campo              | Tipo          | Restrições            | Valor default |
| ------------------ | ------------- | --------------------- | ------------- |
| forma de pagamento | Seleção única | dinheiro, cartão, pix | —             |
| valor pago         | Número        | ≥ valor total         | —             |
| Comandos            | Destino         | Tipo    |
| ------------------- | --------------- | ------- |
| confirmar pagamento | Retirar produto | default |


**Retirar produto**
| Campo                | Tipo           | Restrições  | Valor default          |
| -------------------- | -------------- | ----------- | ---------------------- |
| código do pedido     | Caixa de Texto | obrigatório | gerado automaticamente |
| documento do cliente | Arquivo        | RG ou CPF   | —                      |

| Comandos  | Destino         | Tipo    |
| --------- | --------------- | ------- |
| finalizar | Fim do processo | default |

**Fim do processo**
