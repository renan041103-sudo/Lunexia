# Luneta

Plataforma de streaming para Android e Google TV, desenvolvida em Kotlin e Jetpack Compose.

## Estado atual (v0.1.0)

- Navegação adaptada para celular (barra inferior) e Google TV (menu lateral e foco por controle remoto).
- Tela inicial provisória e repositório de catálogo vazio.
- Nenhum filme ou série demonstrativo é apresentado como conteúdo real.
- Player, backend, legendas, perfis, banners, publicidade e administração permanecem fora desta etapa.

## Requisitos

- JDK 17.
- Android SDK 35.
- Gradle Wrapper 8.9 (incluído no repositório após o primeiro bootstrap do workflow).

## Compilar localmente

Depois de adicionar ao repositório os arquivos oficiais publicados no artefato `gradle-wrapper` do GitHub Actions:

```bash
./gradlew assembleDebug
```

No Windows:

```bat
gradlew.bat assembleDebug
```

Executar os testes unitários:

```bash
./gradlew testDebugUnitTest
```

O APK de debug é publicado pelo GitHub Actions em **Actions → execução → Artifacts → luneta-apk**.

## Estrutura principal

```text
app/src/main/java/com/luneta/app/
├── core/       # Detecção de tipo de dispositivo e recursos centrais
├── data/       # Implementações de repositórios
├── domain/     # Modelos e contratos de negócio
└── ui/
    ├── components/
    ├── home/
    ├── navigation/
    └── theme/

app/src/test/   # Testes unitários locais
app/src/androidTest/ # Reservado para testes instrumentados
```

## Compatibilidade

- `minSdk 23` e `targetSdk 35`.
- A declaração Leanback é opcional para que o app também possa ser instalado em celulares sem touchscreen.
- A entrada `LEANBACK_LAUNCHER` e o banner são mantidos para a experiência Google TV.

## Regras do projeto

- Não incluir chaves, senhas ou credenciais no repositório.
- Não apresentar conteúdo fictício como catálogo real.
- Manter a compilação e os testes funcionando a cada etapa.
- Implementar uma etapa por vez; não adicionar player, backend ou publicidade nesta estabilização.
