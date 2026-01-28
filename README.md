# 🔍 Inverted Index Search Engine (Java Core)

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Algorithms](https://img.shields.io/badge/Algorithms-Complexity-red?style=for-the-badge)
![Data Structures](https://img.shields.io/badge/Data_Structures-HashMap-blue?style=for-the-badge)

Um motor de busca textual de alta performance implementado em **Java Puro**, demonstrando conceitos fundamentais de Recuperação de Informação (Information Retrieval) e Otimização de Algoritmos.

O projeto compara a eficiência de buscas lineares vs. indexadas, alcançando complexidade de tempo **O(1)** para consultas.

## 🧠 Conceitos Científicos Aplicados

### 1. Índice Invertido (Inverted Index)
Diferente de uma busca tradicional (`CTRL+F`) que varre arquivos sequencialmente (**O(N)**), este motor pré-processa os documentos criando um mapa de palavras para arquivos.
* **Input:** Documentos contendo texto.
* **Processamento:** Tokenização, normalização (lowercase) e mapeamento.
* **Output:** Um Hash Map onde a chave é o termo e o valor é a lista de postagens.

### 2. Análise de Complexidade (Big O Notation)
| Operação | Busca Linear (Ingênua) | Busca Indexada (Este Projeto) |
| :--- | :--- | :--- |
| **Tempo de Busca** | $O(N \times M)$ | **$O(1)$** (Constante) |
| **Espaço em Memória** | $O(1)$ | $O(N)$ |

*> Onde N é o número de documentos e M o tamanho médio dos textos.*

### 3. Ranking de Relevância (TF - Term Frequency)
O sistema não retorna apenas os arquivos, mas os **ordena por relevância**. Utilizamos um algoritmo simplificado de **Term Frequency (TF)**, onde documentos com maior densidade da palavra-chave aparecem primeiro nos resultados.

## 🛠️ Tecnologias e Estruturas de Dados

* **Linguagem:** Java 21 (Console Application)
* **Map<String, Map<String, Integer>>:** Estrutura central que armazena o índice e a contagem de ocorrências.
* **Java Streams API:** Utilizada para ordenar o Map de resultados por relevância (value descending).
* **BufferedReader:** Leitura eficiente de arquivos I/O para não estourar a memória em grandes datasets.

## 🚀 Como Executar

### Pré-requisitos
* JDK 17 ou superior instalado.

### Passo a Passo

1. **Clone o repositório:**
   ```bash
   git clone [https://github.com/paulokksk/search-engine-core.git](https://github.com/SEU-USUARIO/search-engine-core.git)
   cd search-engine-core