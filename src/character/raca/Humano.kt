package character.raca

class Humano : Raca() {
    override val nome = "Humano"
    override val movimento = 9
    override val infravisao = 0
    override val alinhamentos = listOf("Ordem", "Neutralidade", "Caos")
    override val modificadoresAtributos = emptyMap<String, Int>() // Humanos escolhem +1/-1 durante criação

    override fun obterHabilidadesEspeciais(): List<String> {
        return listOf(
            "Aprendizado: +10% em toda experiência recebida",
            "Adaptabilidade: +1 em uma Jogada de Proteção à escolha",
            "Versátil: pode escolher +1 em um atributo e -1 em outro"
        )
    }
}