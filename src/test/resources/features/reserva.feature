Feature: Reserva de apartamentos
    Como turista
    Quiero reservar un apartamento
    Para poder quedarme allí en mi viaje turístico

    Scenario: Reserva exitosa de un apartamento disponible y con capacidad suficiente
        Given existe un apartamento "Apartamento Centro" disponible con capacidad para 3 personas
        When el turista reserva el apartamento "Apartamento Centro" para 2 personas
        Then la reserva se confirma con el mensaje "Reserva exitosa para Apartamento Centro"

    Scenario: Internar reservar un apartamento no disponible
        Given existe un apartamento "Apartamento Playa" no disponible con capacidad para 4 personas
        When el turista reserva el apartamento "Apartamento Playa" para 2 personas
        Then la reserva falla con el mensaje "El apartamento Apartamento Playa no está disponible"

    Scenario: Intentar reservar un apartamento superando la capacidad
        Given existe un apartamento "Apartamento Montaña" disponible con capacidad para 3 personas
        When el turista reserva el apartamento "Apartamento Montaña" para 5 personas
        Then la reserva falla con el mensaje "El apartamento Apartamento Montaña no admite más de 3 personas"