package med.voll.api.domain.consulta.validacoes;

import med.voll.api.domain.consulta.DadosAgendamentoConsultaDTO;
import med.voll.api.infra.exceptions.ValidacaoException;
import org.springframework.stereotype.Component;

import java.time.DayOfWeek;

@Component
public class ValidaHorarioFuncionamentoClinica  implements ValidaClinicaAgendamento {

    @Override
    public void validar(DadosAgendamentoConsultaDTO dto)
    {
        var data = dto.data();

        var domingo = data.getDayOfWeek().equals(DayOfWeek.SUNDAY);
        var antesDaAberturaDaClinica = data.getHour() < 7;
        var depoisDoEncerramentoDaClinica = data.getHour() > 18;

        if (domingo || antesDaAberturaDaClinica || depoisDoEncerramentoDaClinica)
        {
            throw new ValidacaoException("Consulta fora do horário de atendimento da clínica");
        }
    }

}
