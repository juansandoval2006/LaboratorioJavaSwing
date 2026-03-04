package clases;


import java.util.HashMap;

import entidades.Estudiante;

public class ModeloDatos {

    HashMap<String, Estudiante> estudiantesMap;

    public ModeloDatos() {
        estudiantesMap = new HashMap<>();
    }

    public String registrarEstudiante(Estudiante est) {

        if(!estudiantesMap.containsKey(est.getNombre())) {
            estudiantesMap.put(est.getNombre(), est);
            return "ok";
        }
        return "Estudiante existente";
    }

    public String imprimirListaEstudiantes() {

        String msj="DATOS ESTUDIANTES\n";

        for(Estudiante e : estudiantesMap.values()) {

            msj += "Nombre: "+e.getNombre()
                    +", Materia: "+e.getMateria()+"\n";

            msj += "Notas: "+e.getNota1()+", "
                    +e.getNota2()+", "
                    +e.getNota3()
                    +" Promedio: "+e.getPromedio()+"\n\n";
        }

        return msj;
    }
}