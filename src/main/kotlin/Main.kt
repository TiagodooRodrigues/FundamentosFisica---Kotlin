import kotlin.math.*
fun main(args: Array<String>) {
    // Definir Tamanho do Grafico

    var ciclo = true
    var ciclo2 = true
    println(
        """Enunciado:
No ano de 2050 cientistas portugueses descobrem um novo planeta (com uma aceleração da gravidade duas vezes superior à do planeta Terra).
Para assinalar o feito histórico, o primeiro português a chegar a esse planeta decide chutar uma bola que terá um alcance máximo de 100m.
Qual deverá ser a velocidade inicial, a altura e o ângulo acima da horizontal quando se chuta a bola, para atingir esse alcance em dois segundos?"""
    )
    print('\n')
    do {
        ciclo2 = true
        val larguraGrafico = 60
        val alturaGrafico = 60
        var grafico = Chart(larguraGrafico, alturaGrafico)
        println("Introduza o Alcance maximo em metros")
        var alcance = readLine()!!.toDouble()
        println("Introduza o tempo decorrido ate antigir o alcance ")
        var tempovoo = readLine()!!.toDouble()
        var alturainicial = 0.0
        var posicaoinicial = 0.0
        var Vox = alcance / tempovoo
        var Voy = (10 * tempovoo.pow(2)) / tempovoo  // Gravidade do Novo Planete 2x da Terra
        var calculoangulo = tan(Voy / Vox) // Descobrir angulo ( fica em radiano)
        var angulograus = (calculoangulo * 180) / PI // Converter para Graus .. Angulo Inicial
        var velocidadeinicial = Vox / cos(calculoangulo) // Velocidade Inicial
        println("A velocidade inicial será de $velocidadeinicial m/s")
        println("A altura inicial será de $alturainicial m")
        println("O angulo inicial será de $angulograus graus ")
        var tempo = 0.0
        while (ciclo2) {
            var x = posicaoinicial + (Vox * tempo)
            var y = alturainicial + (Voy * tempo) - (10 * tempo.pow(2))
            grafico.ponto(x, y)
            tempo += 0.01
            if (tempo > tempovoo) {
                ciclo2 = false
            }
        }
        // mando desenhar o gráfico com os pontos previamente introduzidos
        grafico.draw()
        do {
            var ciclo3 = true
            println("Pretende outro grafico (S/N)")
            var repeticao = readLine()!!.toString()
            when (repeticao) {
                "S", "s" -> {
                    ciclo3 = false
                    ciclo = true
                }
                "N", "n" -> {
                    ciclo3 = false
                    ciclo = false
                }
                else -> println("Introduza uma resposta valida")
            }
        } while (ciclo3)

    } while (ciclo)
}

// acaba o grafico quando x e y forem 0