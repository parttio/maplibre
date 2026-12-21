package org.vaadin.addons.maplibre.merikartta.terrain;

import org.vaadin.addons.maplibre.dto.expressions.Expression;
import org.vaadin.addons.maplibre.dto.expressions.InList;
import java.util.Arrays;

/**
 * The MTK feature class codes ({@code kohdeluokka} property) of the features of MML's
 * background map that the terrain style draws, and a filter for them.
 */
public final class Kohdeluokka {

    private Kohdeluokka() {
    }

    /**
     * @param codes the feature class codes
     * @return a filter that matches the features of any of the classes
     */
    public static Expression in(int... codes) {
        return InList.property("kohdeluokka", Arrays.stream(codes).boxed().toList());
    }

    /**
     * @param codes the feature class codes
     * @return a filter that matches the area edge features whose cartographic class
     * ({@code kartografinenluokka}) is any of the given classes, i.e. what the edge looks like
     */
    public static Expression cartographicIn(int... codes) {
        return InList.property("kartografinenluokka", Arrays.stream(codes).boxed().toList());
    }

    // --- terrain and land use areas
    public static final int SOISTUMA = 35300;
    public static final int SUO_HELPPOKULKUINEN_METSAINEN = 35412;
    public static final int SUO_VAIKEAKULKUINEN_METSAINEN = 35422;
    public static final int SUO_HELPPOKULKUINEN_PUUTON = 35411;
    public static final int SUO_VAIKEAKULKUINEN_PUUTON = 35421;
    public static final int TAYTEMAA = 33000;
    public static final int PELTO = 32611;
    public static final int PUUTARHA = 32612;
    public static final int NIITTY = 32800;
    public static final int PUISTO = 32900;
    public static final int URHEILU_JA_VIRKISTYSALUE = 33100;
    public static final int HIETIKKO = 34300;
    public static final int LOUHOS = 32500;
    public static final int KALLIO = 34100;
    public static final int KIVIKKO = 34700;
    public static final int AVOIN_METSAMAA = 39110;
    public static final int VARVIKKO = 39120;
    public static final int AVOIN_VESIJATTO = 39130;
    public static final int AUTOLIIKENNEALUE = 32421;
    public static final int ERITYISALUE_32200 = 32200;
    public static final int ERITYISALUE_32300 = 32300;

    // --- airport areas
    public static final int LENTOKENTTA_32411 = 32411;
    public static final int LENTOKENTTA_32412 = 32412;
    public static final int LENTOKENTTA_32413 = 32413;
    public static final int LENTOKENTTA_32414 = 32414;
    public static final int LENTOKENTTA_32415 = 32415;
    public static final int LENTOKENTTA_32416 = 32416;
    public static final int LENTOKENTTA_32417 = 32417;
    public static final int LENTOKENTTA_32418 = 32418;
    public static final int LENTOKENTTA_32441 = 32441;
    public static final int LENTOKENTTA_32442 = 32442;

    // --- edges of terrain areas
    /** A clear edge of a terrain area. */
    public static final int MAASTOKUVION_REUNA = 30211;
    /** An unclear edge of a terrain area. */
    public static final int MAASTOKUVION_REUNA_EPASELVA = 30212;
    public static final int VESIALUE_REUNA_36211 = 36211;
    public static final int VESIALUE_REUNA_36200 = 36200;
    public static final int VESIALUE_REUNA_36313 = 36313;

    // --- water
    public static final int VIRTAVESI_KAPEA_36311 = 36311;
    public static final int VIRTAVESI_KAPEA_36312 = 36312;
    /** The centerline of a wide river (virtavesialue) on the generalized zoom levels 12-13. */
    public static final int VIRTAVESI_KESKIVIIVA_36314 = 36314;
    public static final int LAHDE = 36100;
    public static final int VESIKUOPPA = 36400;
    public static final int VIRTAUSNUOLI_36392 = 36392;
    public static final int VIRTAUSNUOLI_36393 = 36393;
    public static final int KAISLIKKO = 38100;
    public static final int VESIKIVIKKO = 38600;
    public static final int ALLAS = 44300;

    // --- roads and paths
    public static final int AJOTIE = 12141;
    public static final int KAVELY_JA_PYORATIE = 12314;
    public static final int POLKU = 12313;
    public static final int AJOPOLKU = 12316;

    // --- railways (the classes MML's background map style draws as railways)
    public static final int[] RAUTATIET = {14110, 14111, 14112, 14121, 14131, 14151, 14152};

    // --- contours and terrain forms
    public static final int KORKEUSKAYRA = 52100;
    public static final int JYRKANNE = 34400;
    public static final int KIVI = 34600;
    public static final int HARVALOUHIKKO = 34200;

    // --- structures
    public static final int PISTOLAITURI_45111 = 45111;
    public static final int PISTOLAITURI_45112 = 45112;
    public static final int SAHKOLINJA_22311 = 22311;
    public static final int SAHKOLINJA_22312 = 22312;
    public static final int PYLVAS = 22392;
    public static final int MUUNTAJA = 22100;
    public static final int SAHKOLINJAN_SYMBOLI_22394 = 22394;
    public static final int SAHKOLINJAN_SYMBOLI_22395 = 22395;

    // --- symbols
    public static final int KASVILLISUUS_HAVUPUU = 32710;
    public static final int KASVILLISUUS_LEHTIPUU = 32713;
    public static final int KASVILLISUUS_SEKAPUU = 32714;
    public static final int KASVILLISUUS_PENSAIKKO = 32715;
    public static final int KARTTASYMBOLI_NIITTY = 32891;
}
