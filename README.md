# LUNEXIA

Plataforma de streaming para Android e Google TV, desenvolvida em Kotlin e Jetpack Compose.

## Estado atual

- Tela inicial com identidade preta, roxa e vermelha, banner cinematográfico e seções para filmes, séries, animações e continuar assistindo.
- Cards clicáveis e tela de detalhes com os metadados disponíveis; imagens são opcionais e o catálogo continua vazio por padrão.
- Navegação para Início, Buscar, Minha lista e Perfil, adaptada para celular e Google TV.
- O catálogo começa vazio; nenhum filme ou série demonstrativo é apresentado como conteúdo real.
- Os contratos de dados, autenticação e reprodução estão isolados para futuras integrações com Google Drive e Media3. Firebase Auth, Firestore e App Check ainda não têm integração de runtime: as dependências estão declaradas, mas não há implementação conectada às telas ou ao catálogo.

## Requisitos

- JDK 17.
- Android SDK 35.
- Gradle Wrapper 8.9.

## Compilar localmente

Com o Android SDK 35 configurado e o arquivo `app/google-services.json` válido para o pacote `com.luneta.app`:

```bash
./gradlew :app:assembleDebug
```

Executar os testes unitários:

```bash
./gradlew :app:testDebugUnitTest
```

O APK de debug é publicado pelo GitHub Actions em **Actions → execução → Artifacts → LUNEXIA-APK**.

## Configuração Firebase no GitHub Actions

O workflow único gera `app/google-services.json` durante a execução a partir do secret `GOOGLE_SERVICES_JSON_BASE64`. Baixe a configuração Android do projeto Firebase correto para o pacote `com.luneta.app`, codifique o arquivo em Base64 e cadastre o resultado em **Settings → Secrets and variables → Actions** com esse nome. O conteúdo do arquivo não deve ser commitado.

Em Linux, a codificação em uma única linha pode ser obtida com `base64 -w 0 app/google-services.json`. Em macOS, use `base64 < app/google-services.json | tr -d '\n'`. O secret é obrigatório para os builds; sem ele, o workflow falha com uma mensagem explícita e não cria uma configuração substituta. Pull requests de forks não recebem secrets do repositório e, portanto, não conseguem executar essa etapa.

## Estrutura principal

```text
app/src/main/java/com/luneta/app/
├── core/       # Detecção de tipo de dispositivo
├── data/       # Repositórios e fontes de dados
├── domain/     # Modelos e contratos de catálogo, autenticação e reprodução
└── ui/
    ├── components/ # Banner, cards, arte e componentes compartilhados
    ├── details/    # Tela de detalhes do catálogo
    ├── home/       # Tela inicial e seções do catálogo
    ├── navigation/ # Navegação por celular e Google TV
    └── theme/      # Tema LUNEXIA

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
