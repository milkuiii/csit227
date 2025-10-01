public abstract class Mushroom extends Plant{
    boolean state;
    public Mushroom(String name, int sun_cost, boolean state) {
        super(name, sun_cost);
        this.state = state;
    }

    public boolean isAwake() {
        // TODO implementation
        return state;
    }

    public void awaken(CoffeeBean coffeeBean) {
        // TODO implementation
        this.state = true;
        System.out.println(coffeeBean.die());
    }

    // an example given for free
    public static class SunShroom extends Mushroom implements SunProducer {

        public SunShroom(boolean state) {
            super("Sun-shroom", 25, state);
        }

        @Override
        public int produce_sun() {
            if (isAwake()) {
                //System.out.println(name + " produces 10 suns");
                return 10;
            }
            
            return 0;
        }
    }

    // Add more mushroom subclasses here
    public static class PuffShroom extends Mushroom implements Attacker{
        public PuffShroom(boolean state){
            super("Puff-shroom", 0, state);
        }
        
        public int getDamage(){
            if(!this.isAwake()){return 0;}
            return 1;
        }
        
        @Override
        public int attack(){
            if(!this.isAwake()){
                System.out.println(getName() + " is asleep and cannot attack");
            } else {
                System.out.println(getName() + " attacks");
            }
            
            return getDamage();
        }
        
        public int rangeType(){
            return 3;
        }
    }
    
    public static class DoomShroom extends Mushroom implements InstantKiller{
        public DoomShroom(boolean state){
            super("Doom-shroom", 125, state);
        }
        
        public int getDamage(){
            if(!this.isAwake()){return 0;}
            System.out.println(this.die());
            return 10;
        }
        
        @Override
        public int attack(){
            if(!this.isAwake()){
                System.out.println(getName() + " is asleep and cannot attack");
            } else {
                System.out.println(getName() + " attacks");
            }
            return getDamage();
        }
        
        public int rangeType(){
            return 2;
        }
        public int killType(){
            return 1;
        }
        
        @Override
        public String die() {
            // TODO implementation
            this.hp = 0;
            return String.format("%s dies while exploding and leaves a crater", this.name);
        }
    }
}