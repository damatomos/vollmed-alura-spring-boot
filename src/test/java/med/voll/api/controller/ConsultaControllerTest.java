package med.voll.api.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import med.voll.api.domain.consulta.AgendaConsultas;
import med.voll.api.domain.consulta.DadosAgendamentoConsultaDTO;
import med.voll.api.domain.consulta.DadosDetalhesConsultaDTO;
import med.voll.api.domain.endereco.DadosEndereco;
import med.voll.api.domain.medico.DadosCadastroMedico;
import med.voll.api.domain.medico.Especialidade;
import med.voll.api.domain.medico.Medico;
import med.voll.api.domain.paciente.DadosCadastroPaciente;
import med.voll.api.domain.paciente.Paciente;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.json.AutoConfigureJsonTesters;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.json.JacksonTester;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

@SpringBootTest
@AutoConfigureMockMvc
@AutoConfigureJsonTesters
@ActiveProfiles("test")
class ConsultaControllerTest {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private JacksonTester<DadosAgendamentoConsultaDTO> dadosAgendamentoConsultaJSON;

    @Autowired
    private JacksonTester<DadosDetalhesConsultaDTO> dadosDetalhesConsultaJSON;

    @MockitoBean
    private AgendaConsultas agendaConsultas;

    @Test
    @DisplayName("Deveria devolver código http 400 quando informações são inválidas")
    @WithMockUser
    void agendar_cenario01() throws Exception {
        var response = mvc.perform(post("/consultas")).andReturn().getResponse();

        assertThat(response.getStatus()).isEqualTo(HttpStatus.BAD_REQUEST.value());
    }

    @Test
    @DisplayName("Deveria devolver código http 200 quando informações são válidas")
    @WithMockUser
    void agendar_cenario02() throws Exception {
        var data = LocalDateTime.now().plusHours(1);
        var especialidade = Especialidade.CARDIOLOGIA;

        var medico = cadastrarMedico("Medico", "medico@gmail.com", "123456", especialidade);
        var paciente = cadastrarPaciente("Paciente", "paciente@gmail.com", "111.111.111-11");

        var dadosDetalhes = new DadosDetalhesConsultaDTO(null, medico, paciente, data);
        when(agendaConsultas.agendar(any())).thenReturn(dadosDetalhes);

        var response = mvc.perform(
                post("/consultas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(dadosAgendamentoConsultaJSON.write(
                                new DadosAgendamentoConsultaDTO(5L, 4L, data, especialidade)
                        ).getJson())
        ).andReturn().getResponse();

        assertThat(response.getStatus()).isEqualTo(HttpStatus.OK.value());

        var jsonExpected = dadosDetalhesConsultaJSON.write(dadosDetalhes).getJson();
        assertThat(response.getContentAsString()).isEqualTo(jsonExpected);
    }

    private Medico cadastrarMedico(String nome, String email, String crm, Especialidade especialidade)
    {
        return new Medico(dadosMedico(nome, email, crm, especialidade));
    }

    private Paciente cadastrarPaciente(String nome, String email, String cpf)
    {
        return new Paciente(dadosPaciente(nome, email, cpf));
    }

    private DadosCadastroMedico dadosMedico(String nome, String email, String crm, Especialidade especialidade)
    {
        return new DadosCadastroMedico(
                nome,
                email,
                "8888888888",
                crm,
                especialidade,
                dadosEndereco()
        );
    }

    private DadosCadastroPaciente dadosPaciente(String nome, String email, String cpf)
    {
        return new DadosCadastroPaciente(
                nome,
                email,
                "3288020043",
                cpf,
                dadosEndereco()
        );
    }

    private DadosEndereco dadosEndereco()
    {
        return new DadosEndereco(
                "rua",
                "Avenida",
                "57062001",
                "Maceió",
                "AL",
                "",
                "22"
        );
    }
}