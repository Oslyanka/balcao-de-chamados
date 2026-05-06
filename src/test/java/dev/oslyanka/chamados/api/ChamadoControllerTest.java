package dev.oslyanka.chamados.api;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class ChamadoControllerTest {
    @Autowired
    private MockMvc mvc;

    @Test
    void criaEListaChamado() throws Exception {
        mvc.perform(post("/api/chamados")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "titulo": "VPN fora",
                                  "descricao": "usuario nao consegue conectar",
                                  "responsavel": "infra",
                                  "prioridade": "ALTA"
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.status").value("ABERTO"));

        mvc.perform(get("/api/chamados?status=ABERTO"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].titulo").value("VPN fora"));
    }
}
