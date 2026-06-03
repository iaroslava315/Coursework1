
void main() {

    Employee aAA = new Employee("Алекс", "Александрович", "Аверин", 4, 400);
    Employee bBB = new Employee("Борис", "Борисович", "Буклер", 1, 300);
    Employee cCC = new Employee("Сергей", "Сергеевис", "Смирнов", 2, 350);
    Employee eEE = new Employee("Алекс", "Александрович", "Аверин", 2, 400);

    System.out.println(aAA);
    System.out.println(bBB);
    System.out.println(cCC);
    System.out.println(eEE);

    if (aAA.equals(bBB)) {
        System.out.println(true);
    } else {
        System.out.println(false);
    }

    if (aAA.equals(eEE)) {
        System.out.println(true);
    } else {
        System.out.println(false);
    }

  aAA.printShortInfo();
    bBB.printShortInfo();
    cCC.printShortInfo();
    eEE.printShortInfo();





}
