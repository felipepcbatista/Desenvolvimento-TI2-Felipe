### 3.3.5 Processo 5 – Relatórios Gerais e Financeiros

Oportunidades de melhorias:

# Oportunidades de Automação no Processo BPMN

1. **Automatizar a consolidação de dados de vendas, reservas e aluguéis**  
   - Cria uma fonte de dados única e confiável, eliminando a necessidade de buscar informações em várias planilhas ou sistemas manualmente.  

2. **Reduzir tempo gasto em relatórios manuais**  
   - Sequência automatizada: `Aplicar Filtros -> Analisar Pré-visualização -> Exportar para PDF`.  
   - Substitui horas de trabalho manual de copiar e colar dados, formatar relatórios e fazer cálculos.

3. **Permitir filtro de dados com informações do banco de dados**  
   - Filtragem rápida e confiável para análises detalhadas.

4. **Permitir exportação de relatórios em múltiplos formatos**  
   - PDF, Excel.
   - Um caminho do fluxo levaria a uma **Tarefa de Script: Exportar para PDF**.

5. **Oferecer indicadores de desempenho em tempo real**  
   - Disponibiliza filtros avançados para análise detalhada (cliente, período, serviço)

Em seguida, apresente o modelo do processo 5, descrito no padrão BPMN._

![Exemplo de um Modelo BPMN do PROCESSO 5](images/Processo5.png)



#### Detalhamento das atividades

- **Área de texto** → `String` (texto de múltiplas linhas)  
  Exemplo: "Informações de acordo com o filtro feito pelo usuário no relatório"

- **Caixa de texto** → `String` (texto de uma linha)  
  Exemplo: "Nome do usuário responsável pela geração do relatório"

- **Número** → `double` ou `int` (dependendo da necessidade)  
  Exemplo: Preço dos produtos (`double`), Quantidade de vendas (`int`)

- **Data** → `LocalDate` (formato dd-MM-aaaa)  
  Exemplo: `13-09-2025`

- **Hora** → `LocalTime` (formato hh:mm:ss)  
  Exemplo: `15:45:20`

- **Data e Hora** → `LocalDateTime` (formato dd-MM-aaaa, hh:mm:ss)  
  Exemplo: `11-09-2025, 15:45:20`

- **Imagem** → `byte[]` ou `File` (dependendo do uso)  
  Exemplo: gráfico em PNG ou JPG

- **Seleção única** → `enum` ou `String` (valores exclusivos)  
  Exemplo: Tipo de relatório (Financeiro, Geral, Estoque)

- **Seleção múltipla** → `List<String>` ou `Set<String>`  
  Exemplo: Filtros aplicáveis (Clientes, Produtos, Serviços, etc.)

- **Arquivo** → `File` (upload de documento, ex.: PDF)  

- **Link** → `String` (URL)  
  Exemplo: `"https://pesgueepague.com"`

- **Tabela** → `List<Map<String,Object>>` ou matriz (`Object[][]`)  
  Exemplo: tabela com itens separados por categoria

# #### Detalhamento das atividades

---

## Nome da atividade 1 – Inserir Período de Análise  

| **Campo**       | **Tipo**         | **Restrições** | **Valor default** |
| ---             | ---              | ---            | ---               |
| Data inicial    | Data             | Obrigatório    | 11-09-2025        |
| Data final      | Data             | Obrigatório, ≥ Data inicial | 30-09-2025 |

| **Comandos**         | **Destino**       | **Tipo**  |
| ---                  | ---               | ---       |
| avançar              | Atividade 2       | default   |
| cancelar             | Fim do Processo   | cancel    |

---

## Nome da atividade 2 – Selecionar Filtros  

| **Campo**                  | **Tipo**            | **Restrições** | **Valor default** |
| ---                        | ---                 | ---            | ---               |
| Itens (Produtos/Serviços)  | Seleção múltipla    | Opcional       | vazio             |
| Categoria                  | Seleção única       | Opcional       | “Todos”           |

| **Comandos**         | **Destino**       | **Tipo**  |
| ---                  | ---               | ---       |
| aplicar              | Atividade 3       | default   |
| redefinir            | Atividade 2       | cancel    |

---

## Nome da atividade 3 – Aplicar Filtros  

| **Campo**              | **Tipo**         | **Restrições** | **Valor default** |
| ---                    | ---              | ---            | ---               |
| Filtros aplicados      | Área de texto    | Automático     | vazio             |
| Data e hora da execução| Data e Hora      | Automático     | (gerado pelo sistema) |

| **Comandos**         | **Destino**       | **Tipo**  |
| ---                  | ---               | ---       |
| avançar              | Emitir Documento     | default   |

---

## Nome da atividade 4 – Emitir Documento  

| **Campo**               | **Tipo**         | **Restrições** | **Valor default** |
| ---                     | ---              | ---            | ---               |
| Tipo de saída           | Seleção única    | Documento | PDF |

| **Comandos**         | **Destino**            | **Tipo**  |
| ---                  | ---                   | ---       |
| confirmar            | Atividade 5           | default   |
| voltar               | Selecionar Filtros           | cancel    |

---

## Nome da atividade 5 – Gerar Relatório Final  

| **Campo**               | **Tipo**         | **Restrições** | **Valor default** |
| ---                     | ---              | ---            | ---               |
| Visualização preliminar | Imagem           | Automático     | preview.png       |
| Tabela de resultados    | Tabela           | Automático     | tabela vazia      |
| Arquivo gerado          | Arquivo          | PDF            | relatorio.pdf     |
| Link de acesso          | Link             | Interno        | https://pesgueepague/relatorio |

| **Comandos**         | **Destino**       | **Tipo**  |
| ---                  | ---               | ---       |
| finalizar            | Fim do Processo   | default   |


| **Comandos**         |  **Destino**                   | **Tipo**          |
| ---                  | ---                            | ---               |
| concluir             | Fim do Processo 5             | default           |
| gerar novo           | Inserir Período de Análise                   | cancel            |
