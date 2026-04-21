public class Tester extends Pracownik {
    private boolean czyAutomatyzujacy;
    private int liczbaScenariuszy;

    public Tester(String idPracownika, String imie, String nazwisko, double stawkaBazowa,
                  boolean czyAutomatyzujacy, int liczbaScenariuszy) {
        super(idPracownika, imie, nazwisko, stawkaBazowa);
        this.czyAutomatyzujacy = czyAutomatyzujacy;
        this.liczbaScenariuszy = liczbaScenariuszy;
    }

    public boolean isCzyAutomatyzujacy() {
        return czyAutomatyzujacy;
    }

    public int getLiczbaScenariuszy() {
        return liczbaScenariuszy;
    }

    @Override
    public double obliczKosztMiesieczny() {
        double bonus = liczbaScenariuszy * 50;
        if (czyAutomatyzujacy) {
            bonus += 1000;
        }
        return getStawkaBazowa() + bonus;
    }

    @Override
    public String przedstawSie() {
        return "Tester: " + getImie() + " " + getNazwisko() +
                ", automatyzujacy: " + czyAutomatyzujacy +
                ", scenariusze: " + liczbaScenariuszy;
    }

    public void uruchomRaportTestow() {
        System.out.println("Raport testow uruchomiony. Liczba scenariuszy: " + liczbaScenariuszy);
    }

    @Override
    public String toString() {
        return "Tester{id='" + pobierzIdPracownika() + "', imie='" + getImie() +
                "', nazwisko='" + getNazwisko() + "', stawkaBazowa=" + getStawkaBazowa() +
                ", czyAutomatyzujacy=" + czyAutomatyzujacy +
                ", liczbaScenariuszy=" + liczbaScenariuszy + "}";
    }
}