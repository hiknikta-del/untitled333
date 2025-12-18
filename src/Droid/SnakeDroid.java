package Droid;


public class SnakeDroid extends BlankDroid{
    protected int poison=3;

    public SnakeDroid(String name) {
        super(name);
        this.health= 4;
        this.damage =1;
        this.type ="Snake";

    }

    @Override
    public void attack(BlankDroid target){

        if(this.health<=0) {System.out.println("U scream at " +this.type+" "+this.name+ " corpse to attack.It doesn't move" );
        } else if (target.health<=0) { System.out.println(this.type+" "+this.name +" bites the corpse of "+target.type+" "+ target.name + " ,it brings no use");

        }
        System.out.println(this.type+" "+this.name+ " attacks " +target.type+" "+target.name );
        System.out.println("Its thin fangs strike deep, injecting venom into "+target.type+" "+target.name+" flesh");
        target.health -= this.damage;
        System.out.println(target.type+" "+target.name +"received"+ this.damage+ " damage, remaining HP "+target.health);
        System.out.println(target.type+" "+target.name +" was poisoned, poison intensity 3");
        target.poisoned =poison;
    }
}



