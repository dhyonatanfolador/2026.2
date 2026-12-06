//DAO - Data Access Object - classe de serialização e desserialização de dados
package colege.algoritmos_programacao.aula9;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class VeiculoDAO {
    private final Path arquivo = Path.of("veiculos.dat");
    private List<Veiculo> veiculos;

    public VeiculoDAO() throws IOException, ClassNotFoundException {
        veiculos = new ArrayList<>();
        if (Files.notExists(arquivo)) return;
        try (ObjectInputStream entrada = new ObjectInputStream(Files.newInputStream(arquivo))) {
            // Carregar somente arquivos locais produzidos por esta aplicação.
            entrada.setObjectInputFilter(ObjectInputFilter.Config.createFilter(
                    "maxdepth=10;maxrefs=100000;maxbytes=20000000;java.util.ArrayList;java.lang.Object;java.lang.String;br.edu.veiculos.Veiculo;!*"));
            //o objeto serializado precisa ser uma lista de veículos...
            Object dados = entrada.readObject();
            if (!(dados instanceof List<?> lista)) throw new IOException("Arquivo inválido.");
            for (Object item : lista) {
                if (!(item instanceof Veiculo v)) throw new IOException("Objeto inválido.");
                veiculos.add(v);
            }
        }
    }

        //salvar "grava" no arquivo, ou seja, serializa
    private void salvar(List<Veiculo> novos) throws IOException {
        Path temp = Files.createTempFile(arquivo.toAbsolutePath().getParent(), "veiculos-", ".tmp");
        try {
            try (ObjectOutputStream saida = new ObjectOutputStream(Files.newOutputStream(temp))) {
                saida.writeObject(novos);
            }
            Files.move(temp, arquivo, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            veiculos = novos;
        } finally {
            Files.deleteIfExists(temp);
        }
    }
    
    //-------------------------------- DEMAIS OPERAÇÕES DO CRUD ---------------------------------
    private int localizar(String placa) {
        for (int i = 0; i < veiculos.size(); i++)
            if (veiculos.get(i).getPlaca().equalsIgnoreCase(placa.trim())) return i;
        return -1; //não encontrou o veículo na lista carregada do arquivo
    }

    public boolean cadastrar(Veiculo v) throws IOException {
        if (localizar(v.getPlaca()) >= 0) {
            LogUtil.registrar("CREATE", "FALHA", "Placa duplicada: " + v.getPlaca());
            return false;
        }
        List<Veiculo> novos = new ArrayList<>(veiculos);
        novos.add(v);
        return persistir("CREATE", novos, v.toString());
    }

    public Optional<Veiculo> consultar(String placa) {
        int i = localizar(placa);
        LogUtil.registrar("READ", i >= 0 ? "SUCESSO" : "NÃO ENCONTRADO", placa);
        return i >= 0 ? Optional.of(veiculos.get(i)) : Optional.empty();
    }

    public List<Veiculo> listar() {
        LogUtil.registrar("READ", "SUCESSO", "Listagem: " + veiculos.size() + " veículo(s)");
        return List.copyOf(veiculos);
    }

    public boolean atualizar(Veiculo v) throws IOException {
        int i = localizar(v.getPlaca());
        if (i < 0) {
            LogUtil.registrar("UPDATE", "FALHA", "Placa não encontrada: " + v.getPlaca());
            return false;
        }
        List<Veiculo> novos = new ArrayList<>(veiculos);
        novos.set(i, v);
        return persistir("UPDATE", novos, v.toString());
    }

    public boolean excluir(String placa) throws IOException {
        int i = localizar(placa);
        if (i < 0) {
            LogUtil.registrar("DELETE", "FALHA", "Placa não encontrada: " + placa);
            return false;
        }
        List<Veiculo> novos = new ArrayList<>(veiculos);
        Veiculo removido = novos.remove(i);
        return persistir("DELETE", novos, removido.toString());
    }
    //------------------------------------------------------------------------------------
    
    //aqui efetiva a gravação
    private boolean persistir(String operacao, List<Veiculo> novos, String detalhe) throws IOException {
        try {
            salvar(novos);
            LogUtil.registrar(operacao, "SUCESSO", detalhe);
            return true;
        } catch (IOException e) {
            LogUtil.registrar(operacao, "ERRO", detalhe + " - " + e.getMessage());
            throw e;
        }
    }
}
