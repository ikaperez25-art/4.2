
public class Zenbakiak {

    /**
     * Zenbaki bat bikoitia (Par) edo bakoitia (Impar) den esaten du.
     * @param num Sarrerako zenbaki osoa.
     * @return "Par" edo "Impar" testua.
     */
    public String parImpar(int num) {
        String cad = "";
        if (num % 2 == 0) {
            cad = "Par";
        } else {
            cad = "Impar";
        }
        return cad;
    }
}