package stepdefs;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.example.Apartamento;

import static org.junit.jupiter.api.Assertions.*;

import java.util.HashMap;
import java.util.Map;

public class ReservaSteps {
    private Map<String, Apartamento> apartamentos = new HashMap<>();
    private String mensaje;

    @Given("existe un apartamento {string} disponible con capacidad para {int} personas")
    public void existeApartamentoDisponible(String nombre, int capacidad) {
        apartamentos.put(nombre, new Apartamento(nombre, true, capacidad));
    }

    @Given("existe un apartamento {string} no disponible con capacidad para {int} personas")
    public void existeApartamentoNoDisponible(String nombre, int capacidad) {
        apartamentos.put(nombre, new Apartamento(nombre, false, capacidad));
    }

    @When("el turista reserva el apartamento {string} para {int} personas")
    public void elTuristaReserva(String nombre, int personas) {
        Apartamento apartamento = apartamentos.get(nombre);

        if (apartamento == null) {
            mensaje = "El apartamento no existe";
            return;
        }

        if (!apartamento.getDisponible()) {
            mensaje = "El apartamento " + nombre + " no está disponible";
        } else if (personas > apartamento.getCapacidadMaxima()) {
            mensaje = "El apartamento " + nombre + " no admite más de " + apartamento.getCapacidadMaxima() + " personas";
        } else {
            mensaje = "Reserva exitosa para " + nombre;
            apartamento.setDisponible(false);
        }
    }

    @Then("la reserva se confirma con el mensaje {string}")
    public void reservaExistosa(String esperado) {
        System.out.println("Esperado: " + esperado + " , Obtenido: " + mensaje);
        assertEquals(esperado, mensaje);
    }

    @Then("la reserva falla con el mensaje {string}")
    public void reservaFallida(String esperado) {
        System.out.println("Esperado: " + esperado + " , Obtenido: " + mensaje);
        assertEquals(esperado, mensaje);
    }
}
