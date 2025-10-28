public class Monster {
    private int arms, eyes, buttons;
    private String name;

    public static void main(String[] args) {
        
    }

    public Monster(){

    }

    public Monster(int a, int e, int b, String n){
        this.arms = a;
        this.eyes = e;
        this.buttons = b;
        this.name = n;

    }

    public void setArms(int a){
        this.arms = a;
    }

    public void setEyes(int e){
        this.eyes = e;
    }

    public void setButtons(int b){
        this.buttons = b;
    }

    public void setName(String n){
        this.name = n;
    }

    public int getArms(){
        return this.arms;
    }

    public int getEyes(){
        return this.eyes;
    }

    public int getButtons(){
        return this.buttons;
    }

    public String getName(){
        return this.name;
    }

    public String twoString(){
        return "eyes: " + eyes + "buttons: " + buttons + "arms: " + arms + "name: " + name;
    }

    
       

}