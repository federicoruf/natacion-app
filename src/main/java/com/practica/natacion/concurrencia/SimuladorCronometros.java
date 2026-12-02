package com.practica.natacion.concurrencia;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

/**
 * Paso 5: varios cronometradores registran tiempos a la vez.
 * Ejecuta el main desde NetBeans (clic derecho > Run File).
 */
public class SimuladorCronometros {

    public static void main(String[] args) throws InterruptedException {
        Map<Integer, Long> tiemposPorCalle = new ConcurrentHashMap<>();
        ExecutorService pool = Executors.newFixedThreadPool(4);

        for (int calle = 1; calle <= 8; calle++) {
            final int c = calle;
            pool.submit(() -> {
                long tiempoMs = 25_000 + ThreadLocalRandom.current().nextLong(5_000);
                tiemposPorCalle.put(c, tiempoMs);
                System.out.printf("[%s] Calle %d: %.2f s%n",
                        Thread.currentThread().getName(), c, tiempoMs / 1000.0);
            });
        }

        pool.shutdown();
        pool.awaitTermination(5, TimeUnit.SECONDS);

        System.out.println("Tiempos registrados: " + tiemposPorCalle.size());

        // EJERCICIOS:
        // 1) Cambia ConcurrentHashMap por HashMap y repite muchas veces: ¿se pierden datos?
        // 2) Calcula el ganador usando CompletableFuture.
        // 3) Guarda los tiempos en la base de datos con el DAO (cuando tengas la entidad Tiempo).
    }
}
