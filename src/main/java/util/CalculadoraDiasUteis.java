package util;

import classes.Feriado;
import dao.FeriadoDao;

import java.sql.SQLException;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class CalculadoraDiasUteis {

    private final FeriadoDao feriadoDAO;

    public CalculadoraDiasUteis() {
        this.feriadoDAO = new FeriadoDao();
    }

    public int calcular(LocalDate dataInicial, LocalDate dataFinal) throws SQLException {
        if (dataInicial == null || dataFinal == null) {
            throw new IllegalArgumentException("As datas não podem ser nulas.");
        }
        if (dataInicial.isAfter(dataFinal)) {
            throw new IllegalArgumentException("A data inicial deve ser antes ou igual à data final.");
        }
        List<Feriado> feriados = feriadoDAO.readAll();
        Set<LocalDate> datasFeriados = feriados.stream()
                .map(Feriado::getData)
                .collect(Collectors.toSet());

        int diasUteis = 0;
        LocalDate dataAtual = dataInicial;

        while (!dataAtual.isAfter(dataFinal)) {
            DayOfWeek diaDaSemana = dataAtual.getDayOfWeek();

            if (diaDaSemana != DayOfWeek.SATURDAY && diaDaSemana != DayOfWeek.SUNDAY) {
                if (!datasFeriados.contains(dataAtual)) {
                    diasUteis++;
                }
            }
            dataAtual = dataAtual.plusDays(1);
        }
        return diasUteis;
    }
}
