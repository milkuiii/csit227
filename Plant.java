import java.util.Comparator;

public abstract class Plant implements Comparable<Plant>{
    public static final int INFINITE = Integer.MAX_VALUE;

    String name;
    int hp;
    int sun_cost;

    public Plant(String name, int sun_cost) {
        this.name = name;
        this.hp = 6;
        this.sun_cost = sun_cost;
    }

    public Plant(String name, int hp, int sun_cost) {
        this.name = name;
        this.hp = hp;
        this.sun_cost = sun_cost;
    }

    public boolean isAlive() {
        if(this.hp > 0) return true;
        return false;
    }

    public String die() {
        // TODO implementation
        return String.format("%s dies", this.name);
    }

    public String getName(){
        return this.name;
    }

    @Override
    public String toString() {
        // TODO implementation
        if(this.hp == INFINITE) return String.format("%s (∞) - cost: %d", this.name, this.sun_cost);
        return String.format("%s (%d) - cost: %d", this.name, this.hp, this.sun_cost);
    }

    public int compareTo(Plant a){
        return -Integer.compare(this.hp, a.hp) == 0 ? this.name.toLowerCase().compareTo(a.name.toLowerCase()) : -Integer.compare(this.hp, a.hp);
    }
    
    public static class NameComparator implements Comparator<Plant>{
        public int compare(Plant a, Plant b){
            return a.name.toLowerCase().compareTo(b.name.toLowerCase());
        }
    }
    
    public static class SunComparator implements Comparator<Plant>{
        public int compare(Plant a, Plant b){
            return -Integer.compare(a.sun_cost, b.sun_cost) == 0 ? a.name.toLowerCase().compareTo(b.name.toLowerCase()) : -Integer.compare(a.sun_cost, b.sun_cost);
        }
    }

    // Add Plant subclasses here, and
    public static class Sunflower extends Plant implements SunProducer, Upgradable{
        public Sunflower(){
            super("Sunflower", 50);
        }
        
        public int produce_sun(){
            return 25;
        }
        
        public Plant upgrade(){
            TwinSunflower twin = new TwinSunflower();
            return twin;
        }
        
    }
    
    public static class TwinSunflower extends Plant implements SunProducer, PlantUpgrade{
        public TwinSunflower(){
            super("Twin Sunflower", 250 );
        }
        
        public int produce_sun(){
            return 50;
        }
        
        public int concurrentSunCost(){
            return 50;
        }
    }
    
    public static class Peashooter extends Plant implements Attacker{
        int damage = 1;
        
        public Peashooter(){
            super("Peashooter", 100);
        }
        public int getDamage(){
            //System.out.println(name + " attacks");
            return 1;
        }
        
        public int rangeType(){
            return 1;
        }
    }
    // Hint: You can also add Comparator inner classes here
    
    // WallNut and CoffeeBean given for free
    public static class WallNut extends Plant{
        public WallNut() {
            super("Wall Nut", 25, 50);
        }
    }
    
    public static class Squash extends Plant implements InstantKiller{
        public Squash(){
            super("Squash", INFINITE, 50);
        }
        
        public int getDamage(){
            System.out.println(this.die());
            return 3;
        }
        
        public int rangeType(){
            return 3;
        }
        public int killType(){
            return 2;
        }
        
        @Override
        public String die() {
            // TODO implementation
            this.hp = 0;
            return String.format("%s dies while squashing zombies", this.name);
        }
    }
    
    public static class Jalapeno extends Plant implements InstantKiller{
        public Jalapeno(){
            super("Jalapeno", INFINITE, 125);
        }
        
        public int getDamage(){
            System.out.println(this.die());
            return 5;
        }
        
        public int rangeType(){
            return 1;
        }
        public int killType(){
            return 1;
        }
        
        @Override
        public String die() {
            // TODO implementation
            this.hp = 0;
            return String.format("%s dies while exploding", this.name);
        }
    }

    public static class CoffeeBean extends Plant{
        public CoffeeBean() {
            super("Coffee Bean", INFINITE, 75);
        }
    }
    
    public static class LilyPad extends Plant implements Upgradable{
        public LilyPad(){
            super("Lily Pad", 25);
        }
        
        public Plant upgrade(){
            Cattail twin = new Cattail();
            return twin;
        }
    }
    
    public static class Cattail extends Plant implements Attacker, PlantUpgrade{
        public Cattail(){
            super("Cattail", 225);
        }
        
        public int getDamage(){
            return 1;
        }
        
        public int rangeType(){
            return 4;
        }
        public int concurrentSunCost(){
            return 25;
        }
    }
}