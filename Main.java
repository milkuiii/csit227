import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Iterator;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<Plant> plants = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.print("Game Mode: ");
        String mode = sc.nextLine();

        String input;
        do {
            //System.out.println(plants.size());
            System.out.print("Add a plant: ");
            input = sc.nextLine();
            switch (input) {
                case "DONE":
                    break;
                case "Wall Nut":
                    plants.add(new Plant.WallNut());
                    break;
                case "Sun-shroom":
                    if(mode.equals("Night")){
                        plants.add(new Mushroom.SunShroom(true));
                    } else {
                        plants.add(new Mushroom.SunShroom(false));
                    }
                    break;
                case "Puff-shroom":
                    if(mode.equals("Night")){
                        plants.add(new Mushroom.PuffShroom(true));
                        break;
                    }
                    plants.add(new Mushroom.PuffShroom(false));
                    break;
                case "Doom-shroom":
                    if(mode.equals("Night")){
                        plants.add(new Mushroom.DoomShroom(true));
                        break;
                    }
                    plants.add(new Mushroom.DoomShroom(false));
                    break;
                // add more plants here
                case "Sunflower":
                    plants.add(new Plant.Sunflower());
                    break;
                case "Twin Sunflower":
                    for(int i=0; i < plants.size();i++){
                        Plant currentPlant = plants.get(i);
                        if(currentPlant instanceof Plant.Sunflower){
                            plants.set(i, new Plant.TwinSunflower());
                            break;
                        }
                    }
                    break;
                case "Peashooter":
                    plants.add(new Plant.Peashooter());
                    break;
                case "Lily Pad":
                    plants.add(new Plant.LilyPad());
                    break;
                 case "Cattail":
                    for(int i=0; i < plants.size();i++){
                        Plant currentPlant = plants.get(i);
                        if(currentPlant instanceof Plant.LilyPad){
                            plants.set(i, new Plant.Cattail());
                            break;
                        }
                    }
                    break;
                case "Jalapeno":
                    plants.add(new Plant.Jalapeno());
                    break;
                case "Squash":
                    plants.add(new Plant.Squash());
                    break;
                
                case "Coffee Bean":
                    //LOOK FOR FIRST INSTANCE OF PLANT THAT IS ASLEEP THEN DIE
                    Plant.CoffeeBean temp = new Plant.CoffeeBean();
                    for(Plant s: plants){
                        //System.out.println(s);
                        if(s instanceof Mushroom && !((Mushroom)s).isAwake()){
                            //System.out.println(s);
                            ((Mushroom)s).awaken(temp);
                            break;
                        }
                        
                    }
                    //delete(temp);
                    //plants.add(new Plant.CoffeeBean());
                    break;
                default:
                    System.out.println(input + " is not a plant");
            }
        } while (!input.equals("DONE"));

        do {
            System.out.print("Do something: ");
            input = sc.nextLine();
            int temp, curr;
            switch (input) {
                case "DONE":
                    break;
                case "Produce Sun":
                    // add implementation here
                    temp = 0;
                    curr = 0;
                    for(Plant s : plants){
                        if(s instanceof SunProducer){
                            if(((SunProducer) s).produce_sun() == 0){
                                System.out.println(s.name + " is asleep and cannot produce sun");
                            } else {
                                System.out.printf("%s produces %d suns\n", s.name, ((SunProducer) s).produce_sun());
                            }
                            temp += ((SunProducer) s).produce_sun();
                            curr++;
                        }
                    }
                    System.out.printf("%d sun producers gather %d suns\n", curr, temp);
                    break;
                case "Attack":
                    temp = 0;
                    curr = 0;
                    // 1. Get an explicit Iterator for the plants list
                    Iterator<Plant> plantIterator = plants.iterator(); 
                
                    // 2. Use a while loop with the iterator's hasNext() and next()
                    while (plantIterator.hasNext()) {
                        Plant s = plantIterator.next();
                
                        if (s instanceof Attacker && s.isAlive()) {
                            // This part remains the same (no modification to the list)
                            temp += ((Attacker) s).attack();
                            curr++;
                        }
                
                        // if (s instanceof InstantKiller) { DISREGARD THIS BCS NO NEED TO REMOVE IF DEAD
                        //     //plantIterator.remove(); 
                        // }
                    }
 
                    System.out.printf("%d attackers dealing %d damage\n", curr, temp);
                    break;
                case "Attacker Status":
                    for(Plant s : plants){
                        if(s instanceof Attacker && s.isAlive()){
                            if(((Attacker)s).rangeType() == 1){
                                System.out.printf("%s can attack on a single line\n", s.name);
                            } else if (((Attacker)s).rangeType() == 2){
                                System.out.printf("%s can attack using area-of-effect\n", s.name);
                            } else if (((Attacker)s).rangeType() == 3){
                                System.out.printf("%s can attack only when enemy is nearby\n", s.name);
                            } else {
                                System.out.printf("%s can attack any enemies from anywhere\n", s.name);
                            }
                        }
                    }
                    break;
                case "Instant Kill Status":
                    boolean flag = false;
                    for(Plant s : plants){
                        if(s instanceof InstantKiller && s.isAlive()){
                            flag = true;
                            if(((InstantKiller)s).killType() == 1){
                               System.out.println(s.name + " can kill instantly");
                            } else if (((InstantKiller)s).killType() == 2){
                               System.out.println(s.name + " can kill on contact");
                            } 
                        }
                    }
                    if (flag == false){
                        System.out.println("You have no plants which can kill instantly");
                    }
                    break;
                // add more cases here
                case "Sort by HP":
                    Collections.sort(plants);
                    for (Plant s : plants) {
                        System.out.println(s);
                    }
                    break;
                case "Sort by Name":
                    plants.sort(new Plant.NameComparator());
                    for (Plant s : plants) {
                        System.out.println(s);
                    }
                    break;
                case "Sort by Sun Cost":
                    plants.sort(new Plant.SunComparator());
                    for (Plant s : plants) {
                        System.out.println(s);
                    }
                    break;
                default:
                    System.out.println("Unknown action: " + input);
            }
        } while (!input.equals("DONE"));
    }
}