interface SunProducer {
    int produce_sun();
}

interface PlantUpgrade {
    int concurrentSunCost();
}

interface Attacker {
    String getName();
    int getDamage();
    boolean isAlive();
    default int attack(){
        if(isAlive()){
            System.out.println(getName() + " attacks");
            return getDamage();
        }
        return 0;
    }
    int rangeType(); // 1 SINGLE LINE, 2 AOE, 3 LIMITED, 4 FREE
}

interface InstantKiller extends Attacker{
    int killType(); // 1 INSTANT, 2 CLOSE;
}

interface Upgradable{
    Plant upgrade();
}
// add more interfaces here