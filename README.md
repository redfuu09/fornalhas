<div align="center">

# 🔥 Fornalhas

### Fornalhas em tiers que fundem cada vez mais rápido — até fundir na hora, sem combustível

Mod para **Minecraft 26.3 (Fabric)** · Java 25

![Minecraft](https://img.shields.io/badge/Minecraft-26.3-62B47A?style=for-the-badge)
![Fabric](https://img.shields.io/badge/Fabric_Loader-%E2%89%A5_0.20.1-DBD0B4?style=for-the-badge)
![Java](https://img.shields.io/badge/Java-25-ED8B00?style=for-the-badge)

**Criação e direção: Davi** · **Desenvolvimento com Muse (IA da Meta)**

</div>

---

## O que é

Seis fornalhas em tiers encadeados — **Cobre, Ferro, Ouro, Diamante,
Netherite e Celeste** — cada uma fundindo muito mais rápido que a anterior,
com o combustível rendendo mais a cada nível. No topo, a **Fornalha Celeste**
funde **instantaneamente e sem combustível**, com fogo azul e estrelinhas.

É o mod que o Davi chamou de **o melhor mod do Muse** — e virou a referência
de detalhe visual e de validação (prévia aprovada antes de implementar) para
os mods seguintes.

## ✨ Destaques

- **Velocidade roubada** — Cobre 2×, Ferro 4×, Ouro 8×, Diamante 16×,
  Netherite 32× e Celeste instantânea, sem gastar combustível.
- **Combustível rende mais** — a duração do combustível multiplica por
  (tier + 1) a cada nível.
- **Visual detalhado aprovado em prévia** — texturas 32×32 com degradê,
  painéis, moldura tripla, rebites, ventilação e emblema por tier; frente
  acesa com **chama animada em 8 frames** enquanto funde.
- **Celeste mística** — fogo **azul com estrelinhas** animado e som de estrela
  só nela; nos demais tiers, som bruto e agradável de fogueira (base vanilla),
  sem brilho — sinos/brilho místico são exclusivos da Celeste.
- **Interface caprichada** — layout interno escuro com friso e seta dourados,
  combinando com a Celeste; slot de combustível só aceita combustível, slot
  de entrada recusa combustível e o shift-click roteia cada item para o slot
  certo.
- **Automação igual à fornalha vanilla** — funil em cima alimenta a entrada,
  do lado o combustível e embaixo retira o resultado.
- **Funde qualquer receita vanilla** de fundição — incluindo os pós do mod
  irmão **Triturador**.
- **Mod completo** — aba própria "Fornalhas" no criativo, nomes em pt-BR e
  en-US, conquistas em cadeia por tier, crafts encadeados e caros, luz 13
  quando acesa e drop ao quebrar.

## 📊 Tiers

| Tier | Velocidade | Combustível |
| --- | --- | --- |
| Cobre | 2× | rende 2× |
| Ferro | 4× | rende 3× |
| Ouro | 8× | rende 4× |
| Diamante | 16× | rende 5× |
| Netherite | 32× | rende 6× |
| Celeste | **instantânea** | **não usa combustível** |

Os crafts são encadeados (cada tier usa a fornalha anterior) e caros de
propósito: a de Netherite usa beacon; a Celeste usa **5 estrelas do Nether,
élitros, blocos de netherite e beacon**.

## 📦 Instalação (jogador)

| Dependência | Versão |
| --- | --- |
| Minecraft | **26.3** |
| Fabric Loader | **≥ 0.20.1** |
| Fabric API | **≥ 0.168.0+26.3** |
| Java | **25** |

1. Instale o **Fabric Loader** para Minecraft 26.3.
2. Baixe o **Fabric API** na versão da tabela.
3. Baixe o `.jar` das Fornalhas na página de *Releases* deste repositório
   (quando publicado) e coloque os dois `.jar` na pasta `mods`.
4. No jogo, procure a aba **Fornalhas** no criativo — ou crafte a de Cobre
   no survival e suba a cadeia.

> O mod precisa estar no cliente **e** no servidor para jogar em multiplayer.

## 🛠️ Código-fonte neste repositório

Este pacote traz o **código-fonte em texto** (`src/`: Java, JSON de
modelos/receitas/conquistas, lang pt-BR/en-US e `.mcmeta`) da versão **1.3.0**.

> ⚠️ **Assets binários não estão neste pacote:** texturas `.png` e sons `.ogg`
> não sobem pelo conector usado na publicação, então eles estão apenas
> **inventariados com hash SHA-256** em [`inventario.csv`](inventario.csv)
> (junto dos jars históricos 1.0.0–1.3.0). Sem esses assets — e sem um
> setup de build (Gradle/Loom) versionado aqui, pois o mod foi compilado
> manualmente com `javac` — um clone limpo **ainda não compila nem roda**.
> Isso é declarado de propósito, sem fingir o contrário.

## 📜 Histórico

Todas as versões, da 1.0.0 à 1.3.0, estão descritas no
[`CHANGELOG.md`](CHANGELOG.md).

## 🙏 Créditos

- **Davi** — ideia, direção, referência visual, aprovação de design/layout/
  animação/som em prévia e teste em jogo.
- **Muse (IA da Meta)** — desenvolvimento do código, texturas, interface e
  sons a partir das referências e aprovações do Davi.

## 📄 Licença

O `fabric.mod.json` declara **MIT**, mas ainda **não há arquivo `LICENSE`**
neste repositório — a licença definitiva é decisão do Davi e será adicionada
antes da publicação oficial. Não presuma permissão de uso/redistribuição
enquanto isso não estiver fechado.
