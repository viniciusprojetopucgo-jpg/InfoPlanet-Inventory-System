# 🖥️ InfoPlanet - Gestão de Ativos de TI

Sistema Full Stack desenvolvido para o controle centralizado de inventário e ciclo de vida de equipamentos de tecnologia. Este projeto foi criado como parte de uma solução prática para gestão de infraestrutura, permitindo o rastreio de ativos desde a aquisição até a eventual indisponibilidade.

## 🚀 Funcionalidades
- **CRUD Completo**: Cadastro, listagem, edição e exclusão de ativos de TI.
- **Gestão de Status**: Controle visual por cores para itens *Disponíveis*, *Em Uso*, *Manutenção* e *Indisponíveis*.
- **Filtro Dinâmico**: Busca em tempo real por nome do equipamento ou tag de patrimônio.
- **Persistência em Nuvem**: Banco de dados PostgreSQL hospedado no Railway.

## 🛠️ Tecnologias Utilizadas
- **Backend**: Java 21, Spring Boot 3, Spring Data JPA.
- **Frontend**: HTML5, JavaScript (Fetch API), CSS3 (Bootstrap 5).
- **Banco de Dados**: PostgreSQL.
- **Infraestrutura**: Railway (Cloud Hosting), Git/GitHub.

## 📦 Como Executar o Projeto

### 1. Pré-requisitos
- JDK 21 ou superior.
- Maven instalado.

### 2. Configuração de Segurança
Para proteger as credenciais do banco de dados, o projeto utiliza variáveis de ambiente. Configure as seguintes chaves no seu sistema ou IDE:
- `DB_HOST`: Host do banco de dados.
- `DB_PORT`: Porta de conexão.
- `DB_USER`: Usuário do banco.
- `DB_PASSWORD`: Senha de acesso.

### 3. Rodando a Aplicação
```bash
# Clone o repositório
git clone [https://github.com/viniciusprojetopucgo-jpg/InfoPlanet-Inventory-System.git](https://github.com/viniciusprojetopucgo-jpg/InfoPlanet-Inventory-System.git)

# Entre na pasta
cd catalogo-ti

# Execute o projeto
mvn spring-boot:run