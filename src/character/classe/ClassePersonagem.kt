package character.classe

import character.model.AtributosPersonagem

abstract class ClassePersonagem {
    abstract val nome: String
    abstract val dadoVida: String
    abstract val baseAtaque: Int
    abstract val atributoPrincipal: String
    abstract val armadursPermitidas: List<String>
    abstract val armasPermitidas: List<String>

    abstract val jogadasProtecao: Map<String, Int>

    abstract fun obterHabilidadesEspeciais(): List<String>

    abstract fun atendeRequisitos(atributos: AtributosPersonagem): Boolean

    fun calcularPontosVidaIniciais(modificadorConstituicao: Int): Int {
        val dadoBase = when (dadoVida) {
            "d4" -> 4
            "d6" -> 6
            "d8" -> 8
            "d10" -> 10
            "d12" -> 12
            else -> 6
        }
        return (dadoBase + modificadorConstituicao).coerceAtLeast(1)
    }

    override fun toString(): String {
        return """
            Classe: $nome
            Dado de Vida: $dadoVida
            Base de Ataque: +$baseAtaque
            Atributo Principal: $atributoPrincipal
            Armaduras Permitidas: ${armadursPermitidas.joinToString(", ")}
            Armas Permitidas: ${armasPermitidas.joinToString(", ")}
            Jogadas de Proteção: ${jogadasProtecao.entries.joinToString { "${it.key}: ${it.value}" }}
            Habilidades Especiais: ${obterHabilidadesEspeciais().joinToString(", ")}
        """.trimIndent()
    }
}