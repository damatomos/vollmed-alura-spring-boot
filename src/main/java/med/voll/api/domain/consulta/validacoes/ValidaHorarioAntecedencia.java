package med.voll.api.domain.consulta.validacoes;

import med.voll.api.domain.consulta.DadosAgendamentoConsultaDTO;
import med.voll.api.infra.exceptions.ValidacaoException;
import org.springframework.stereotype.Component;

import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalDateTime;

@Component
public class ValidaHorarioAntecedencia implements ValidaClinicaAgendamento{

    @Override
    public void validar(DadosAgendamentoConsultaDTO dto)
    {
        var data = dto.data();
        var agora = LocalDateTime.now();
        var diferencaEmMinutos = Duration.between(agora, data).toMinutes();

        if (diferencaEmMinutos < 30)
        {
            throw new ValidacaoException("Consulta deve ser agenda com antecedência mínima de 30 minutos");
        }
    }
}
