package character.classe

import character.model.AtributosPersonagem

class Guerreiro : ClassePersonagem() {
    override val nome = "Guerreiro"
    override val dadoVida = "d8"
    override val baseAtaque = 1
    override val atributoPrincipal = "Força"
    override val armadursPermitidas = listOf("Todas")
    override val armasPermitidas = listOf("Todas")
    override val jogadasProtecao = mapOf(
        "Morte" to 12,
        "Varinhas" to 13,
        "Petrificação" to 14,
        "Sopro" to 15,
        "Magias" to 16
    )

    override fun obterHabilidadesEspeciais(): List<String> {
        return listOf(
            "Especialização em Combate: melhor progressão de Base de Ataque",
            "Usar qualquer arma e armadura sem restrições",
            "Múltiplos Ataques: a partir do 7º nível contra inimigos de 1 DV",
            "Liderança: atrair seguidores em níveis altos"
        )
    }

    override fun atendeRequisitos(atributos: AtributosPersonagem): Boolean {
        return atributos.forca.valor >= 9 // Requisito mínimo típico
    }
}