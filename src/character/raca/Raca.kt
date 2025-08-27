package character.raca

import character.model.AtributosPersonagem

abstract class Raca {
    abstract val nome: String
    abstract val movimento: Int // metros por rodada
    abstract val infravisao: Int // metros de alcance da infravisão (0 se não possui)
    abstract val alinhamentos: List<String> // alinhamentos permitidos
    abstract val modificadoresAtributos: Map<String, Int> // modificadores nos atributos

    abstract fun obterHabilidadesEspeciais(): List<String>

    fun aplicarModificadores(atributos: AtributosPersonagem): AtributosPersonagem {
        atributos.aplicarModificadoresRaciais(modificadoresAtributos)
        return atributos
    }

    override fun toString(): String {
        return """
            Raça: $nome
            Movimento: ${movimento}m
            Infravisão: ${if (infravisao > 0) "${infravisao}m" else "Não possui"}
            Alinhamentos: ${alinhamentos.joinToString(", ")}
            Modificadores: ${modificadoresAtributos.entries.joinToString { "${it.key}: ${if (it.value >= 0) "+" else ""}${it.value}" }}
            Habilidades Especiais: ${obterHabilidadesEspeciais().joinToString(", ")}
        """.trimIndent()
    }
}