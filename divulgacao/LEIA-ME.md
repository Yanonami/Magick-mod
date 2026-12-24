# Decimancy: imagens para divulgação

Tudo aqui foi tirado dentro do jogo, com o mod rodando.

## Capa (`capa/`)

- `capa.png` (1920x1080): capa principal, a escola de magia ao pôr do sol com o título.
- `capa_alternativa_dominio.png`: a mesma capa sobre a Expansão de Domínio do fogo.
- `banner.png` / `banner_alternativo_dominio.png` (1200x400): faixa para o topo da página.
- `icone.png` (512x512): ícone quadrado do mod (o mesmo logo da lista de mods do jogo).

## Fotos para a descrição (`fotos/`)

| Foto | O que mostra |
|---|---|
| 01, 02 | Escola de magia de dois andares (pôr do sol e dia) |
| 03 | Vila dos magos |
| 04 | Ossada de dragão |
| 05 | Capela com cemitério |
| 06 | Cabana da bruxa sobre palafitas |
| 07 | Santuário do elemento |
| 08 | Ruína de ritual |
| 10 | Os dez patronos |
| 11 | Os magos dos dez elementos |
| 12 a 15 | As criaturas do mundo |
| 16 | As dez armaduras elementais |
| 17 | As armas arcanas |
| 18 | As relíquias |
| 19, 20 | Os chefes Pompom e Velmorath |
| 21 a 24 | Expansões de Domínio (fogo, gelo, luz e gravidade) |
| 30 | O Compêndio Arcano |
| 31 | A árvore de habilidades |

## Texto sugerido para a página

**Decimancy** transforma o Minecraft num mundo de magia em dez elementos: Fogo, Água, Terra, Raio, Gelo, Gravidade, Morte, Natureza, Luz e Ar.

- Escreva páginas de magia na Mesa Arcana e solte-as com o Livro de Magias.
- Conquiste um dos dez patronos, uma criatura que luta ao seu lado e pode virar montaria.
- Descubra sua Arcana, a linhagem do seu sangue, e faça um pacto com o demônio preso dentro de você.
- Abra a sua Expansão de Domínio e prenda os inimigos numa cúpula do seu elemento.
- Forje armaduras, armas arcanas, joias e relíquias com os metais de cada elemento.
- Explore escolas de magia, vilas de magos, capelas, ruínas e ossadas de dragão.
- Enfrente mais de quarenta criaturas e chefes como Velmorath e a coelha Pompom.
- Tudo é explicado no Compêndio Arcano, dentro do jogo.

Minecraft 1.20.1, Forge 47.4.28. Não precisa de nenhum outro mod.

## Tirar as fotos de novo

`./gradlew runClient -Pshowcase` abre o mundo `run/saves/Vitrine` em 1920x1080, monta cada cena sozinho e fecha o jogo no fim; as fotos saem em `run/screenshots/`. A capa e o ícone saem de `tools/PromoArt.java` (comando no topo do arquivo).
