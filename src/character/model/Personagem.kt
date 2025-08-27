package character.model

import character.classe.ClassePersonagem
import character.raca.*

class Personagem(
    val nome: String,
    val raca: Raca,
    val classe: ClassePersonagem,
    atributosBase: AtributosPersonagem
) {

    val atributos: AtributosPersonagem = raca.aplicarModificadores(atributosBase)
    val pontosVida: Int = classe.calcularPontosVidaIniciais(atributos.constituicao.modificador)
    val classeArmadura: Int = 10 + atributos.destreza.modificador
    val baseAtaqueTotal: Int = classe.baseAtaque + when(classe.atributoPrincipal) {
        "Força" -> atributos.forca.modificador
        "Destreza" -> atributos.destreza.modificador
        else -> 0
    }

    val jogadasProtecaoFinais: Map<String, Int> = classe.jogadasProtecao.mapValues { (tipo, valor) ->
        when (tipo) {
            "Morte", "Petrificação" -> valor + atributos.constituicao.modificador
            "Varinhas", "Sopro" -> valor + atributos.destreza.modificador
            "Magias" -> valor + atributos.sabedoria.modificador
            else -> valor
        }
    }

    fun isValido(): Boolean {
        return classe.atendeRequisitos(atributos)
    }

    fun idiomasAdicionais(): Int {
        return maxOf(0, atributos.inteligencia.modificador)
    }

    fun magiasAdicionais(): Int {
        return when (classe.nome) {
            "Mago" -> maxOf(0, atributos.inteligencia.modificador)
            "Clérigo" -> maxOf(0, atributos.sabedoria.modificador)
            else -> 0
        }
    }

    fun exibirFicha(): String {
        return """
            ====== FICHA DE PERSONAGEM - OLD DRAGON ======
            
            Nome: $nome
            Raça: ${raca.nome}
            Classe: ${classe.nome}
            
            === ATRIBUTOS ===
            ${atributos}
            
            === CARACTERÍSTICAS ===
            Pontos de Vida: $pontosVida
            Classe de Armadura: $classeArmadura  
            Base de Ataque: +$baseAtaqueTotal
            Movimento: ${raca.movimento}m por rodada
            ${if (raca.infravisao > 0) "Infravisão: ${raca.infravisao}m" else "Sem Infravisão"}
            
            === JOGADAS DE PROTEÇÃO ===
            ${jogadasProtecaoFinais.entries.joinToString("\n            ") { "${it.key}: ${it.value}" }}
            
            === HABILIDADES ESPECIAIS ===
            Raça: ${raca.obterHabilidadesEspeciais().joinToString("\n            - ", "- ")}
            
            Classe: ${classe.obterHabilidadesEspeciais().joinToString("\n            - ", "- ")}
            
            === INFORMAÇÕES ADICIONAIS ===
            Idiomas Adicionais: ${idiomasAdicionais()}
            ${if (magiasAdicionais() > 0) "Magias Adicionais por Dia: ${magiasAdicionais()}" else ""}
            Alinhamentos Permitidos: ${raca.alinhamentos.joinToString(", ")}
            
            === EQUIPAMENTOS PERMITIDOS ===
            Armaduras: ${classe.armadursPermitidas.joinToString(", ")}
            Armas: ${classe.armasPermitidas.joinToString(", ")}
            
            Personagem ${if (isValido()) "VÁLIDO" else "INVÁLIDO - não atende aos requisitos da classe"}
            
            ============================================
        """.trimIndent()
    }
}