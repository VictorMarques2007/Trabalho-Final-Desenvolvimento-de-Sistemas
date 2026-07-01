# Plano de Teste — Calculadora de Materiais para Obra Residencial

**Disciplina:** Desenvolvimento de Sistemas
**Projeto:** obra (Spring Boot + H2)
**Autor:** Victor Marques

## 1. Objetivo

Este plano descreve como será testada a funcionalidade de submissão de planta e
geração de orçamento (Etapa 1), validando que:

1. O usuário consegue submeter a planta da casa (lista de paredes) pela tela.
2. O sistema calcula corretamente o volume de concreto e a quantidade de tijolos.
3. O orçamento calculado é persistido no banco de dados (H2).
4. É possível buscar um orçamento já salvo pelo número ou pelo nome do usuário.

## 2. Ambiente de teste

- **Aplicação:** rodando localmente via `./mvnw spring-boot:run`
- **URL da tela:** http://localhost:8080/index.html
- **Banco de dados:** H2 em arquivo (`./data/obradb`), inspecionável em
  http://localhost:8080/h2-console (JDBC URL: `jdbc:h2:file:./data/obradb`, usuário `sa`, senha em branco)
- **Ferramentas de apoio:** navegador (testes manuais da tela) e testes automatizados
  JUnit 5 (`./mvnw test`) para a lógica de cálculo

## 3. Tipos de teste

| Tipo | O que cobre | Como executar |
|---|---|---|
| Teste unitário (automatizado) | Cálculo de volume de concreto, quantidade de tijolos e área líquida da parede | `./mvnw test` |
| Teste manual de interface | Submissão da planta pela tela, exibição do resultado, busca de orçamento | Navegador, seguindo os casos abaixo |
| Teste manual de API | Endpoints REST isoladamente | Postman/Insomnia ou `curl` |

## 4. Casos de teste

| ID | Funcionalidade | Passos | Entrada | Resultado esperado | Status |
|---|---|---|---|---|---|
| CT-01 | Submeter planta com uma parede simples | Abrir a tela, preencher nome, adicionar 1 parede sem porta/janela, clicar em "Calcular e salvar orçamento" | Parede 5m x 2,8m, espessura 0,2m | Mensagem de sucesso com número do orçamento, volume de concreto e quantidade de tijolos exibidos | Pendente |
| CT-02 | Submeter planta com porta e janela | Adicionar 1 parede marcando "Possui porta" e "Possui janela", preencher dimensões | Parede 5m x 2,8m com porta 2,1x0,8 e janela 1,2x1,2 | Quantidade de tijolos menor que em CT-01 (área líquida descontada) | Pendente |
| CT-03 | Submeter planta com várias paredes | Adicionar 3 ou mais paredes com dimensões distintas | 3 paredes variadas | Volume de concreto e tijolos somam corretamente todas as paredes | Pendente |
| CT-04 | Validação de campos obrigatórios | Tentar enviar sem informar o nome do usuário | Nome em branco | Mensagem de erro "Informe o nome do solicitante.", nada é salvo | Pendente |
| CT-05 | Validação de planta vazia | Remover todas as paredes e tentar enviar | Nenhuma parede | Mensagem de erro "Adicione pelo menos uma parede da planta." | Pendente |
| CT-06 | Buscar orçamento por número | Após criar um orçamento, copiar o número exibido e buscar na seção de consulta | Número retornado em CT-01 | Tabela exibe o orçamento correspondente | Pendente |
| CT-07 | Buscar orçamento por nome | Buscar pelo nome (ou parte dele) usado em algum orçamento já criado | Nome parcial, ex: "mar" | Tabela exibe todos os orçamentos cujo nome contém o termo, ignorando maiúsculas/minúsculas | Pendente |
| CT-08 | Buscar orçamento inexistente | Buscar por um número que não existe | Número 99999 | Alerta "Nenhum orçamento encontrado." | Pendente |
| CT-09 | Persistência entre reinícios | Criar um orçamento, parar a aplicação (`Ctrl+C`) e iniciar novamente | — | Orçamento criado anteriormente continua disponível na busca | Pendente |
| CT-10 | Testes unitários de cálculo | Executar `./mvnw test` | — | Todos os testes em `ObraServiceTest` e `ParedeTest` passam (BUILD SUCCESS) | Pendente |

## 5. Evidências de execução

> Esta seção deve ser preenchida com prints de tela após a execução real dos
> testes acima, antes do envio ao professor. Para cada caso de teste, inclua:
> - Print da tela (ou resposta da API) mostrando o resultado obtido
> - Atualize a coluna "Status" da tabela acima para "Aprovado" ou "Reprovado"
>
> Sugestão de organização: salvar os prints em `docs/evidencias/CT-01.png`,
> `docs/evidencias/CT-02.png`, etc., e referenciá-los aqui.

### CT-01 — Submeter planta com uma parede simples
*(inserir print aqui)*

### CT-10 — Testes unitários de cálculo
*(inserir print do resultado do `./mvnw test` aqui)*

## 6. Conclusão

*(preencher após a execução: resumo de quantos casos passaram, problemas
encontrados e correções aplicadas)*
