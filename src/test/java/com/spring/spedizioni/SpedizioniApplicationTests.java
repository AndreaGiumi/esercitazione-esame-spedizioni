package com.spring.spedizioni;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class SpedizioniApplicationTests {

	@Autowired
	private MockMvc mockMvc;

	@Test
	void contextLoads() {
	}

	@Test
	void flussoCompletoSpedizione() throws Exception {
		// Apro due spedizioni (id 1 = Roma, id 2 = Firenze)
		mockMvc.perform(post("/spedizioni")
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"idDestinazione\": 1}"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.id").value(1))
				.andExpect(jsonPath("$.destinazione.citta").value("Roma"))
				.andExpect(jsonPath("$.stato").value("APERTA"))
				.andExpect(jsonPath("$.colli").isEmpty());

		mockMvc.perform(post("/spedizioni")
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"idDestinazione\": 2}"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.id").value(2));

		// Riepilogo spedizione vuota
		mockMvc.perform(get("/spedizioni/1/riepilogo"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.id").value(1))
				.andExpect(jsonPath("$.numeroColli").value(0))
				.andExpect(jsonPath("$.totPesoInGrammi").value(0));

		// Aggiungo due colli
		mockMvc.perform(post("/spedizioni/1/colli")
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"descrizione\": \"Libri\", \"peso\": 1200}"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.colli.length()").value(1))
				.andExpect(jsonPath("$.colli[0].id").value(1));

		mockMvc.perform(post("/spedizioni/1/colli")
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"descrizione\": \"Tastiera\", \"peso\": 800}"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.colli.length()").value(2))
				.andExpect(jsonPath("$.colli[1].id").value(2));

		// Riepilogo con colli
		mockMvc.perform(get("/spedizioni/1/riepilogo"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.numeroColli").value(2))
				.andExpect(jsonPath("$.totPesoInGrammi").value(2000));

		// Chiusura spedizione 1 e seconda chiusura (deve restituire 200 senza errore)
		mockMvc.perform(patch("/spedizioni/1")
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"stato\": \"CHIUSA\"}"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.stato").value("CHIUSA"));

		mockMvc.perform(patch("/spedizioni/1")
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"stato\": \"CHIUSA\"}"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.stato").value("CHIUSA"));

		// Elenco completo e filtrato
		mockMvc.perform(get("/spedizioni"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.length()").value(2))
				.andExpect(jsonPath("$[0].id").value(1))
				.andExpect(jsonPath("$[1].id").value(2));

		mockMvc.perform(get("/spedizioni").param("stato", "APERTA"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.length()").value(1))
				.andExpect(jsonPath("$[0].id").value(2));

		mockMvc.perform(get("/spedizioni").param("stato", "CHIUSA"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.length()").value(1))
				.andExpect(jsonPath("$[0].id").value(1));

		// Eliminazione spedizione aperta (204)
		mockMvc.perform(delete("/spedizioni/2"))
				.andExpect(status().isNoContent());

		mockMvc.perform(delete("/spedizioni/2"))
				.andExpect(status().isNotFound())
				.andExpect(jsonPath("$.errore").isNotEmpty());
	}

	@Test
	void erroriNotFoundEBadRequest() throws Exception {
		// 404 su risorse inesistenti
		mockMvc.perform(post("/spedizioni")
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"idDestinazione\": 99}"))
				.andExpect(status().isNotFound())
				.andExpect(jsonPath("$.errore").isNotEmpty());

		mockMvc.perform(get("/spedizioni/99/riepilogo"))
				.andExpect(status().isNotFound());

		mockMvc.perform(post("/spedizioni/99/colli")
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"descrizione\": \"Mouse\", \"peso\": 150}"))
				.andExpect(status().isNotFound());

		// Anche con stato APERTA, se l'id non esiste torna 404 prima di 400
		mockMvc.perform(patch("/spedizioni/99")
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"stato\": \"APERTA\"}"))
				.andExpect(status().isNotFound())
				.andExpect(jsonPath("$.errore").isNotEmpty());

		mockMvc.perform(delete("/spedizioni/99"))
				.andExpect(status().isNotFound());

		// Creo spedizione 1 per testare i 400
		mockMvc.perform(post("/spedizioni")
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"idDestinazione\": 1}"))
				.andExpect(status().isOk());

		// Peso 0, negativo e assente -> 400
		mockMvc.perform(post("/spedizioni/1/colli")
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"descrizione\": \"Vuoto\", \"peso\": 0}"))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.errore").isNotEmpty());

		mockMvc.perform(post("/spedizioni/1/colli")
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"descrizione\": \"Negativo\", \"peso\": -50}"))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.errore").isNotEmpty());

		mockMvc.perform(post("/spedizioni/1/colli")
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"descrizione\": \"Senza peso\"}"))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.errore").isNotEmpty());

		// Stato non ammesso in PATCH e in GET -> 400 con JSON {"errore": ...}
		mockMvc.perform(patch("/spedizioni/1")
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"stato\": \"APERTA\"}"))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.errore").isNotEmpty());

		mockMvc.perform(patch("/spedizioni/1")
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"stato\": \"PIPPO\"}"))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.errore").isNotEmpty());

		mockMvc.perform(patch("/spedizioni/1")
						.contentType(MediaType.APPLICATION_JSON)
						.content("{}"))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.errore").isNotEmpty());

		mockMvc.perform(get("/spedizioni").param("stato", "PIPPO"))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.errore").isNotEmpty());
	}

	@Test
	void erroriConflitto() throws Exception {
		mockMvc.perform(post("/spedizioni")
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"idDestinazione\": 1}"))
				.andExpect(status().isOk());

		// Chiusura spedizione vuota -> 409
		mockMvc.perform(patch("/spedizioni/1")
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"stato\": \"CHIUSA\"}"))
				.andExpect(status().isConflict())
				.andExpect(jsonPath("$.errore").isNotEmpty());

		// Aggiungo un collo e chiudo
		mockMvc.perform(post("/spedizioni/1/colli")
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"descrizione\": \"Libri\", \"peso\": 500}"))
				.andExpect(status().isOk());

		mockMvc.perform(patch("/spedizioni/1")
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"stato\": \"CHIUSA\"}"))
				.andExpect(status().isOk());

		// Aggiunta collo su spedizione chiusa -> 409
		mockMvc.perform(post("/spedizioni/1/colli")
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"descrizione\": \"Cavo\", \"peso\": 100}"))
				.andExpect(status().isConflict())
				.andExpect(jsonPath("$.errore").isNotEmpty());

		// Eliminazione spedizione chiusa -> 409
		mockMvc.perform(delete("/spedizioni/1"))
				.andExpect(status().isConflict())
				.andExpect(jsonPath("$.errore").isNotEmpty());
	}

}
