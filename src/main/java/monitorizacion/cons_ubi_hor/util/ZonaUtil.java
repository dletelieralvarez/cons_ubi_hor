package monitorizacion.cons_ubi_hor.util;

public class ZonaUtil {
    //metodo para devolver la información mas ordenada
    private ZonaUtil() {}

    public static String detectarZona(double lat, double lon) {
        boolean paradero1 =
                lat >= -33.450 && lat <= -33.440 &&
                lon >= -70.660 && lon <= -70.650;

        if (paradero1) return "PARADERO_1";

        double latR = Math.round(lat * 1000.0) / 1000.0;
        double lonR = Math.round(lon * 1000.0) / 1000.0;
        return "ZONA_" + latR + "_" + lonR;
    }
}
