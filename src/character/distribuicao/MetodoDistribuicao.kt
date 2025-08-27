package character.distribuicao

import character.model.Atributo
import character.model.AtributosPersonagem
import kotlin.random.Random

interface MetodoDistribuicao {
    fun gerarAtributos(): AtributosPersonagem
    val nome: String
    val descricao: String
}

class MetodoClassico : MetodoDistribuicao {
    override val nome = "Clássico"
    override val descricao = "Role 3d6 seis vezes na ordem: Força, Destreza, Constituição, Inteligência, Sabedoria, Carisma"

    override fun gerarAtributos(): AtributosPersonagem {
        return AtributosPersonagem(
            forca = Atributo(rolar3d6()),
            destreza = Atributo(rolar3d6()),
            constituicao = Atributo(rolar3d6()),
            inteligencia = Atributo(rolar3d6()),
            sabedoria = Atributo(rolar3d6()),
            carisma = Atributo(rolar3d6())
        )
    }

    private fun rolar3d6(): Int = (1..3).sumOf { Random.nextInt(1, 7) }
}

class MetodoAventureiro : MetodoDistribuicao {
    override val nome = "Aventureiro"
    override val descricao = "Role 3d6 seis vezes e distribua os valores nos atributos como desejar"

    override fun gerarAtributos(): AtributosPersonagem {
        val valores = mutableListOf<Int>()
        repeat(6) {
            valores.add(rolar3d6())
        }

        println("Valores gerados: ${valores.joinToString(", ")}")
        println("\nAgora distribua estes valores nos atributos:")
        println("1. Força")
        println("2. Destreza")
        println("3. Constituição")
        println("4. Inteligência")
        println("5. Sabedoria")
        println("6. Carisma")

        val atributosDistribuidos = IntArray(6)
        val valoresDisponiveis = valores.toMutableList()

        for (i in 1..6) {
            val nomeAtributo = when (i) {
                1 -> "Força"
                2 -> "Destreza"
                3 -> "Constituição"
                4 -> "Inteligência"
                5 -> "Sabedoria"
                6 -> "Carisma"
                else -> ""
            }

            println("\nValores disponíveis: ${valoresDisponiveis.joinToString(", ")}")
            print("Escolha um valor para $nomeAtributo: ")

            var valorEscolhido: Int
            do {
                val entrada = readLine() ?: "0"
                valorEscolhido = entrada.toIntOrNull() ?: 0

                if (valorEscolhido !in valoresDisponiveis) {
                    println("Valor inválido! Escolha um dos valores disponíveis: ${valoresDisponiveis.joinToString(", ")}")
                    print("Escolha um valor para $nomeAtributo: ")
                }
            } while (valorEscolhido !in valoresDisponiveis)

            atributosDistribuidos[i - 1] = valorEscolhido
            valoresDisponiveis.remove(valorEscolhido)
            println("$nomeAtributo = $valorEscolhido")
        }

        return AtributosPersonagem(
            forca = Atributo(atributosDistribuidos[0]),
            destreza = Atributo(atributosDistribuidos[1]),
            constituicao = Atributo(atributosDistribuidos[2]),
            inteligencia = Atributo(atributosDistribuidos[3]),
            sabedoria = Atributo(atributosDistribuidos[4]),
            carisma = Atributo(atributosDistribuidos[5])
        )
    }

    private fun rolar3d6(): Int = (1..3).sumOf { Random.nextInt(1, 7) }
}
class MetodoHeroico : MetodoDistribuicao {
    override val nome = "Heroico"
    override val descricao = "Role 4d6 eliminando o menor resultado seis vezes e distribua como desejar"

    override fun gerarAtributos(): AtributosPersonagem {
        val valores = mutableListOf<Int>()
        repeat(6) {
            valores.add(rolar4d6DescartarMenor())
        }
        valores.sortDescending()

        println("Valores gerados (método heroico): ${valores.joinToString(", ")}")

        return AtributosPersonagem(
            forca = Atributo(valores[3]),
            destreza = Atributo(valores[2]),
            constituicao = Atributo(valores[1]),
            inteligencia = Atributo(valores[0]),
            sabedoria = Atributo(valores[4]),
            carisma = Atributo(valores[5])
        )
    }

    private fun rolar4d6DescartarMenor(): Int {
        val dados = (1..4).map { Random.nextInt(1, 7) }.sorted()
        return dados.drop(1).sum()
    }
}