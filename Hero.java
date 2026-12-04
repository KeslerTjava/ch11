public class Hero {
	private String name;
	private int Hp;
	private int power;
	private int HeroCount;
	private int maxHp;
	
	public Hero( String name, int maxHp, int power) {
		this.maxHp = maxHp;
		this.Hp = maxHp;
		this.HeroCount ++;
		this.name = name;
		this.power = power;
	}
	public int getName (){
			return name;
	}
	public int getHp() {
		return Hp;
	}
	public int getPower() {
		return power;
	}
	public static int getHeroCount()
	return HeroCount;
	}
	public boolean isDefeated() {
		if ( Hp == 0) {
			return true;
		}
		return false;
	}
	public void takeDamage ( int amount) {
		Hp = Hp - amount;
		if ( Hp < 0) {
			Hp = 0; 
		}
		return Hp;
	}
	public void heal ( int amount) {
		Hp = Hp + amount;
		if ( Hp > this.maxHp) {
			Hp = this.maxHp;
		}
		return Hp;
	}
	public boolean attack(Hero target) {
		if (this.getName().equals(target.getName())) {
			return false;
		} else { 
			target.Hp -= this.power;
			return true;
		}
}


