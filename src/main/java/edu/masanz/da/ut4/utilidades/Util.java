package edu.masanz.da.ut4.utilidades;

import edu.masanz.da.ut4.conf.Const;
import edu.masanz.da.ut4.modelo.Nivel;

public class Util {

    public static Nivel generarNivel(int n) {
        int idxDesde = 0;
        int idxHasta = 0;
        String txtBloque ="";
        if (n==1){
            idxHasta = Const.NIVELES.indexOf("---");
            txtBloque = Const.NIVELES.substring(idxDesde, idxHasta);
            System.out.println(txtBloque);
        }
        return null;
    }

    public static int getTotalNiveles() {
        int numNiveles = 0;
        if  (Const.NIVELES.isBlank()){return 0;}
        int idxSeparador = Const.NIVELES.indexOf("---");
        if (idxSeparador == -1) {return 1;}
        numNiveles = 1;
        while (idxSeparador != -1) {
            idxSeparador = Const.NIVELES.indexOf("---", idxSeparador + 3);
            numNiveles++;
        }
        return numNiveles;
    }
}
