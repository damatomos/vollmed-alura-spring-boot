package med.voll.api.domain.consulta.validacoes;

import med.voll.api.domain.consulta.DadosAgendamentoConsultaDTO;
import med.voll.api.domain.medico.Medico;
import med.voll.api.domain.medico.MedicoRepository;
import med.voll.api.infra.exceptions.ValidacaoException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.DayOfWeek;

@Component
public class ValidaMedicoInativo implements ValidaClinicaAgendamento {

    @Autowired
    private MedicoRepository medicoRepository;

    @Override
    public void validar(DadosAgendamentoConsultaDTO dto) {

        if (dto.medicoId() == null)
        {
            return;
        }

        Boolean ativo = medicoRepository.checkAtivo(dto.medicoId());

        if (!ativo)
        {
            throw new ValidacaoException("O médico informado não está ativo no sistema");
        }
    }
}
