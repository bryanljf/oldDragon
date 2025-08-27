package character.service

import character.classe.*
import character.distribuicao.*
import character.model.*
import character.raca.*


class GeradorPersonagem {

    private val metodosDisponiveis = listOf(
        MetodoClassico(),
        MetodoAventureiro(),
        MetodoHeroico()
    )

    private val racasDisponiveis = listOf(
        Humano(),
        Elfo(),
        Anao(),
        Halfling()
    )

    private val classesDisponiveis = listOf(
        Guerreiro(),
        Clerigo(),
        Mago(),
        Ladrao()
    )

    fun listarMetodos(): String {
        return metodosDisponiveis.mapIndexed { index, metodo ->
            "${index + 1}. ${metodo.nome}: ${metodo.descricao}"
        }.joinToString("\n")
    }

    fun listarRacas(): String {
        return racasDisponiveis.mapIndexed { index, raca ->
            "${index + 1}. ${raca.nome}\n   - Movimento: ${raca.movimento}m, Infravisão: ${if (raca.infravisao > 0) "${raca.infravisao}m" else "Não"}\n   - Modificadores: ${if (raca.modificadoresAtributos.isEmpty()) "Nenhum" else raca.modificadoresAtributos.entries.joinToString { "${it.key}: ${if (it.value >= 0) "+" else ""}${it.value}" }}\n   - Habilidades: ${raca.obterHabilidadesEspeciais().take(2).joinToString(", ")}..."
        }.joinToString("\n\n")
    }

    fun listarClasses(): String {
        return classesDisponiveis.mapIndexed { index, classe ->
            "${index + 1}. ${classe.nome}\n   - Dado de Vida: ${classe.dadoVida}, Atributo Principal: ${classe.atributoPrincipal}\n   - Armaduras: ${classe.armadursPermitidas.take(2).joinToString(", ")}${if (classe.armadursPermitidas.size > 2) "..." else ""}\n   - Habilidades: ${classe.obterHabilidadesEspeciais().take(2).joinToString(", ")}..."
        }.joinToString("\n\n")
    }

    fun criarPersonagem(
        nome: String,
        indiceMetodo: Int,
        indiceRaca: Int,
        indiceClasse: Int
    ): Personagem? {

        try {
            val metodo = metodosDisponiveis[indiceMetodo - 1]
            val raca = racasDisponiveis[indiceRaca - 1]
            val classe = classesDisponiveis[indiceClasse - 1]

            println("Gerando atributos usando método: ${metodo.nome}")
            val atributos = metodo.gerarAtributos()

            println("\nAtributos base gerados:")
            println(atributos)

            val personagem = Personagem(nome, raca, classe, atributos)

            println("\nPersonagem criado:")
            if (!personagem.isValido()) {
                println("ATENÇÃO: Personagem não atende aos requisitos mínimos da classe ${classe.nome}!")
                println("Requisito: ${classe.atributoPrincipal} >= 9")
            }

            return personagem

        } catch (e: IndexOutOfBoundsException) {
            println("Erro: Índice inválido fornecido")
            return null
        }
    }

    fun criarPersonagemAleatorio(nome: String): Personagem {
        val metodoAleatorio = metodosDisponiveis.random()
        val racaAleatoria = racasDisponiveis.random()
        val classeAleatoria = classesDisponiveis.random()

        println("Criando personagem aleatório:")
        println("Método: ${metodoAleatorio.nome}")
        println("Raça: ${racaAleatoria.nome}")
        println("Classe: ${classeAleatoria.nome}")
        println()

        val atributos = metodoAleatorio.gerarAtributos()
        return Personagem(nome, racaAleatoria, classeAleatoria, atributos)
    }

    fun exibirGuiaCompleto(): String {
        return """
            ================ GUIA DE CRIAÇÃO DE PERSONAGENS - OLD DRAGON ================
            
            Para criar um personagem, você precisa seguir estes passos:
            
            1. ESCOLHER MÉTODO DE DISTRIBUIÇÃO DE ATRIBUTOS:
            ${listarMetodos()}
            
            2. ESCOLHER UMA RAÇA:
            ${listarRacas()}
            
            3. ESCOLHER UMA CLASSE:
            ${listarClasses()}
            
            OBSERVAÇÕES IMPORTANTES:
            - Cada classe tem requisitos mínimos de atributos
            - Modificadores raciais são aplicados automaticamente
            - Algumas raças têm restrições de alinhamento
            - Habilidades especiais são ativadas automaticamente
            
            ========================================================================
        """.trimIndent()
    }
}