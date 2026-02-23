## 🚀 Funcionalidades

O sistema oferece módulos de CRUD (Create, Read, Update, Delete) para as seguintes entidades:

Obras de Arte: Cadastro detalhado, classificação por tipo e consultas avançadas.

Funcionários: Gestão de equipe e perfis de acesso.

Agendamentos: Controle de datas e horários para visitas guiadas ou eventos.

Categorias: Organização das obras por tipos específicos.

🛠️ Tecnologias Utilizadas
Linguagem: Java 17+

Interface Gráfica: Java Swing (GUI)

Gerenciador de Dependências: Maven

Banco de Dados: PostgreSQL (Hospedado via Aiven)

IDE Recomendada: NetBeans ou IntelliJ IDEA

🏗️ Arquitetura do Projeto
O código está organizado seguindo padrões de separação de responsabilidades:

src/main/java/Classes: Contém os modelos de dados e a lógica de conexão com o banco.

src/main/java/Formularios: Contém todas as janelas e telas da interface gráfica.

pom.xml: Arquivo de configuração do Maven para build e dependências.


Getty Images
Explorar
🔧 Como Executar
Pré-requisitos: Certifique-se de ter o JDK 17 e o Maven instalados.

Configuração do Banco:

O sistema utiliza uma conexão via JDBC.

Certifique-se de configurar as credenciais no arquivo ConectarBanco.java (utilize variáveis de ambiente para maior segurança).

Build do Projeto:

Bash

mvn clean install
Rodar a Aplicação:
Execute a classe guiPrincipal.java para abrir o menu inicial do sistema.

👨‍💻 Autor
Túlio Lima,Leandro Rabelo e Rafael Moreira
Estudante de Sistemas de Informação na Universidade Federal de Uberlândia (UFU).
