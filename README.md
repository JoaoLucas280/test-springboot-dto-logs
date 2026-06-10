# 🚗 Car CRUD API

API REST desenvolvida com Spring Boot para gerenciamento de carros.

Este projeto foi criado com o objetivo de praticar conceitos importantes do desenvolvimento backend, principalmente o uso de **DTOs (Data Transfer Objects)** e **Logs**, além da integração com banco de dados utilizando **Spring Data JPA** e **MySQL**.

---

## 🚀 Tecnologias Utilizadas

* Java
* Spring Boot
* Spring Data JPA
* MySQL
* Maven
* HeidiSQL

---

## 📂 Estrutura do Projeto

O projeto foi organizado seguindo uma arquitetura em camadas:

```text
controller
service
repository
model
dto
mapper
```

* **Controller:** recebe as requisições HTTP.
* **Service:** contém as regras de negócio.
* **Repository:** acesso aos dados.
* **Model:** entidades da aplicação.
* **DTO:** objetos de transferência de dados.
* **Mapper:** conversão entre Entity e DTO.

---

## 📋 Funcionalidades

* Cadastrar carro
* Buscar carro por ID
* Listar todos os carros
* Atualizar carro
* Remover carro

---

## 📦 Utilização de DTO

Os DTOs foram utilizados para controlar quais informações são enviadas ao cliente.

O objetivo foi simular cenários reais onde determinados atributos da entidade não devem ser expostos diretamente pela API, como informações sensíveis.

---

## 📝 Utilização de Logs

Foram implementados logs nos endpoints da aplicação para acompanhar as operações realizadas.

Exemplos:

* Cadastro de carro realizado
* Consulta de carro executada
* Atualização de registro
* Remoção de registro

Essa prática auxilia no monitoramento e depuração da aplicação.

---

## 🗄️ Banco de Dados

A persistência dos dados é realizada utilizando:

* MySQL
* Spring Data JPA
* Hibernate

O banco foi gerenciado através do HeidiSQL.

---

## 🎯 Objetivo de Aprendizado

Este projeto foi desenvolvido para consolidar conhecimentos em:

* APIs REST com Spring Boot
* DTOs
* Logs
* Spring Data JPA
* Integração com MySQL
* Arquitetura em camadas

---

[Exemplo POST]<img width="906" height="527" alt="image" src="https://github.com/user-attachments/assets/49610da4-3030-4986-8405-631b440410ea" />
![Exemplo GET]<img width="902" height="833" alt="image" src="https://github.com/user-attachments/assets/bf81fd6a-d120-47bf-a608-d6745b2a4542" />

---

## 👨‍💻 Autor

João Lucas

Estudante de Engenharia de Software | Backend Developer
