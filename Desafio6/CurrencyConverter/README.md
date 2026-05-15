# 💱 Conversor de Moedas — Desafio 06

App Android em Kotlin para conversão de múltiplas moedas em tempo real.

---

## 📁 ESTRUTURA DE ARQUIVOS — ONDE COLOCAR CADA UM

```
app/
├── build.gradle                          ← build.gradle do módulo app
│
├── src/main/
│   ├── AndroidManifest.xml
│   │
│   ├── java/com/desafio06/currencyconverter/
│   │   ├── MainActivity.kt
│   │   │
│   │   ├── api/
│   │   │   ├── ExchangeRateApi.kt
│   │   │   ├── RetrofitInstance.kt
│   │   │   └── ConverterRepository.kt
│   │   │
│   │   ├── model/
│   │   │   └── ExchangeRateResponse.kt
│   │   │
│   │   ├── adapter/
│   │   │   ├── ConversionResultAdapter.kt
│   │   │   ├── SelectedCurrencyAdapter.kt
│   │   │   └── CurrencyListAdapter.kt
│   │   │
│   │   └── ui/
│   │       ├── home/HomeFragment.kt
│   │       ├── converter/
│   │       │   ├── ConverterFragment.kt
│   │       │   └── ConverterViewModel.kt
│   │       ├── checklist/ChecklistFragment.kt
│   │       └── search/SearchFragment.kt
│   │
│   └── res/
│       ├── layout/
│       │   ├── activity_main.xml
│       │   ├── fragment_home.xml
│       │   ├── fragment_converter.xml
│       │   ├── fragment_search.xml
│       │   ├── fragment_checklist.xml
│       │   ├── item_conversion_result.xml
│       │   ├── item_selected_currency.xml
│       │   └── item_currency_list.xml
│       │
│       ├── menu/
│       │   └── bottom_nav_menu.xml
│       │
│       ├── navigation/
│       │   └── mobile_navigation.xml
│       │
│       ├── drawable/
│       │   ├── ic_swap.xml
│       │   └── bg_chip.xml
│       │
│       └── values/
│           ├── colors.xml
│           ├── strings.xml
│           └── themes.xml

build.gradle       ← build.gradle do projeto (raiz)
settings.gradle    ← settings.gradle (raiz)
```

---

## ⚠️ PASSO OBRIGATÓRIO — API KEY

1. Acesse: https://www.exchangerate-api.com/
2. Crie uma conta **GRATUITA** (1.500 requisições/mês grátis)
3. Copie sua **API Key**
4. Abra o arquivo `ConverterRepository.kt`
5. Substitua `YOUR_API_KEY_HERE` pela sua chave:

```kotlin
private val API_KEY = "SUA_CHAVE_AQUI"
```

---

## 🚀 COMO RODAR NO ANDROID STUDIO

1. Abra o Android Studio
2. Selecione **"Open"** e navegue até a pasta do projeto
3. Aguarde o Gradle sincronizar (pode demorar alguns minutos na primeira vez)
4. Conecte um dispositivo Android ou inicie um emulador (API 24+)
5. Clique em **Run ▶**

---

## ✨ FUNCIONALIDADES

- ✅ Conversão em tempo real via API
- ✅ Seleção de moeda de origem
- ✅ Conversão para **múltiplas moedas simultaneamente**
- ✅ Adicionar e remover moedas de destino
- ✅ +30 moedas disponíveis
- ✅ Busca de moedas por nome ou código
- ✅ Tema escuro com cores do desafio (laranja)
- ✅ Checklist dos requisitos

---

## 🌍 MOEDAS SUPORTADAS

BRL, USD, EUR, GBP, JPY, CAD, AUD, CHF, CNY, ARS, MXN, CLP, COP, PEN, UYU, BOB, PYG, VES, KRW, INR, RUB, ZAR, NOK, SEK, DKK, NZD, SGD, HKD, TRY, SAR

---

## 🛠️ TECNOLOGIAS

| Tecnologia | Uso |
|---|---|
| Kotlin | Linguagem principal |
| Retrofit 2 | Chamadas HTTP |
| Gson | Parse de JSON |
| OkHttp | Cliente HTTP + logging |
| Coroutines | Operações assíncronas |
| LiveData + ViewModel | Arquitetura MVVM |
| Navigation Component | Navegação entre fragments |
| Material Design 3 | UI components |
| ViewBinding | Acesso seguro às views |
| ExchangeRate-API | Taxas de câmbio em tempo real |
