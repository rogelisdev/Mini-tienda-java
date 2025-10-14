package com.codeup.util;

public class Ejemplo {

    /*
    // Valor fijo para la prueba (en un proyecto real, se cargaría de config.properties)
    private static final BigDecimal VALOR_MULTA_DIARIA = new BigDecimal("1.50");

    /**
     * Calcula el monto total de la multa.
     * @param fechaVencimiento Fecha límite de devolución.
     * @param fechaDevolucionReal Fecha en que se devolvió el libro.
     * @return El monto total de la multa (BigDecimal).
     */
   /* public BigDecimal calcularMulta(LocalDate fechaVencimiento, LocalDate fechaDevolucionReal) {

        // 1. Verificar si hay retraso
        if (fechaDevolucionReal.isBefore(fechaVencimiento) || fechaDevolucionReal.isEqual(fechaVencimiento)) {
            return BigDecimal.ZERO; // No hay multa
        }

        // 2. Calcular días de retraso
        long diasRetraso = ChronoUnit.DAYS.between(fechaVencimiento, fechaDevolucionReal);

        // 3. Calcular el monto: Días * Valor Diario
        if (diasRetraso > 0) {
            BigDecimal total = VALOR_MULTA_DIARIA.multiply(new BigDecimal(diasRetraso));
            return total.setScale(2, BigDecimal.ROUND_HALF_UP); // Redondeo a dos decimales
        }

        return BigDecimal.ZERO;
    }
}*/ /// ////////////////////////////////////////


   /* public class MultaServiceTest {

        private final MultaService multaService = new MultaService();

        @Test
        void testNoMultaSiDevuelveATiempo() {
            LocalDate vencimiento = LocalDate.of(2025, 10, 20);
            LocalDate devolucion = LocalDate.of(2025, 10, 19); // Un día antes

            BigDecimal resultado = multaService.calcularMulta(vencimiento, devolucion);

            // Assertions.assertEquals verifica que el valor esperado sea igual al resultado.
            assertEquals(BigDecimal.ZERO.setScale(2, BigDecimal.ROUND_HALF_UP), resultado,
                    "La multa debería ser cero si se devuelve antes de la fecha.");
        }

        @Test
        void testMultaPorCincoDias() {
            LocalDate vencimiento = LocalDate.of(2025, 10, 15);
            LocalDate devolucion = LocalDate.of(2025, 10, 20); // Cinco días después

            BigDecimal resultado = multaService.calcularMulta(vencimiento, devolucion);

            // Multa diaria es 1.50. 5 días * 1.50 = 7.50
            BigDecimal esperado = new BigDecimal("7.50");

            assertEquals(esperado.setScale(2, BigDecimal.ROUND_HALF_UP), resultado,
                    "La multa por 5 días debería ser 7.50.");
        }

        @Test
        void testMultaCeroSiDevuelveEnFecha() {
            LocalDate fecha = LocalDate.of(2025, 10, 15);
            BigDecimal resultado = multaService.calcularMulta(fecha, fecha);

            assertEquals(BigDecimal.ZERO.setScale(2, BigDecimal.ROUND_HALF_UP), resultado,
                    "La multa debe ser cero si se devuelve exactamente en la fecha.");
        }
    } */
}
