package com.senai.fia;

import com.senai.fia.entity.Carro;
import com.senai.fia.entity.Piloto;
import com.senai.fia.entity.Pista;
import com.senai.fia.entity.TempoDeVolta;
import com.senai.fia.repository.CarroRepository;
import com.senai.fia.repository.PistaRepository;
import com.senai.fia.repository.TempoDeVoltaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.senai.fia.repository.PilotoRepository;
import com.senai.fia.repository.PistaRepository;

import java.time.LocalTime;
import java.util.List;
import java.sql.Timestamp;

@SpringBootApplication
public class FiaApplication implements CommandLineRunner {

	@Autowired
	PilotoRepository pilotoRepository;

	@Autowired
	CarroRepository carroRepository;

	@Autowired
	TempoDeVoltaRepository tempoDeVoltaRepository;

	@Autowired
	PistaRepository pistaRepository;

	public static void main(String[] args) {
		SpringApplication.run(FiaApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Piloto piloto = new Piloto();
		piloto.setNome("Lula");
		piloto.setCarteira("Fia 2026");
		piloto.setNumero(5);
		piloto.setPontuacao(0.0);
		piloto.setIdade(22);

		pilotoRepository.save(piloto);

		Carro carro = new Carro();
		carro.setModelo("Carroça");
		carro.setMarca("Madeira");
		carro.setAno(1967);
		carro.setWhp(220);
		carro.setPeso(900.00);
		carro.setIdentificador("Galho velho");

		carroRepository.save(carro);

		TempoDeVolta tempoDeVolta = new TempoDeVolta();
		tempoDeVolta.setTempo(LocalTime.of(0, 10, 00));
		tempoDeVolta.setPiloto_id(piloto.getId());
		tempoDeVolta.setCarro_id(carro.getId());

		tempoDeVoltaRepository.save(tempoDeVolta);

		Pista pista = new Pista();
		pista.setNome("Estrada de chão");
		pista.setPais("Brasil");
		pista.setMetros(90.67);
		pista.setTipo("Mista");

		pistaRepository.save(pista);

		List<TempoDeVolta> tempoDeVoltas = tempoDeVoltaRepository.findAll();

		for (TempoDeVolta t : tempoDeVoltas) {
			System.out.println(t);
		}

		List<Piloto> pilotos = pilotoRepository.findAll();

		for (Piloto p : pilotos) {
			System.out.println(p);
		}

		List<Carro> carros = carroRepository.findAll();

		for (Carro c : carros) {
			System.out.println(c);
		}

		List<Pista> pistas = pistaRepository.findAll();

		for (Pista p : pistas) {
			System.out.println(p);
		}
	}
}

