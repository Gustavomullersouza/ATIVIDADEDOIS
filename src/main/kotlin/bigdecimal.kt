import java.math.BigDecimal
import java.sql.Connection

// Supondo a entidade CaixaDAgua simplificada
data class CaixaDAgua(
    val preco: BigDecimal
)

fun cadastrarPreco(preco: BigDecimal) {
    val banco = conectar.conectarComBanco()!!

    val sqlInsert = "INSERT INTO CaixaDAgua (preco) VALUES (?)"
    val stmt = banco.prepareStatement(sqlInsert)
    stmt.setBigDecimal(1, preco)
    stmt.executeUpdate()

    println("Preço cadastrado: $preco")
    banco.close()
}

fun consultarPreco(id: Int): String? {
    val banco = conectar.conectarComBanco()!!

    val sqlSelect = "SELECT preco FROM CaixaDAgua WHERE id = ?"
    val stmt = banco.prepareStatement(sqlSelect)
    stmt.setInt(1, id)

    val rs = stmt.executeQuery()
    val precoStr: String? = if (rs.next()) {
        val precoBD = rs.getBigDecimal("preco")
        precoBD.toPlainString() // converte BigDecimal para String sem notação científica
    } else {
        null
    }

    banco.close()
    return precoStr
}

// Exemplo de uso:

fun main() {
    // Cadastra preço
    cadastrarPreco(BigDecimal("1234.56"))

    // Consulta preço pelo id 1
    val precoString = consultarPreco(1)
    println("Preço consultado: $precoString")
}
