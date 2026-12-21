package vetcare.dao;

import java.util.ArrayList;
import java.util.List;
import vetcare.model.Consulta;

public class ConsultaDAOMemoria implements ConsultaDAO {
    private final List<Consulta> consultas = new ArrayList<>();

    @Override
    public void añadir(Consulta consulta) {
        consultas.add(consulta);
    }

    @Override
    public List<Consulta> listarTodas() {
        return new ArrayList<>(consultas);
    }
}
