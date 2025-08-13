package med.voll.api.domain.consulta.validacoes;

import med.voll.api.domain.consulta.DadosAgendamentoConsultaDTO;
import med.voll.api.domain.paciente.Paciente;
import med.voll.api.domain.paciente.PacienteRepository;
import med.voll.api.infra.exceptions.ValidacaoException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.DayOfWeek;

@Component
public class ValidaPacienteAtivo implements ValidaClinicaAgendamento {

    @Autowired
    private PacienteRepository pacienteRepository;

    @Override
    public void validar(DadosAgendamentoConsultaDTO dto) {
        if (dto.pacienteId() == null)
        {
            throw new ValidacaoException("O paciente não foi informado");
        }

        Boolean ativo = pacienteRepository.checkAtivo(dto.pacienteId());

        if (!ativo)
        {
            throw new ValidacaoException("O paciente informado não está ativo no sistema");
        }
    }
}
