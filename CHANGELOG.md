# Changelog — Fornalhas

Todas as versões entregues do mod, da mais nova para a mais antiga.
Datas = data do jar histórico preservado (fuso America/Sao_Paulo).
Descrições reconstruídas da memória do projeto e da skill `davi_mods`;
onde o registro não nomeia o detalhe, isso é declarado — nada inventado.

## [1.3.0] - 2026-12-07

### Adicionado
- **Sons por tier enquanto funde**, aprovados em prévia antes de implementar:
  som bruto e agradável de fogueira (base no crackle vanilla) de Cobre a
  Netherite e **som de estrela só na Fornalha Celeste** — sinos/brilho
  místico são exclusivos dela, decisão do Davi.
- **Fogo azul animado com estrelinhas** exclusivo da Fornalha Celeste.

> Contexto: o Davi primeiro pediu para não implementar ainda e deixar os sons
> até Netherite mais agradáveis; só depois aprovou a direção final e a
> implementação de tudo.

## [1.2.0] - 2026-12-07

### Adicionado
- **Fogo se mexendo dentro da fornalha**: textura frontal acesa animada em
  **8 frames** para todos os tiers, com chamas ondulando em camadas
  laranja/amarelo/branco e faíscas. Prévia em GIF aprovada pelo Davi antes
  de implementar.

## [1.1.0] - 2026-12-07

### Alterado
- **Design opção 2 aprovado pelo Davi** ("ficou muito boa"): texturas
  **32×32 detalhadas** por tier — sombreamento em degradê, linhas de painel,
  moldura tripla, oito rebites, respiros de ventilação, emblema acima da
  boca e chama em camadas — com frente acesa enquanto funde.
- **Layout interno escuro** com friso e seta dourados, combinando com a
  Celeste.

> As duas primeiras prévias 3D foram rejeitadas pelo Davi como bem inferiores
> à imagem aprovada e com detalhe insuficiente; só a prévia refeita foi
> aprovada e implementada.

## [1.0.1] - 2026-12-07

### Corrigido
- **Layout interno** igual à referência enviada pelo Davi (item em cima,
  chama no meio, combustível embaixo, seta e saída), corrigindo o erro no
  layout da Fornalha de Diamante e a chama vazando para fora da tela.
- **Shift-click roteia certo**: combustível vai direto para o slot de
  combustível e item de queima para o slot de cima.
- **Slots travados**: o slot de combustível só aceita combustível e o slot
  de entrada recusa combustível.

## [1.0.0] - 2026-12-07

### Adicionado
- Primeira versão: **6 fornalhas em tiers encadeados** — Cobre, Ferro, Ouro,
  Diamante, Netherite e Celeste (criada pelo Muse) — a partir da referência
  enviada pelo Davi, com receitas, conquistas e texturas refeitas da
  referência (frente acesa com chama enquanto funde).
- Velocidades: Cobre **2×**, Ferro **4×**, Ouro **8×**, Diamante **16×**,
  Netherite **32×** e Celeste com **fundição instantânea e sem combustível**.
- Combustível rendendo mais a cada tier; crafts encadeados e caros (Netherite
  com beacon; Celeste com 5 estrelas do Nether, élitros, blocos de netherite
  e beacon).
- Interface de fornalha, conquistas por tier, aba própria no criativo,
  compatibilidade com funil (cima entrada, lado combustível, baixo saída) e
  fundição de qualquer receita vanilla, incluindo os pós do Triturador.
