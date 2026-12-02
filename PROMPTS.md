# Registro de uso de IA

Ferramenta: Claude (Claude Code)

## Prompt 1 — Pedido do passo a passo

> Crie o repositório no github e me gere o passo a passo de como responder essa primeira
> questão (Configuração).

(seguido do enunciado completo da atividade e da questão 1)

**Resposta da IA (resumo):** criou este repositório com o enunciado e o arquivo de
configuração e sugeriu as etapas abaixo, cada uma virando um commit. Para cada etapa,
apontou "pontos de atenção", ou seja, erros comuns em soluções geradas por IA:

1. Modelar o arquivo numa classe `GameConfig` com campos tipados
   (atenção: evitar um `Map<String,String>` genérico e setters)
2. Ler e interpretar o arquivo `chave=valor`
   (atenção: `split("=")` corta o `=` final dos campos Base64)
3. Aplicar o Singleton (construtor privado + `getInstance()`)
4. Tornar o Singleton seguro para acesso simultâneo
   (atenção: `if (instancia == null)` tem condição de corrida)
5. Imprimir todos os dados e provar que o arquivo é lido uma única vez
6. Tratar erros de leitura e de conversão
   (atenção: `catch` genérico com `printStackTrace` esconde dados errados)
7. Finalizar a documentação

## Ajustes meus sobre as respostas da IA

