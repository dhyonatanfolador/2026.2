//classe de gravação de logs que ilustra como gravar arquivos em Java
package colege.algoritmos_programacao.aula9;

import java.io.IOException;
import java.nio.file.*; //esse é o pacote com funções que fazem a manipulação dos dados para gravação
import java.time.LocalDateTime; //para obter a hora
import java.time.format.DateTimeFormatter; //para formatar a hora

public class LogUtil {
    private static final Path ARQUIVO = Path.of("operacoes.log"); //aode irá gravar - raiz do projeto
    //uso a classe formatadora de datas para obter a data no formato BR
    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

       //registro de logs
    public static void registrar(String operacao, String resultado, String detalhe) {
        String linha = LocalDateTime.now().format(FORMATO) + " | " + operacao
                + " | " + resultado + " | " + detalhe.replaceAll("[\\r\\n]", " ")
                + System.lineSeparator();
        try {
            //gravação em si
            Files.writeString(ARQUIVO, linha, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            System.err.println("ATENÇÃO: não foi possível gravar o log: " + e.getMessage());
        }
    }
}
