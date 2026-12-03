# Conversor de Moedas

Aplicação Android desenvolvida em **Kotlin**, utilizando **Jetpack Compose**, que permite converter valores entre diferentes moedas através de uma interface simples e intuitiva.

## Funcionalidades

- Conversão de valores entre cinco moedas:
  - EUR — Euro (€)
  - USD — Dólar Americano ($)
  - GBP — Libra Esterlina (£)
  - BRL — Real Brasileiro (R$)
  - JPY — Iene Japonês (¥)
- Seleção e alteração independente da moeda de origem e destino.
- Conversão automática à medida que o utilizador introduz valores.
- Teclado numérico integrado na interface.
- Suporte para números decimais.
- Botão para limpar o valor introduzido.
- Apresentação do resultado com duas casas decimais.

## Tecnologias utilizadas

| Tecnologia | Descrição |
|---|---|
| Kotlin | Linguagem de programação |
| Android Studio | Ambiente de desenvolvimento |
| Jetpack Compose | Construção da interface gráfica |
| Material 3 | Componentes visuais |
| Gradle | Gestão e compilação do projeto |

## Estrutura do projeto

```text
Conversor-Moeda-Kotlin/
│
├── app/
│   └── src/
│       └── main/
│           ├── java/upca/example/currencyconverter/
│           │   ├── MainActivity.kt
│           │   ├── ConverterView.kt
│           │   ├── ConverterButton.kt
│           │   ├── CurrencyBrain.kt
│           │   │
│           │   └── ui/theme/
│           │       ├── Color.kt
│           │       ├── Theme.kt
│           │       └── Type.kt
│           │
│           └── AndroidManifest.xml
│
├── gradle/
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
└── README.md
```

## Funcionamento

A aplicação utiliza a classe `CurrencyBrain` para realizar os cálculos de conversão.

As taxas de câmbio estão definidas na enumeração `Currency`, sendo utilizadas para calcular o valor convertido através da seguinte fórmula:

\[
Resultado = \frac{Valor}{TaxaOrigem} \times TaxaDestino
\]

Atualmente, são utilizadas taxas de câmbio predefinidas no código, pelo que os valores não são atualizados automaticamente através de uma API externa.

## Instalação e execução

1. Clonar o repositório:

   ```bash
   git clone <URL_DO_REPOSITORIO>
   ```

2. Abrir o projeto no **Android Studio**.

3. Aguardar a sincronização do Gradle.

4. Selecionar um emulador Android ou ligar um dispositivo físico.

5. Executar a aplicação através do botão **Run**.

## 📋 Requisitos

- Android Studio.
- Kotlin.
- Android SDK 37.
- Dispositivo ou emulador com Android 7.0 (API 24) ou superior.

## Autor

**José Rebelo**

Projeto desenvolvido no âmbito da unidade curricular de Programação de Dispositivos Móveis (Android).

---

*Conversor de Moedas — Kotlin & Jetpack Compose.*
