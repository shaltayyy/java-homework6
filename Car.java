public class Car {
    private int id;
    private String marka;
    private String model;
    private int god;
    private String cvet;
    private int cena;
    private String nomer;
    
    public Car(int id, String marka, String model, int god, String cvet, int cena, String nomer) {
        this.id = id;
        this.marka = marka;
        this.model = model;
        this.god = god;
        this.cvet = cvet;
        this.cena = cena;
        this.nomer = nomer;
    }
    
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getMarka() {
        return marka;
    }
    
    public void setMarka(String marka) {
        this.marka = marka;
    }
    
    public String getModel() {
        return model;
    }
    
    public void setModel(String model) {
        this.model = model;
    }
    
    public int getGod() {
        return god;
    }
    
    public void setGod(int god) {
        this.god = god;
    }
    
    public String getCvet() {
        return cvet;
    }
    
    public void setCvet(String cvet) {
        this.cvet = cvet;
    }
    
    public int getCena() {
        return cena;
    }
    
    public void setCena(int cena) {
        this.cena = cena;
    }
    
    public String getNomer() {
        return nomer;
    }
    
    public void setNomer(String nomer) {
        this.nomer = nomer;
    }
}
