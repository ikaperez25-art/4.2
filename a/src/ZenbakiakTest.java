import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ZenbakiakTest {

    private Zenbakiak zenbakiak;

    @BeforeEach
    void setUp() {
        // Test bakoitzaren aurretik objektu berri bat sortzen dugu
        zenbakiak = new Zenbakiak();
    }

    @Test
    void testParImpar_CP1_Bikoitia() {
        // Proba Kasua CP1: Sarrera=20, Espero da="Par" 
        // Baliokidetasun Klasea: V1 (Baliozko bikoitia) 
        assertEquals("Par", zenbakiak.parImpar(20));
    }

    @Test
    void testParImpar_CP2_Bakoitia() {
        // Proba Kasua CP2: Sarrera=25, Espero da="Impar" 
        // Baliokidetasun Klasea: V2 (Baliozko bakoitia) 
        assertEquals("Impar", zenbakiak.parImpar(25));
    }

    @Test
    void testParImpar_CP3_ErroreaEsperoDa() {
        // Proba Kasua CP3: Sarrera=45, Espero da="Error..." 
        // Baliokidetasun Klasea: NV1 (Baliogabea: bakoitia) 
        // OHARRA: Test honek huts egingo du, kodeak "Impar" itzuliko duelako.
        assertEquals("Error", zenbakiak.parImpar(45), "CP3 kasuak 'Error' espero zuen, baina kodeak 'Impar' itzultzen du.");
    }

    @Test
    void testParImpar_CP5_ErroreaEsperoDa() {
        // Proba Kasua CP5: Sarrera=10, Espero da="Error..." 
        // Baliokidetasun Klasea: NV3 (Baliogabea: bikoitia) 
        // OHARRA: Test honek huts egingo du, kodeak "Par" itzuliko duelako.
        assertEquals("Error", zenbakiak.parImpar(10), "CP5 kasuak 'Error' espero zuen, baina kodeak 'Par' itzultzen du.");
    }

    // Oharra: CP4 ("WE") eta CP6 ("AD") ezin dira modu honetan probatu,
    // parImpar(int num) metodoak ez duelako testurik onartzen sarrera gisa.
    // Beste maila batean probatu beharko lirateke (adibidez, sarrera balidazioan),
    // edo kodea konpilatzeak huts egingo luke parImpar("WE") idazten saiatuz gero.
}