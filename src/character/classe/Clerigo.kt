package character.classe

import character.model.AtributosPersonagem

class Clerigo : ClassePersonagem() {
    override val nome = "Clérigo"
    override val dadoVida = "d6"
    override val baseAtaque = 0
    override val atributoPrincipal = "Sabedoria"
    override val armadursPermitidas = listOf("Todas exceto placas")
    override val armasPermitidas = listOf("Apenas armas de impacto (não cortantes)")
    override val jogadasProtecao = mapOf(
        "Morte" to 11,
        "Varinhas" to 12,
        "Petrificação" to 14,
        "Sopro" to 16,
        "Magias" to 15
    )

    override fun obterHabilidadesEspeciais(): List<String> {
        return listOf(
            "Magias Divinas: conjuração de magias clericais",
            "Expulsar Mortos-vivos: afastar ou destruir mortos-vivos",
            "Curar pela Imposição de Mãos: 1 PV por nível, 1x por dia",
            "Proteção Divina: bônus em algumas situações",
            "Restrição: não pode usar armas cortantes"
        )
    }

    override fun atendeRequisitos(atributos: AtributosPersonagem): Boolean {
        return atributos.sabedoria.valor >= 9
    }
}