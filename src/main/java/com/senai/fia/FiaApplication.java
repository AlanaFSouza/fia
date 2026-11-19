package com.senai.fia;

import com.senai.fia.entity.Carro;
import com.senai.fia.entity.Piloto;
import com.senai.fia.entity.TempoDeVolta;
import com.senai.fia.repository.CarroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.senai.fia.repository.PilotoRepository;

import java.util.List;

@SpringBootApplication
public class FiaApplication implements CommandLineRunner {

	@Autowired
	PilotoRepository pilotoRepository;

	@Autowired
	CarroRepository carroRepository;

	@Autowired
	TempoDeVolta tempoDeVolta;

	public static void main(String[] args) {
		SpringApplication.run(FiaApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Piloto piloto = new Piloto();
		piloto.setNome("Liaura");
		piloto.setCarteira("Fia 2026");
		piloto.setNumero(3);
		piloto.setPontuacao(0.0);
		piloto.setIdade(17);

		pilotoRepository.save(piloto);

		Carro carro = new Carro();
		carro.setModelo("Porsche 911");
		carro.setMarca("Porsche");
		carro.setAno(2021);
		carro.setWhp(440);
		carro.setPeso(1.515);
		carro.setIdentificador("Bebezudo");

		carroRepository.save(carro);

		TempoDeVolta tempoDeVolta = new TempoDeVolta();
		tempoDeVolta.setTempo(17:25:10.482);

        List<Piloto> pilotos = pilotoRepository.findAll();

		for (Piloto p : pilotos) {
			System.out.println(p);

		List<Carro> carros = carroRepository.findAll();

		for (Carro c : carros) {
			System.out.println(c);
		}
		}
	}
}
