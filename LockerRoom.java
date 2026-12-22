public class LockerRoom {
    private Locker[] lockers;
    private int count;

    public LockerRoom(int capacity) {
        if (capacity < 1 || capacity > 1000) {
            throw new IllegalArgumentException("the number of lockers must be 1-1000");
        }
        lockers = new Locker[capacity];
        count = 0;
    }

    public void addLocker(int size) {
        if (count == lockers.length) {
            throw new IllegalArgumentException("the locker room is full");
        }
        lockers[count] = new Locker(count + 1, size);
        count++;
    }

    public String put(Student student) {
        if (find(student.getName()) != null) {
            return "Error: " + student.getName() + " already has a locker";
        }
        Locker best = null;
        for (int i = 0; i < count; i++) {
            Locker locker = lockers[i];
            if (locker.isFree() && locker.getSize() >= student.getBagSize()) {
                if (best == null || locker.getSize() < best.getSize()) {
                    best = locker;
                }
            }
        }
        if (best == null) {
            return "Error: no free locker for " + student.getName();
        }
        best.put(student);
        return student.getName() + " -> locker " + best.getNumber() + " (" + best.getSize() + " l)";
    }

    public String take(String name) {
        Locker locker = find(name);
        if (locker == null) {
            return "Error: " + name + " has no locker";
        }
        locker.take();
        return name + " took the bag from locker " + locker.getNumber();
    }

    public String where(String name) {
        Locker locker = find(name);
        if (locker == null) {
            return "Error: " + name + " has no locker";
        }
        return name + ": locker " + locker.getNumber();
    }

    public void printStatus() {
        for (int i = 0; i < count; i++) {
            System.out.println(describe(lockers[i]));
        }
    }

    public void printReport() {
        int occupied = 0;
        int freeVolume = 0;
        int occupiedVolume = 0;
        int bagsVolume = 0;
        for (int i = 0; i < count; i++) {
            Locker locker = lockers[i];
            if (locker.isFree()) {
                System.out.println(describe(locker));
                freeVolume += locker.getSize();
            } else {
                System.out.println(describe(locker) + ", empty " + locker.getEmptySpace() + " l");
                occupied++;
                occupiedVolume += locker.getSize();
                bagsVolume += locker.getOwner().getBagSize();
            }
        }
        System.out.println("Occupied lockers: " + occupied + " of " + count);
        System.out.println("Free volume: " + freeVolume + " l");
        System.out.println("Occupied volume: " + occupiedVolume + " l (bags " + bagsVolume
                + " l, empty " + (occupiedVolume - bagsVolume) + " l)");
    }

    private Locker find(String name) {
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree() && lockers[i].getOwner().getName().equals(name)) {
                return lockers[i];
            }
        }
        return null;
    }

    private String describe(Locker locker) {
        String text = "Locker " + locker.getNumber() + " (" + locker.getSize() + " l): ";
        if (locker.isFree()) {
            return text + "free";
        }
        return text + locker.getOwner().getName() + ", bag " + locker.getOwner().getBagSize() + " l";
    }
}
