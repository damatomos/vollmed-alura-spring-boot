package med.voll.api.domain.consulta;

import jakarta.validation.Valid;
import med.voll.api.domain.consulta.validacoes.ValidaClinicaAgendamento;
import med.voll.api.domain.medico.Especialidade;
import med.voll.api.domain.medico.Medico;
import med.voll.api.domain.medico.MedicoRepository;
import med.voll.api.domain.paciente.PacienteRepository;
import med.voll.api.infra.exceptions.ValidacaoException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AgendaConsultas {

    @Autowired
    private ConsultaRepository consultaRepository;

    @Autowired
    private MedicoRepository medicoRepository;

    @Autowired
    private PacienteRepository pacienteRepository;

    @Autowired
    private List<ValidaClinicaAgendamento> validacoes;

    public DadosDetalhesConsultaDTO agendar(@Valid DadosAgendamentoConsultaDTO dto) {

        if (!pacienteRepository.existsById(dto.pacienteId()))
        {
            throw new ValidacaoException("Id do paciente informado não existe");
        }

        if (dto.medicoId() != null && !medicoRepository.existsById(dto.medicoId()))
        {
            throw new ValidacaoException("Id do médico informado não existe");
        }

        validacoes.forEach(v -> v.validar(dto));

        var paciente = pacienteRepository.findById(dto.pacienteId()).get();
        var medico = escolheMedico(dto);

        if (medico == null)
        {
            throw new ValidacaoException("Não existe médico disponível");
        }

        var consulta = new Consulta(null, medico, paciente, dto.data());
        var result = consultaRepository.save(consulta);

        return new DadosDetalhesConsultaDTO(result);
    }

    private Medico escolheMedico(DadosAgendamentoConsultaDTO dto) {
        if (dto.medicoId() != null)
        {
            return medicoRepository.findById(dto.medicoId()).get();
        }

        if (dto.especialidade() == null)
        {
            throw new ValidacaoException("Especialidade é obrigatória quando médico não foi escolhido.");
        }

        return medicoRepository.escolheMedicoAleatorioLivreNaData(dto.especialidade(), dto.data());
    }
}
