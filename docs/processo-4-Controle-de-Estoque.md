### 3.3.4 Processo 4 – CONTROLE DE ESTOQUE

![Exemplo de um Modelo BPMN do PROCESSO 4](images/Processo4.png "Modelo BPMN do Processo 4.")


#### Detalhamento das atividades

## 1. Cadastrar Produto
| Campo             | Tipo           | Restrições                        | Valor default |
|-------------------|---------------|-----------------------------------|---------------|
| nome_produto      | Caixa de texto | obrigatório, mínimo 3 caracteres  | — |
| código_produto    | Número        | único, maior que 0                | — |
| descrição         | Área de texto | opcional                          | — |
| categoria         | Seleção única | lista de categorias pré-cadastradas| — |
| preço_unitário    | Número        | maior que 0                       | 0,00 |
| quantidade_inicial| Número        | maior ou igual a 0                | 0 |
| imagem_produto    | Imagem        | formatos .jpg, .png               | — |

**Comandos**
| Nome      | Destino          | Tipo   |
|-----------|-----------------|--------|
| salvar    | Fim do cadastro | default |
| cancelar  | Fim do processo | cancel |

---

## 2. Atualizar Estoque de Produto
| Campo              | Tipo         | Restrições                        | Valor default |
|--------------------|-------------|-----------------------------------|---------------|
| código_produto     | Número      | obrigatório, deve existir         | — |
| quantidade_atual   | Número      | >= 0                              | — |
| nova_quantidade    | Número      | >= 0                              | — |
| data_atualização   | Data e Hora | automático                        | data/hora atual |

**Comandos**
| Nome       | Destino          | Tipo   |
|------------|-----------------|--------|
| atualizar  | Fim do processo | default |
| cancelar   | Fim do processo | cancel |

---

## 3. Remover Produto
| Campo            | Tipo         | Restrições            | Valor default |
|------------------|-------------|-----------------------|---------------|
| código_produto   | Número      | obrigatório, existente| — |
| motivo_remoção   | Área de texto | opcional             | — |

**Comandos**
| Nome       | Destino          | Tipo   |
|------------|-----------------|--------|
| remover    | Fim do processo | default |
| cancelar   | Fim do processo | cancel |

---

## 4. Listar/Filtrar Produtos em Estoque
| Campo                   | Tipo          | Restrições              | Valor default |
|-------------------------|--------------|-------------------------|---------------|
| filtro_categoria        | Seleção única | opcional                | — |
| filtro_nome             | Caixa de texto| opcional                | — |
| filtro_preço            | Número        | opcional, >= 0          | — |
| filtro_disponibilidade  | Seleção única | (em estoque / sem estoque) | em estoque |

**Comandos**
| Nome       | Destino           | Tipo   |
|------------|------------------|--------|
| pesquisar  | Listar resultados | default |
| voltar     | Fim do processo  | cancel |

---

## 5. Receber Aviso de Estoque Baixo
| Campo              | Tipo       | Restrições              | Valor default |
|--------------------|-----------|-------------------------|---------------|
| código_produto     | Número    | obrigatório             | — |
| nome_produto       | Caixa de texto | obrigatório        | — |
| quantidade_atual   | Número    | >= 0                    | — |
| nível_mínimo       | Número    | > 0                     | — |
| data_hora_geração  | Data e Hora | automático            | data/hora atual |

**Comandos**
| Nome        | Destino                   | Tipo   |
|-------------|--------------------------|--------|
| enviar aviso| Gerente/Administrador    | default |

---

## 6. Avaliar Necessidade de Reposição
| Campo              | Tipo         | Restrições              | Valor default |
|--------------------|-------------|-------------------------|---------------|
| código_produto     | Número      | obrigatório             | — |
| quantidade_atual   | Número      | >= 0                    | — |
| nível_mínimo       | Número      | > 0                     | — |
| decisão_reposição  | Seleção única | (Sim/Não)              | — |

**Comandos**
| Nome        | Destino                       | Tipo   |
|-------------|------------------------------|--------|
| confirmar   | Enviar mensagem ao estoquista | default |
| negar       | Fim do processo              | cancel |

---

## 7. Enviar Mensagem Confirmando Reposição
| Campo             | Tipo         | Restrições              | Valor default |
|-------------------|-------------|-------------------------|---------------|
| código_produto    | Número      | obrigatório             | — |
| quantidade_repor  | Número      | > 0                     | — |
| data_reposição    | Data        | obrigatório             | — |
| responsável       | Caixa de texto | obrigatório           | — |

**Comandos**
| Nome       | Destino            | Tipo   |
|------------|-------------------|--------|
| enviar     | Estoquista         | default |
| cancelar   | Fim do processo   | cancel |

