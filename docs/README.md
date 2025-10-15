# PESQUE E PAGUE


**Felipe Paz Carvalho Batista, felipepaz.cb@gmail.com**

**Enzo Dayrell Lopes, enzodayrell05@gmail.com**

**Cleverson Resende Rosa, cleverson.resende@sga.pucminas.br**

**Bernardo Augusto Pereira Lopes, baplopes@sga.pucminas.br**

**Rafael Lopes de Souza da Fonseca, rafaellopessouzafonseca@gmail.com**

---

Professores:

**Prof. Michelle Hanne Soares de Andrade**

**Prof. Joana Gabriela Ribeiro de Souza**

---

_Curso de Engenharia de Software_

_Instituto de Informática e Ciências Exatas – Pontifícia Universidade Católica de Minas Gerais (PUC MINAS), Belo Horizonte – MG – Brasil_

---

_O presente trabalho tem como objetivo o desenvolvimento de um sistema de gestão para estabelecimentos do tipo pesque e pague. Esses locais, embora funcionem como centros de lazer multifuncionais, ainda enfrentam dificuldades por utilizarem processos manuais e fragmentados no controle de estoque, vendas, reservas e aluguéis de equipamentos. A proposta do projeto é criar uma plataforma unificada que possibilite gerenciar de forma integrada os setores do negócio, oferecendo uma interface intuitiva para os usuários e relatórios financeiros que apoiem a tomada de decisão dos gestores. Com a automação desses processos, espera-se reduzir falhas operacionais, aumentar a eficiência administrativa e melhorar a experiência do cliente, tornando o serviço mais organizado, prático e confiável._

---


## 1. Introdução

_Este trabalho apresenta o desenvolvimento de um sistema de gestão para pesque e pague, buscando integrar e modernizar os processos que envolvem a operação desse tipo de negócio._

### 1.1 Contextualização

_O setor de lazer e turismo rural no Brasil é bastante diversificado e vem crescendo ano após ano, englobando diferentes tipos de empreendimentos. Entre eles, os pesque e pagues se destacam por oferecerem uma experiência multifuncional, combinando atividades de pesca com serviços de alimentação, eventos e aluguel de equipamentos. _

_Esse modelo de negócio combina características do turismo rural com elementos do setor de serviços, atendendo tanto famílias em busca de lazer quanto grupos organizados para confraternizações. Sua atratividade está na proposta de oferecer uma experiência integrada e acessível, o que tem impulsionado sua popularidade em diversas regiões do país._

_Contudo, observa-se que a gestão desses empreendimentos ainda carece de profissionalização, especialmente no que diz respeito à integração de processos [1.1]. Embora cumpram bem seu papel de lazer, muitos pesque e pagues enfrentam dificuldades administrativas que limitam sua expansão e reduzem a qualidade do serviço prestado. Nesse cenário, torna-se relevante o desenvolvimento de soluções digitais capazes de apoiar a modernização da gestão, favorecendo tanto a eficiência operacional quanto a experiência do cliente._

### 1.2 Problema

_A ausência de sistemas integrados para gestão em um pesque e pague resulta em dificuldades como: falta de rastreabilidade nas vendas e aluguéis de equipamentos de pesca, descontrole de estoque de insumos e materiais utilizados, e falhas no gerenciamento de reservas para confraternizações e eventos. Esses problemas afetam diretamente a eficiência da gestão, geram prejuízos financeiros e comprometem a experiência dos clientes._

### 1.3 Objetivo geral

_Desenvolver um sistema de gestão integrado para um estabelecimento de pesque e pague, contemplando a administração de clientes, funcionários, equipamentos de pesca e eventos de confraternização, de forma a unificar processos, gerar relatórios gerenciais e proporcionar maior eficiência operacional e melhor experiência para clientes e gestores._

#### 1.3.1 Objetivos específicos

* _Implementar um módulo de gestão de clientes, com cadastro, histórico de consumo e reservas;_
* _Desenvolver funcionalidades para o gerenciamento de funcionários e suas atividades;_
* _Criar uma interface de usuário intuitiva, acessível e responsiva;_
* _Implementar um sistema de reservas para confraternizações e eventos, com controle de disponibilidade e confirmação antecipada;_
* _Desenvolver recursos para o acompanhamento e organização de eventos, integrando com vendas e uso de equipamentos;_
* _Construir um módulo para controle de estoque e gestão de equipamentos de pesca (venda e aluguel);_
* _Criar funcionalidades para geração de relatórios gerenciais e financeiros, consolidando dados de vendas, aluguéis e reservas._

### 1.4 Justificativas

_A criação de um sistema de gestão para pesque e pagues justifica-se pela necessidade crescente de digitalização e modernização desses empreendimentos. O uso de processos manuais e desconectados gera falhas operacionais, perdas financeiras e ineficiência administrativa._

_No caso do estabelecimento que serviu de base para este projeto, essas limitações foram evidenciadas em tarefas como controle de estoque, organização de reservas e acompanhamento financeiro, revelando fragilidades que comprometem tanto a administração quanto a experiência do cliente final._

_Assim, o sistema proposto contribuirá para unificar os setores do negócio, garantindo maior controle operacional, redução de perdas e agilidade na tomada de decisões. Além disso, proporcionará uma experiência mais organizada, prática e confiável para os clientes, promovendo inovação tecnológica em um setor ainda carente de soluções digitais especializadas._

## 2. Participantes do processo

O sistema contará com diferentes perfis de usuários, cada um desempenhando papéis específicos no processo de gestão:

1. Gerente/Administrador

Perfil: Responsável pela gestão estratégica e operacional do pesque e pague.
Funções:
* Acompanhar relatórios financeiros e operacionais;
* Gerenciar estoque de insumos e equipamentos de pesca;
* Definir preços de produtos e serviços;
* Controlar o desempenho do negócio e tomar decisões baseadas em dados;
* Organizar e coordenar eventos realizados no espaço (torneios de pesca, confraternizações, aniversários).

2. Atendente/Caixa

Perfil: Funcionário responsável pelo contato direto com clientes no ponto de venda.
Funções:
* Registrar vendas de produtos e serviços de pesca;
* Lançar aluguéis de equipamentos (vara, molinete, cadeira, etc.);
* Receber pagamentos e emitir comprovantes;
* Dar suporte ao cliente durante a utilização dos serviços.

3. Estoquista

Perfil: Colaborador responsável pelo controle e armazenamento de insumos e equipamentos.
Funções:
* Receber mercadorias e dar entrada no sistema;
* Controlar níveis de estoque e monitorar prazos de validade;
* Sinalizar necessidades de reposição;
* Monitorar condições e disponibilidade de equipamentos para aluguel.

5. Cliente/Usuário final

Perfil: Frequentador do pesque e pague que utiliza serviços de pesca, equipamentos e confraternizações.
Funções:
* Realizar reservas de mesas ou eventos;
* Solicitar aluguel ou compra de equipamentos de pesca;
* Participar de atividades de pesca e competições;
* Efetuar pagamentos e avaliar a experiência.

## 3. Modelagem do processo de negócio

### 3.1. Análise da situação atual

_A análise da situação atual foi realizada a partir de um estudo de caso em um pesque e pague que serviu como cliente do projeto. O diagnóstico mostrou que não há utilização de sistemas integrados de gestão, sendo que a maioria das atividades é executada manualmente, com apoio de registros em cadernos, planilhas isoladas e mensagens em aplicativos._

_No processo de gestão de clientes/usuários, o cadastro e acompanhamento das informações ainda é feito de maneira informal, muitas vezes apenas em anotações ou planilhas. Não há um histórico consolidado de reservas, aluguéis ou participação em eventos, o que dificulta a rastreabilidade e a personalização do atendimento ao cliente._

_Quanto à venda e aluguel de equipamentos de pesca, os registros são feitos separadamente, sem integração com estoque ou relatórios financeiros. Isso gera dificuldades no acompanhamento da disponibilidade dos itens, podendo ocasionar perdas, atrasos ou conflitos no momento da devolução._

_Na gestão de confraternizações e eventos, as reservas são feitas por telefone ou mensagens, sem um sistema centralizado de agendamento. Esse método aumenta o risco de falhas de comunicação, sobreposição de reservas e ausência de informações detalhadas sobre o uso do espaço._

_O processo de controle de estoque também é limitado, sendo baseado em anotações manuais. Isso reduz a confiabilidade das informações, prejudica a previsão de reposição de insumos (como iscas e rações) e compromete a disponibilidade de equipamentos de pesca para aluguel ou venda._

_Por fim, os relatórios gerenciais e financeiros dependem da consolidação manual de dados provenientes de diferentes registros. Esse trabalho é demorado, suscetível a erros e pouco confiável para apoiar a tomada de decisões estratégicas._

_Esse cenário evidencia fragilidades nos processos de gestão e reforça a necessidade de uma solução informatizada que unifique e automatize essas atividades, aumentando a eficiência operacional, reduzindo perdas e oferecendo uma experiência mais satisfatória para clientes e gestores._

### 3.2. Descrição geral da proposta de solução

_A proposta consiste no desenvolvimento de um sistema integrado de gestão para pesque e pague, com o objetivo de centralizar e modernizar operações atualmente realizadas de forma manual e fragmentada. O sistema contemplará os principais processos de negócio do empreendimento, proporcionando maior eficiência, controle e confiabilidade na administração._

_No processo de gestão de clientes/usuários, o sistema permitirá cadastrar informações, consolidar o histórico de reservas e aluguéis e centralizar todos os dados em um único repositório. Com isso, será possível consultar rapidamente informações de cada cliente, garantindo rastreabilidade, maior organização e melhor experiência de atendimento._

_Para a venda e aluguel de equipamentos de pesca, será implementado um módulo que registre transações, acompanhe a disponibilidade de itens e integre essas movimentações ao controle de estoque e relatórios financeiros, reduzindo erros e evitando indisponibilidade._

_Na gestão de confraternizações e eventos, o sistema disponibilizará um calendário digital para reservas, possibilitando o agendamento antecipado, a verificação de disponibilidade e o acompanhamento das atividades programadas, evitando conflitos e sobreposições._

_O controle de estoque será automatizado por meio de registros centralizados, monitorando entradas e saídas de produtos, insumos e equipamentos. Isso permitirá alertas de reposição e maior confiabilidade nas informações para evitar desperdícios e falhas de abastecimento._

_Por fim, o módulo de relatórios gerenciais e financeiros reunirá dados de todos os processos, fornecendo análises precisas sobre vendas, aluguéis, reservas e utilização dos tanques. Com isso, os gestores poderão tomar decisões baseadas em informações consolidadas e confiáveis._

_De forma geral, o sistema proposto permitirá reduzir falhas operacionais, melhorar o aproveitamento dos recursos, aumentar a agilidade no atendimento e oferecer uma experiência superior para os clientes. Apesar de ser uma solução abrangente, não substituirá integralmente os processos contábeis e fiscais, que exigem softwares especializados. Além disso, será necessário treinamento básico para a equipe, garantindo a adaptação ao novo modelo de operação._

### 3.3. Modelagem dos processos

[PROCESSO 1 - Gestão de Usuário/Cliente](processo-1-Gestao-de-Usuario.md "Detalhamento do Processo 1.")

[PROCESSO 2 - Venda e Aluguel de Equipamentos](processo-2-Venda-Aluguel-Equipamentos-de-Pesca.md "Detalhamento do Processo 2.")

[PROCESSO 3 - Gestão de Eventos](processo-3-Gestao-de-Eventos.md "Detalhamento do Processo 3.")

[PROCESSO 4 - Gestão de Estoque](processo-4-Controle-de-Estoque.md "Detalhamento do Processo 4.")

[PROCESSO 5 - Gestão Financeira](processo-5-Gestao-Financeira.md "Detalhamento do Processo 5.")

## 4. Projeto da solução

_O documento a seguir apresenta o detalhamento do projeto da solução. São apresentadas duas seções que descrevem, respectivamente: modelo relacional e tecnologias._

[Projeto da solução](solution-design.md "Detalhamento do projeto da solução: modelo relacional e tecnologias.")


## 5. Indicadores de desempenho

_O documento a seguir apresenta os indicadores de desempenho dos processos._

[Indicadores de desempenho dos processos](performance-indicators.md)


## 6. Interface do sistema

_A sessão a seguir apresenta a descrição do produto de software desenvolvido._ 

[Documentação da interface do sistema](interface.md)

## 7. Conclusão

_Apresente aqui a conclusão do seu trabalho. Deve ser apresentada aqui uma discussão dos resultados obtidos no trabalho, local em que se verifica as observações pessoais de cada aluno. Essa seção poderá também apresentar sugestões de novas linhas de estudo._

# REFERÊNCIAS

_Como um projeto de software não requer revisão bibliográfica, a inclusão das referências não é obrigatória. No entanto, caso você deseje incluir referências relacionadas às tecnologias, padrões, ou metodologias que serão usadas no seu trabalho, relacione-as de acordo com a ABNT._

_Verifique no link abaixo como devem ser as referências no padrão ABNT:_

http://portal.pucminas.br/imagedb/documento/DOC_DSC_NOME_ARQUI20160217102425.pdf

**[1.1]** - _CEFET-MG. TechFish: software de auxílio à gerência de ambientes pesque-e-pague. Belo Horizonte: CEFET-MG, 2018._

# APÊNDICES


_Atualizar os links e adicionar novos links para que a estrutura do código esteja corretamente documentada._


## Apêndice A - Código fonte

[Código do front-end](../src/front) -- repositório do código do front-end

[Código do back-end](../src/back)  -- repositório do código do back-end


## Apêndice B - Apresentação final


[Slides da apresentação final](presentations/)


[Vídeo da apresentação final](video/)






