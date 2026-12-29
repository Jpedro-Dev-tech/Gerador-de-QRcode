# 📱 Gerador de QR Code

Projeto desenvolvido em **Java**, com o objetivo de gerar QR Codes a partir de conteúdos informados pelo usuário e salvar as imagens no formato PNG.

Este projeto faz parte do meu portfólio e representa a aplicação prática dos conhecimentos adquiridos durante meus estudos em Java.

## 🎯 Objetivo

Desenvolver uma aplicação capaz de receber uma URL informada pelo usuário, gerar um QR Code correspondente e armazenar a imagem em um arquivo PNG.

## 🛠️ Tecnologias utilizadas

- **Java** – Linguagem de programação.
- **Gradle** – Gerenciamento de dependências e build.
- **ZXing** – Biblioteca utilizada para gerar QR Codes.
- **IntelliJ IDEA** – Ambiente de desenvolvimento.

## ⚙️ Funcionalidades

- [x] Receber URL informada pelo usuário.
- [x] Validar URL vazio ou inválido.
- [x] Gerar QR Code utilizando a biblioteca ZXing.
- [x] Definir dimensões para o QR Code.
- [x] Salvar a imagem no formato PNG.
- [x] Tratar exceções durante a geração e o salvamento da imagem.

## 📂 Estrutura do projeto

```text
GeradorQRCode/
│
├── src/
│   └── application/
│       ├── Main.java
│       │
│       └── entities/
│           └── QRCode.java
│
├── build.gradle
├── gradlew
├── gradlew.bat
└── README.md
```

## ▶️ Como executar o projeto

**1. Clone o repositório**

```bash
git clone https://github.com/Jpedro-Dev-tech/Gerador-de-QRcode.git
```

**2. Abra o projeto no IntelliJ IDEA.**

**3. Aguarde o Gradle carregar as dependências.**

**4. Execute a classe `Main.java` pelo IntelliJ IDEA.**

**5. Informe o conteúdo que deseja transformar em QR Code.**

Após a execução, a imagem será salva no caminho configurado na aplicação, em formato PNG.

## 📚 Conhecimentos aplicados

Durante o desenvolvimento, foram utilizados conceitos importantes da programação Java:

- Programação Orientada a Objetos (POO).
- Classes, atributos e métodos.
- Construtores e encapsulamento.
- Getters e Setters.
- Estruturas condicionais.
- Validação de dados.
- Tratamento de exceções (`try/catch`).
- Manipulação de arquivos e caminhos.
- Integração com biblioteca externa.

## 🚀 Melhorias futuras

Este projeto representa uma primeira versão e poderá receber novas funcionalidades:

- [ ] Desenvolver uma interface gráfica.
- [ ] Integrar Spring Boot.
- [ ] Permitir personalização das dimensões do QR Code.
- [ ] Melhorar a experiência de interação com o usuário.

## 👨‍💻 Autor

**João Pedro**

Desenvolvedor Back-End em formação, estudando Java, Programação Orientada a Objetos e desenvolvimento de aplicações.

- GitHub: [Jpedro-Dev-tech](https://github.com/Jpedro-Dev-tech)
- LinkedIn: [João Pedro](https://linkedin.com/in/joaopedrodev1)