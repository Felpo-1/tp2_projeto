# Employee Management API - Camada de Persistência com Histórico

Este projeto demonstra a implementação de uma camada de persistência avançada utilizando **Spring Data JPA** e **Spring Data Envers** para auditoria e controle de histórico de dados de funcionários.

## Design da Camada de Persistência
A aplicação foi desenvolvida utilizando a arquitetura clássica em camadas:
- **Entity (`Employee`)**: Modelo de dados mapeado com `@Entity`. Inclui as anotações do Jakarta Validation (`@NotBlank`, `@Size`) para garantir a integridade dos dados e o isolamento do domínio adequado. A anotação `@Audited` do Envers foi adicionada para habilitar o rastreamento do histórico de alterações.
- **Repository (`EmployeeRepository`)**: Estende `JpaRepository` para fornecer o CRUD padrão e `RevisionRepository` para acessar as informações de histórico das entidades (Revisões).
- **Service (`EmployeeService`)**: Encapsula as regras de negócio e manipula os dados interagindo com o Repositório.
- **Controller (`EmployeeController`)**: Expõe as funcionalidades através de endpoints REST, validando a entrada com `@Valid`.

## Modelo de Dados
A entidade principal do sistema é o `Employee`, que possui as seguintes propriedades:
- `id` (Long): Identificador único (Gerado automaticamente).
- `name` (String): Nome do funcionário (Obrigatório, entre 2 e 100 caracteres).
- `department` (String): Departamento onde atua (Obrigatório, entre 2 e 100 caracteres).
- `position` (String): Cargo atual (Obrigatório, entre 2 e 50 caracteres).

## Funcionalidades e Exemplos de Uso

A aplicação expõe os seguintes endpoints:

### 1. Cadastrar um Funcionário (Create)
**POST** `/employees`
```json
{
  "name": "Ana Silva",
  "department": "IT",
  "position": "Developer"
}
```

### 2. Listar todos (Read)
**GET** `/employees`

### 3. Buscar por ID (Read)
**GET** `/employees/{id}`

### 4. Atualizar (Update)
**PUT** `/employees/{id}`
```json
{
  "name": "Ana Silva",
  "department": "IT",
  "position": "Senior Developer"
}
```

### 5. Deletar (Delete)
**DELETE** `/employees/{id}`

### 6. Histórico de Dados (Auditoria)
**GET** `/employees/{id}/history`
Retorna uma lista com todas as versões (revisões) passadas da entidade `Employee`. Esta funcionalidade permite rastrear exatamente o que e quando foi alterado. Cada vez que uma operação de salvamento ou atualização ocorre na entidade, uma nova revisão é inserida automaticamente nas tabelas `revinfo` e `employee_aud`.

## Testes
Os testes automatizados foram construídos utilizando `@DataJpaTest` combinados com as configurações de Auditoria. Eles podem ser rodados via Maven para garantir a corretude das operações de CRUD e da captura de histórico de dados.
```bash
mvn clean test
```
