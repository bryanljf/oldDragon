package character.raca

class Halfling : Raca() {
    override val nome = "Halfling"
    override val movimento = 6
    override val infravisao = 0
    override val alinhamentos = listOf("Ordem", "Neutralidade") // Raramente caóticos
    override val modificadoresAtributos = mapOf("destreza" to 1, "forca" to -1)

    override fun obterHabilidadesEspeciais(): List<String> {
        return listOf(
            "Furtividade Natural: esconder-se com 1-2 em 1d6",
            "Precisão com Projéteis: +1 para acertar com fundas e arcos",
            "Resistência à Magia: +4 contra magias que afetam a mente",
            "Resistência a Venenos: +4 contra venenos",
            "Bônus de Classe de Armadura: +2 CA contra criaturas maiores que humanos",
            "Talento Ladrão: se for Ladrão, +1 adicional em Furtividade"
        )
    }
}