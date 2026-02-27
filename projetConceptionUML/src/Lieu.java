public class Lieu {
    private int nRue;
    private String ville;
    private int codePostal;

    public Lieu(int nRue, String ville, int codePostal) {
        this.nRue = nRue;
        this.ville = ville;
        this.codePostal = codePostal;
    }

    public String getLieu() {
        return nRue + " " + ville + ", " + codePostal;
    }

    public void modifierLieu(int nRue, String ville, int codePostal) {
        this.nRue = nRue;
        this.ville = ville;
        this.codePostal = codePostal;
    }

    public int getNRue() { return nRue; }
    public void setNRue(int nRue) { this.nRue = nRue; }

    public String getVille() { return ville; }
    public void setVille(String ville) { this.ville = ville; }

    public int getCodePostal() { return codePostal; }
    public void setCodePostal(int codePostal) { this.codePostal = codePostal; }
}