package character.raca

class Elfo : Raca() {
    override val nome = "Elfo"
    override val movimento = 9
    override val infravisao = 18 // 18 metros
    override val alinhamentos = listOf("Ordem", "Caos") // Não podem ser neutros
    override val modificadoresAtributos = mapOf("destreza" to 1, "constituicao" to -1)

    override fun obterHabilidadesEspeciais(): List<String> {
        return listOf(
            "Detecção de Portas Secretas: 1 em 1d6 passivamente, 1-2 em 1d6 procurando",
            "Resistência à Magia: +2 contra magias de encantamento",
            "Afinidade com Arcos: bônus de +1 em ataques com arcos",
            "Limitação: Máximo d6 de Dados de Vida independente da classe"
        )
    }
}