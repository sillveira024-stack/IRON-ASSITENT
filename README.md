# IRON ASSISTANT — Android Java

Projeto Android nativo em Java. A automação compila APK de depuração usando JDK 17, Android SDK 35 e Android Gradle Plugin 8.7.3.

Recursos incluídos:
- Reconhecimento de voz sob demanda em pt-BR pelo serviço de voz do Android.
- Resposta falada com TextToSpeech.
- Comandos para abrir apps comuns, abrir Configurações, voltar ao início e informar a hora.
- Descoberta Roku por SSDP e comandos ECP para teclas e tentativa de abrir YouTube.
- Serviço em primeiro plano com notificação.
- Serviço de acessibilidade de escopo mínimo, sem ler conteúdo das telas.
- Serviço de interação de voz e solicitação do papel de assistente padrão.
- Solicitação de permissões de microfone e notificações.
- Cliente HTTPS de exemplo para backend de IA.

Limitações:
- Palavra de ativação permanente e escuta contínua ainda não estão implementadas.
- O serviço em primeiro plano mostra uma notificação, mas não mantém o microfone gravando.
- Assistente padrão depende da confirmação do usuário e do suporte do fabricante.
- Acessibilidade e sobreposição precisam ser habilitadas manualmente.
- Roku deve estar na mesma rede e com controle externo permitido; o ID do YouTube pode variar.
- A IA requer backend HTTPS. A chave OPENAI_API_KEY deve ficar somente no servidor, nunca no APK.

O workflow android-apk.yml compila o APK e gera um ZIP para download como artefato da execução.
