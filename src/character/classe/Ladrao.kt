package character.classe

import character.model.AtributosPersonagem

class Ladrao : ClassePersonagem() {
    override val nome = "Ladrão"
    override val dadoVida = "d4"
    override val baseAtaque = 0
    override val atributoPrincipal = "Destreza"
    override val armadursPermitidas = listOf("Couro", "Couro batido")
    override val armasPermitidas = listOf("Armas pequenas e médias")
    override val jogadasProtecao = mapOf(
        "Morte" to 13,
        "Varinhas" to 14,
        "Petrificação" to 12,
        "Sopro" to 16,
        "Magias" to 15
    )

    override fun obterHabilidadesEspeciais(): List<String> {
        return listOf(
            "Habilidades de Ladrão: escalar, esconder, mover silenciosamente",
            "Encontrar/Desarmar Armadilhas: detectar e desativar",
            "Abrir Fechaduras: forçar fechaduras e cadeados",
            "Furtar: roubar itens sem ser notado",
            "Ataque pelas Costas: dano extra quando surpreende",
            "Ler Linguagens: decifrar textos em idiomas desconhecidos (a partir do 4º nível)"
        )
    }

    override fun atendeRequisitos(atributos: AtributosPersonagem): Boolean {
        return atributos.destreza.valor >= 9
    }
}