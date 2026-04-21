public class Programista extends Pracownik {
    private String glownyJezyk;
    private int liczbaRepozytoriow;

    public Programista(String idPracownika, String imie, String nazwisko, double stawkaBazowa,
                       String glownyJezyk, int liczbaRepozytoriow) {
        super(idPracownika, imie, nazwisko, stawkaBazowa);
        this.glownyJezyk = glownyJezyk;
        this.liczbaRepozytoriow = liczbaRepozytoriow;
    }

    public String getGlownyJezyk() {
        return glownyJezyk;
    }

    public int getLiczbaRepozytoriow() {
        return liczbaRepozytoriow;
    }

    @Override
    public double obliczKosztMiesieczny() {
        return getStawkaBazowa() + (liczbaRepozytoriow * 300);
    }

    @Override
    public String przedstawSie() {
        return "Programista: " + getImie() + " " + getNazwisko() +
                ", jezyk: " + glownyJezyk +
                ", repozytoria: " + liczbaRepozytoriow;
    }

    public void wypiszTechnologie() {
        System.out.println("Technologia glowna: " + glownyJezyk);
    }

    @Override
    public String toString() {
        return "Programista{id='" + pobierzIdPracownika() + "', imie='" + getImie() +
                "', nazwisko='" + getNazwisko() + "', stawkaBazowa=" + getStawkaBazowa() +
                ", glownyJezyk='" + glownyJezyk + "', liczbaRepozytoriow=" + liczbaRepozytoriow + "}";
    }
}