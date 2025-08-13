package med.voll.api.domain.consulta;

import med.voll.api.domain.medico.Medico;
import med.voll.api.domain.paciente.Paciente;

import java.time.LocalDateTime;

public record DadosDetalhesConsultaDTO(
        Long id,
        Medico medico,
        Paciente paciente,
        LocalDateTime data
) {
    public DadosDetalhesConsultaDTO(Consulta consulta) {
        this(consulta.getId(), consulta.getMedico(), consulta.getPaciente(), consulta.getData());
    }
}
