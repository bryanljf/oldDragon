package character.classe

import character.model.AtributosPersonagem

class Mago : ClassePersonagem() {
    override val nome = "Mago"
    override val dadoVida = "d4"
    override val baseAtaque = 0
    override val atributoPrincipal = "Inteligência"
    override val armadursPermitidas = listOf("Nenhuma")
    override val armasPermitidas = listOf("Adaga", "Bordão", "Dardo")
    override val jogadasProtecao = mapOf(
        "Morte" to 14,
        "Varinhas" to 11,
        "Petrificação" to 13,
        "Sopro" to 16,
        "Magias" to 12
    )

    override fun obterHabilidadesEspeciais(): List<String> {
        return listOf(
            "Magias Arcanas: conjuração de magias de mago",
            "Pesquisa Mágica: criar novos feitiços e itens",
            "Identificar Itens Mágicos: chance especial",
            "Ler Linguagens Arcanas: compreender textos mágicos",
            "Grande Restrição: poucas armas e nenhuma armadura"
        )
    }

    override fun atendeRequisitos(atributos: AtributosPersonagem): Boolean {
        return atributos.inteligencia.valor >= 9
    }
}