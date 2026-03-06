Feature: Remover curso da visão do usuário

  Scenario: Remover "Mindful Course Creation" e validar em Removed from view
    Given que o usuário acessa a página de login
    When ele informa o usuário "teacher" e senha "moodle25"
    And clica no botão de login
    When filtra os cursos por "All"
    And clica nos três pontinhos do curso "Mindful Course Creation"
    And descarta a mensagem "Mude sua senha" se aparecer
    And clica nos três pontinhos do curso "Mindful Course Creation"
    And escolhe a opção "Remove from view"
    And filtra os cursos por "Removed from view"
    Then o sistema deve exibir o curso "Mindful Course Creation" na lista