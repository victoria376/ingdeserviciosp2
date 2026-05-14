package ingdeservicios.ingdeserviciosp2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.URISyntaxException;

@RestController
public class ControllerParking_victoria {

    
    @Autowired
    RegistroDao_mvzc0002 dao;

    @PostMapping(value = "/parking_victoria/registro")
    public ResponseEntity<RegistroParking_mvzc0002> registrarVehiculo(@RequestBody RegistroParking_mvzc0002 registro) {
        
        
        RegistroParking_mvzc0002 guardado = dao.save(registro);

        HttpHeaders cabeceras = new HttpHeaders();
        try {
            cabeceras.setLocation(new URI("http://localhost:8080/parking_victoria/registro/" + guardado.getId()));
        } catch (URISyntaxException e) {
            e.printStackTrace();
        }

        return new ResponseEntity<RegistroParking_mvzc0002>(guardado, cabeceras, HttpStatus.CREATED);
    }
    @GetMapping(value = "/parking_victoria/coste/{matricula}")
    public ResponseEntity<Double> calcularCoste(@PathVariable("matricula") String matricula) {
        
       
        RegistroParking_mvzc0002 registroEntrada = dao.findTopByMatriculaAndEntradaOrderByHoraDesc(matricula, true);
        RegistroParking_mvzc0002 registroSalida = dao.findTopByMatriculaAndEntradaOrderByHoraDesc(matricula, false);

        // Si falta alguno de los dos el coche no ha entrado o no ha salido, no podemos calcular el coste
        if (registroEntrada == null || registroSalida == null) {
            System.out.println("matriculanoencontrado");
            return new ResponseEntity<>(0.0, HttpStatus.NOT_FOUND);
        }

        //Extraemos el tiempo en milisegundos de ambos registros tal y como indica el guion
        long tiempoEntrada = registroEntrada.getHora().getTime();
        long tiempoSalida = registroSalida.getHora().getTime();

        //Calculamos los segundos de estancia restando y dividiendo entre 1000
        long segundosEstancia = (tiempoSalida - tiempoEntrada) / 1000;

        //Aplicamos una tarifa fija y aplicamos la fórmula del guion
        double tarifaFija = 0.05; 
        double costeTotal = segundosEstancia * tarifaFija;

        //Devolvemos el coste. Al usar Double, Spring lo serializa automáticamente en JSON.
        return new ResponseEntity<>(costeTotal, HttpStatus.OK);
    }
}
