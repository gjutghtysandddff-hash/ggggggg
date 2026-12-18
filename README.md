# PARASITA 3.0
Projeto-base para Minecraft Java 1.20.1, Forge 47.2.0 e Java 17.

## Compilar
O GitHub Actions executa `gradle build` a cada push. O JAR aparece em Actions > execução concluída > Artifacts.

## Mecânica inicial
Use o Esporo do Parasita para iniciar/avançar a infecção. Quando um jogador infectado receber dano que seria fatal, o parasita cancela esse dano, recupera parte da vida e concede efeitos temporários. Há um tempo de recarga.

## Estado do projeto
Esta é uma base inicial compilável a validar no GitHub Actions. Ainda não inclui entidade 3D, animações, controle autônomo completo, história ramificada ou finais.

## Controle do Parasita
Após a sequência do casulo, o jogador monta o corpo do Parasita. A câmera acompanha o monstro e WASD usa a entrada do jogador para movimentá-lo. O inventário e a entidade original do jogador são preservados. Pressione Shift para desmontar e voltar à aparência normal.
