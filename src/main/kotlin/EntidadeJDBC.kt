package crud
//Leonardo Gootardo - RA 60002564 / GUSTAVO MULLER - RA 60300241 / ARTUR SELK - RA 60001367 / TAINÃ - RA 60001493 / ALANA DELLANI - RA 60003777
import java.sql.Connection
import java.sql.DriverManager

class EntidadeJDBC(
    val usuario : String,
    val url : String,
    val senha : String,
) {
    fun conectarComBanco() : Connection?{
        // Quando precisa fazer algo que possa falhar
        try {
            val coneccao : Connection = DriverManager.getConnection(
                //quando a classe instanciar os atr
                this.url, this.usuario, this.senha)

            println("Conectou!")
            return coneccao
        }catch (erro : Exception) {
            println(erro.printStackTrace())
        }
        return null
    }
}