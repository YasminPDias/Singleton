# Padrão Singleton

**Disciplina:** Linguagens e Técnicas de Programação III (LPIII)

**Objetivo:** Estudo e implementação do Padrão de Projeto Criacional **Singleton**.

### 1.1. Problema que o Padrão Singleton Resolve

O Singleton se propõe a resolver e garantir que uma classe tenha **apenas uma única instância** durante toda a execução do sistema.

Em muitos cenários de software, ter múltiplas instâncias de uma determinada classe é indesejável, pois pode levar a:
1.  **Inconsistência de Dados:** Diferentes partes do sistema podem estar lendo e modificando estados diferentes.
2.  **Consumo Excessivo de Recursos:** Criar o mesmo objeto repetidamente (como uma conexão de banco de dados) pode ser custoso.

**Cenário em que surge a necessidade:**

A necessidade surge sempre que há um recurso ou estado **compartilhado globalmente** que precisa de um **controle centralizado** de acesso.

**Exemplos Reais de Aplicação:**

* **Sistemas de Configuração:** Um `ConfigManager` deve garantir que todas as partes do sistema acessem exatamente o mesmo conjunto de parâmetros carregados de um arquivo na inicialização. Se existirem múltiplas instâncias, cada uma pode carregar configurações distintas, causando erros e inconsistência.
* **Gerenciadores de Logs (`Logger`):** Um sistema de log precisa de uma única instância para serializar e escrever todas as mensagens de eventos em um arquivo ou console de forma sequencial e controlada, evitando que diferentes instâncias tentem escrever no mesmo recurso ao mesmo tempo.
* **Acesso Centralizado a Recursos:** Gerenciamento de um *pool* de conexões de banco de dados ou acesso a uma impressora física. O controle de acesso a esse recurso compartilhado deve ser centralizado em uma única instância para coordenar a fila e o uso.

---

### 1.2. Solução Proposta pelo Padrão Singleton

O Padrão Singleton resolve a necessidade de unicidade implementando mecanismos que controlam estritamente a instanciação da classe e fornecem um ponto de acesso bem definido.

A solução é proposta da seguinte maneira:

* **Restringir a Criação de Instâncias:** Isso é feito tornando o **construtor da classe privado**. Ao ter um construtor privado, o código externo fica impossibilitado de utilizar a palavra-chave `new` para criar instâncias da classe, forçando o uso do método de acesso controlado do Singleton.

* **Oferecer um Ponto Global e Controlado de Acesso:** A classe fornece um **método estático e público** (geralmente chamado `getInstance()`). Este é o **único caminho** para obter a instância. O método estático pode ser chamado diretamente na classe, sem a necessidade de ter uma instância dela previamente.

* **Garantir que a Instância Única seja Acessada de Forma Segura (Thread-Safety):**
    * O padrão utiliza um campo **estático e privado** (`instanciaUnica`) para armazenar a única instância criada.
    * O método `getInstance()` verifica se a instância já existe. Se não existir, ele a cria (inicialização *lazy* - preguiçosa) e a retorna. Se já existir, ele retorna a instância existente.
    * **Aprofundamento sobre *Thread-Safety***: Em ambientes multi-threaded, múltiplas *threads* podem tentar chamar o `getInstance()` simultaneamente quando a instância ainda é nula. Se isso ocorrer, pode haver a criação acidental de duas instâncias. Para garantir que apenas uma seja criada, o código de inicialização precisa ser **sincronizado** (protegido), impedindo que mais de uma *thread* execute o bloco de criação ao mesmo tempo. Isso assegura que a unicidade seja mantida em cenários de concorrência.

### 1.3. Diagrama Genérico
```mermaid 
classDiagram
    class ConfiguradorDaSala {
        -static instanciaUnica  ConfiguradorDaSala
        - ConfiguradorDaSala()
        +static getInstance()  ConfiguradorDaSala
        + getTemaPadrao()  String
        + setTemaPadrao(novoTema: String)
    }
```
