import character.distribuicao.*
import character.model.Atributo
import character.model.AtributosPersonagem
import character.service.GeradorPersonagem
import java.util.Scanner

fun main() {
    val scanner = Scanner(System.`in`)
    val gerador = GeradorPersonagem()

    println("CRIADOR DE PERSONAGENS - OLD DRAGON RPG")
    println("========================================")

    var continuar = true

    while (continuar) {
        exibirMenuPrincipal()

        when (lerOpcao(scanner)) {
            1 -> criarPersonagemInterativo(scanner, gerador)
            2 -> criarPersonagemAleatorio(scanner, gerador)
            3 -> exibirGuiaCompleto(gerador)
            4 -> {
                println("\nSaindo...")
                continuar = false
            }
            else -> println("\nOpcao invalida! Tente novamente.")
        }

        if (continuar) {
            println("\nPressione enter para continuar...")
            scanner.nextLine()
        }
    }

    scanner.close()
}

fun exibirMenuPrincipal() {
    println("\n" + "=".repeat(50))
    println("MENU PRINCIPAL:")
    println("1. Criar Personagem (Modo Interativo)")
    println("2. Gerar Personagem Aleatorio")
    println("3. Guia Completo de Criacao")
    println("4. Sair")
    println("=".repeat(50))
    print("Escolha uma opcao (1-4): ")
}

fun lerOpcao(scanner: Scanner): Int {
    return try {
        val input = scanner.nextLine()
        input.toInt()
    } catch (e: NumberFormatException) {
        -1
    }
}

fun criarPersonagemInterativo(scanner: Scanner, gerador: GeradorPersonagem) {
    println("\nCRIACAO INTERATIVA DE PERSONAGEM")
    println("================================")

    print("\nDigite o nome do seu personagem: ")
    val nome = scanner.nextLine().trim().ifEmpty { "Aventureiro Sem Nome" }

    println("\nMETODOS DE DISTRIBUICAO DE ATRIBUTOS:")
    println(gerador.listarMetodos())

    var metodo = 0
    while (metodo !in 1..3) {
        print("\nEscolha o metodo (1-3): ")
        metodo = try {
            scanner.nextLine().toInt()
        } catch (e: NumberFormatException) {
            0
        }
        if (metodo !in 1..3) {
            println("Opcao invalida! Escolha entre 1 e 3.")
        }
    }

    println("\nRACAS DISPONIVEIS:")
    println(gerador.listarRacas())

    var raca = 0
    while (raca !in 1..4) {
        print("\nEscolha a raca (1-4): ")
        raca = try {
            scanner.nextLine().toInt()
        } catch (e: NumberFormatException) {
            0
        }
        if (raca !in 1..4) {
            println("Opcao invalida! Escolha entre 1 e 4.")
        }
    }

    println("\nCLASSES DISPONIVEIS:")
    println(gerador.listarClasses())

    var classe = 0
    while (classe !in 1..4) {
        print("\nEscolha a classe (1-4): ")
        classe = try {
            scanner.nextLine().toInt()
        } catch (e: NumberFormatException) {
            0
        }
        if (classe !in 1..4) {
            println("Opcao invalida! Escolha entre 1 e 4.")
        }
    }

    println("\nGerando personagem...")
    val personagem = gerador.criarPersonagem(nome, metodo, raca, classe)

    if (personagem != null) {
        println("\nPersonagem criado com sucesso!")
        println(personagem.exibirFicha())

        if (!personagem.isValido()) {
            println("\nATENCAO: Este personagem nao atende aos requisitos minimos!")
            println("Deseja tentar novamente com outros atributos? (s/n)")
            val resposta = scanner.nextLine().lowercase()
            if (resposta == "s" || resposta == "sim") {
                criarPersonagemInterativo(scanner, gerador)
            }
        }
    } else {
        println("\nErro ao criar personagem. Tente novamente.")
    }
}

fun criarPersonagemAleatorio(scanner: Scanner, gerador: GeradorPersonagem) {
    println("\nGERACAO ALEATORIA DE PERSONAGEM")
    println("===============================")

    print("\nDigite o nome do personagem (ou pressione ENTER para nome aleatorio): ")
    val nomeInput = scanner.nextLine().trim()

    val nomesAleatorios = listOf(
        "Thorin Pedrapunho", "Elara Ventolâmina", "Magnus Forjaferro", "Lyralei Folhasombra",
        "Grimjaw Martelo-Negro", "Seraphina Luaverde", "Borin Barbaferro", "Nimble Dedosligeiros",
        "Gandara Lamacerta", "Pip Saltitante", "Ragnar Quebra-Ossos", "Luna Cantamagia"
    )

    val nome = nomeInput.ifEmpty { nomesAleatorios.random() }

    println("\nGerando personagem aleatorio...")

    val personagem = gerador.criarPersonagemAleatorio(nome)

    println("\nPersonagem aleatorio gerado!")
    println(personagem.exibirFicha())
}

fun exibirGuiaCompleto(gerador: GeradorPersonagem) {
    println("\nGUIA COMPLETO DE CRIACAO")
    println("========================")

    println(gerador.exibirGuiaCompleto())
}

fun AtributosPersonagem.copy(): AtributosPersonagem {
    return AtributosPersonagem(
        forca = Atributo(forca.valor),
        destreza = Atributo(destreza.valor),
        constituicao = Atributo(constituicao.valor),
        inteligencia = Atributo(inteligencia.valor),
        sabedoria = Atributo(sabedoria.valor),
        carisma = Atributo(carisma.valor)
    )
}