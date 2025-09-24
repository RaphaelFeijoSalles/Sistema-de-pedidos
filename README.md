
---

# 📦 Sistema de Pedidos

Este projeto é uma aplicação Java simples que simula um sistema de pedidos, desenvolvido com foco em **boas práticas de programação orientada a objetos**. Ele permite cadastrar um cliente, criar um pedido com múltiplos itens e exibir um resumo detalhado com valores formatados. 

Válido ressaltar que foi criado inicialmente como exercício proposto no curso de Java completo do Nélio Alves, com um diagrama UML sugerido.
Refatorei as classes e fiz melhorias afim de fornecer maior: legibilidade, facildade de manutenção, modularizaçao e delegação de responsabilidades.

---

## ⚙️ Tecnologias e conceitos utilizados

* **Java 8+** (uso de `LocalDate` e `LocalDateTime` para manipulação de datas).
* **BigDecimal** para representar valores monetários com precisão.
* **Enum (`OrderStatus`)** para representar o estado do pedido de forma tipada.
* **Encapsulamento** com `private` + `getters`/`setters`.
* **Imutabilidade controlada** (`Collections.unmodifiableList`) para proteger a lista de itens.
* **Separação de responsabilidades**:

  * `entities` → classes de domínio.
  * `enums` → status do pedido.
  * `services` → lógica de criação do pedido.
  * `application` → ponto de entrada (`Main`).
* **StringBuilder** para melhorar eficiência em concatenações de strings.
* **Boas práticas de formatação** (datas e valores com padrão definido).

---

## 🚀 Como executar

### Pré-requisitos

* Java 8 ou superior instalado na máquina.
* Um IDE (IntelliJ, Eclipse, VS Code com extensão Java) **ou** linha de comando.

### Passos

1. Clone ou baixe este repositório.
2. Compile o projeto:

   ```bash
   javac -d out src/application/Main.java
   ```
3. Execute:

   ```bash
   java -cp out application.Main
   ```

---

## 🖥️ Funcionamento do programa

1. O usuário informa os dados do cliente (**nome, email e data de nascimento**).
2. O usuário escolhe o **status do pedido** (ex: `PROCESSING`, `DELIVERED`).
3. O usuário informa quantos itens terá o pedido.
4. Para cada item, o programa solicita **nome do produto, preço e quantidade**.
5. Ao final, o sistema exibe um **resumo completo do pedido**, com:

   * Data/hora do pedido.
   * Status formatado.
   * Dados do cliente.
   * Itens do pedido com subtotais.
   * Valor total.

---

## 🏗️ Estrutura das classes

### `Client`

Representa um cliente com:

* `name` (nome)
* `email`
* `birthDate` (`LocalDate`)

### `Product`

Representa um produto com:

* `name`
* `price` (`BigDecimal`)

### `OrderItem`

Relaciona produto + quantidade + preço unitário:

* `quantity`
* `price`
* `product`
* `getSubTotal()` → retorna o valor total do item.

### `OrderStatus` (enum)

Define os possíveis estados do pedido:

* `PENDING_PAYMENT`
* `PROCESSING`
* `SHIPPED`
* `DELIVERED`

Cada um possui uma descrição legível para exibição.

### `Order`

Representa um pedido:

* `moment` (`LocalDateTime`)
* `status` (`OrderStatus`)
* `client` (`Client`)
* Lista de itens (`OrderItem`)
* `addItem` / `removeItem`
* `total()` → calcula valor total.
* `toString()` → gera resumo formatado do pedido.

### `OrderService`

Classe de serviço que interage com o usuário:

* Lê dados do cliente.
* Lê status do pedido.
* Lê itens do pedido.
* Retorna um objeto `Order` pronto.

### `Main`

Classe principal que inicializa o programa:

* Configura o `Scanner` e locale.
* Chama `OrderService` para criar um pedido.
* Exibe o resumo final no console.

---

## 📄 Exemplo de uso

**Entrada**:

```
Enter client data:
Name: Alex Green
Email: alex@gmail.com
Birth date (DD/MM/YYYY): 15/03/1985
Enter order data:
Status: processing
How many items to this order? 2
Enter #1 item data:
Product name: TV
Product price: 1000.00
Quantity: 1
Enter #2 item data:
Product name: Mouse
Product price: 40.00
Quantity: 2
```

**Saída**:

```
ORDER SUMMARY:
Order moment: 23/09/2025 20:30:45
Order status: Processando
Client: Alex Green (15/03/1985) - alex@gmail.com
Order items:
TV, $1000.00, Quantity: 1, Subtotal: $1000.00
Mouse, $40.00, Quantity: 2, Subtotal: $80.00
Total price: $1080.00
```

---
