package med.voll.api.domain.consulta.validacoes;

import med.voll.api.domain.consulta.DadosAgendamentoConsultaDTO;

public interface ValidaClinicaAgendamento {

    void validar(DadosAgendamentoConsultaDTO dto);
}
