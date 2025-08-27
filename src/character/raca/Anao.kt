package character.raca

class Anao : Raca() {
    override val nome = "Anão"
    override val movimento = 6 // Mais lentos devido às pernas curtas
    override val infravisao = 18
    override val alinhamentos = listOf("Ordem", "Neutralidade") // Geralmente ordeiros
    override val modificadoresAtributos = mapOf("constituicao" to 1, "carisma" to -1)

    override fun obterHabilidadesEspeciais(): List<String> {
        return listOf(
            "Detecção de Anomalias em Pedra: 1 em 1d6 passivamente, 1-2 em 1d6 procurando",
            "Resistência à Magia: +4 contra magias que afetam a mente",
            "Resistência a Venenos: +4 contra venenos",
            "Especialista em Combate: +1 para acertar orcs, goblins, hobgoblins",
            "Resistência a Gigantes: gigantes atacam anões com -4",
            "Restrição de Armas: apenas armas pequenas e médias (armas grandes anãs contam como médias)"
        )
    }
}