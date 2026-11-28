public class RPGDemo {

    static class Sword {
        private int level;
        private final double baseDamage;

        public Sword(double baseDamage, int level) {
            this.baseDamage = baseDamage;
            this.level = Math.max(1, level);
        }

        public void levelUp() {
            this.level++;
        }

        public int getLevel() {
            return level;
        }

        public double getDamage() {
            return baseDamage * (1.0 + 0.1 * level);
        }

        public double getRunSpeedDecrease(double baseRunSpeed) {
            return baseRunSpeed * (0.1 + 0.04 * level);
        }
    }

    static class Shield {
        private int level;
        private final double baseDefense;

        public Shield(double baseDefense, int level) {
            this.baseDefense = baseDefense;
            this.level = Math.max(1, level);
        }

        public void levelUp() {
            this.level++;
        }

        public int getLevel() {
            return level;
        }

        public double getDefense() {
            return baseDefense * (1.0 + 0.05 * level);
        }

        public double getRunSpeedDecrease(double baseRunSpeed) {
            return baseRunSpeed * (0.1 + 0.08 * level);
        }
    }

    static class Character {
        private final String name;
        private int level;
        private final double baseRunSpeed;
        private double currentHp;
        private double currentMana;
        private Sword sword;
        private Shield shield;

        public Character(String name, int level, double baseRunSpeed) {
            this.name = name;
            this.level = Math.max(1, level);
            this.baseRunSpeed = baseRunSpeed;
            this.currentHp = getMaxHp();
            this.currentMana = getMaxMana();
        }

        public void levelUp() {
            double oldMaxHp = getMaxHp();
            this.level++;
            double newMaxHp = getMaxHp();
            this.currentHp = Math.min(newMaxHp, this.currentHp + (newMaxHp - oldMaxHp));
            this.currentMana = Math.min(getMaxMana(), this.currentMana);
        }

        public double getMaxHp() {
            return 100.0 + 10.0 * level;
        }

        public double getMaxMana() {
            return 50.0 + 2.0 * level;
        }

        public double getMaxRunSpeed() {
            return baseRunSpeed * (0.1 + 0.03 * level);
        }

        public double getRunSpeed() {
            double speed = getMaxRunSpeed();
            if (sword != null) {
                speed -= sword.getRunSpeedDecrease(baseRunSpeed);
            }
            if (shield != null) {
                speed -= shield.getRunSpeedDecrease(baseRunSpeed);
            }
            return Math.max(0.0, speed);
        }

        public void equipSword(Sword sword) {
            this.sword = sword;
        }

        public void unequipSword() {
            this.sword = null;
        }

        public void equipShield(Shield shield) {
            this.shield = shield;
        }

        public void unequipShield() {
            this.shield = null;
        }

        public double attack(Character target) {
            if (sword == null) {
                return 0.0;
            }
            double rawDamage = sword.getDamage();
            target.receiveSwordAttack(rawDamage);
            return rawDamage;
        }

        public void receiveSwordAttack(double incomingDamage) {
            double defense = (shield != null) ? shield.getDefense() : 0.0;
            double finalDamage = Math.max(0.0, incomingDamage - defense);
            this.currentHp = Math.max(0.0, this.currentHp - finalDamage);
        }

        public double getCurrentHp() {
            return currentHp;
        }

        public double getCurrentMana() {
            return currentMana;
        }

        public String getName() {
            return name;
        }
    }

    public static void main(String[] args) {
        Character alice = new Character("Alice", 1, 10.0);
        Character bob = new Character("Bob", 1, 10.0);

        Sword ironSword = new Sword(20.0, 1);
        Shield woodenShield = new Shield(10.0, 1);

        alice.equipSword(ironSword);
        bob.equipShield(woodenShield);

        alice.attack(bob);
        System.out.println("Bob HP after attack: " + bob.getCurrentHp());
        System.out.println("Alice run speed: " + alice.getRunSpeed());
        System.out.println("Bob run speed: " + bob.getRunSpeed());
    }
}