# Questão 1 — Configuração (Padrão Singleton)

Lista 2 de Padrões de Projeto.

## Enunciado

Vários tipos de software mantêm arquivos de configuração/propriedades centralizados por
conta do benefício de consistência e desempenho. Isso evita que vários usuários acessem e
leiam repetidamente o arquivo. O software cria uma única instância do arquivo de
configuração que pode ser acessada por várias chamadas simultaneamente, pois fornecerá
dados de configuração estáticos carregados em objetos na memória. O software apenas lê o
arquivo de configuração na primeira vez e, a partir da segunda chamada, os aplicativos
clientes leem os dados dos objetos na memória.

Dado o exemplo de arquivo de configuração de um jogo ([`config.ini`](config.ini)), usando o
**Padrão Singleton**, escreva um programa que lê o arquivo, o armazena em memória e imprime
todos os dados do arquivo de configuração. Os dados devem ficar numa classe que
modela/representa o arquivo de configuração. Outros componentes do software podem querer
acessar individualmente os campos do arquivo.

## Uso de IA

Todos os prompts usados e os ajustes feitos sobre as respostas da IA estão registrados em
[`PROMPTS.md`](PROMPTS.md). Cada etapa sugerida pela IA corresponde a um commit — leia o
histórico (`git log --reverse`) para acompanhar a evolução da solução.

