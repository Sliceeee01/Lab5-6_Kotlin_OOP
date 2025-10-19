import characters.Enemy

fun main() {

//    val naruto = characters.Hero()
//    naruto.name = "Наруто Узумаки"
//    naruto.gender = "Мужской"
//    naruto.role = "Хокаге"
//    naruto.hp = 200
//    naruto.mp = 150
//    naruto.level = 80
//    naruto.element = "Ветер"
//
//    val sasuke = characters.Hero()
//    sasuke.name = "Саске Учиха"
//    sasuke.gender = "Мужской"
//    sasuke.role = "Шиной-отступник"
//    sasuke.hp = 120
//    sasuke.mp = 180
//    sasuke.level = 75
//    sasuke.element = "Огонь"
//
//    val gojo = characters.Hero()
//    gojo.name = "Годжо Сатору"
//    gojo.gender = "Мужской"
//    gojo.role = "Маг Проклятий"
//    gojo.hp = 160
//    gojo.mp = 300
//    gojo.level = 90
//    gojo.element = "Бесконечность"
//
//    println("ИНФОРМАЦИЯ О ГЕРОЯХ")
//    printHeroInfo(naruto)
//    printHeroInfo(sasuke)
//    printHeroInfo(gojo)
//
//    val customHero = characters.Hero()
//    createCustomHero(customHero)
//    printHeroInfo(customHero)
//}
//
//fun printHeroInfo(hero: characters.Hero) {
//    println("""
//        Имя: ${hero.name}
//        Пол: ${hero.gender}
//        Класс: ${hero.role}
//        Здоровье: ${hero.hp}
//        Мана: ${hero.mp}
//        Уровень: ${hero.level}
//        Стихия: ${hero.element}
//
//    """.trimIndent())
//}

//fun createCustomHero(hero: Hero) {
//    println("\n=== СОЗДАНИЕ НОВОГО ГЕРОЯ ===")
//    print("Введите имя героя: ")
//    hero.name = readln()
//    print("Введите пол героя: ")
//    hero.gender = readln()
//    print("Введите класс героя: ")
//    hero.role = readln()
//    print("Введите здоровье героя: ")
//    hero.hp = readln().toInt()
//    print("Введите ману героя: ")
//    hero.mp = readln().toInt()
//    print("Введите уровень героя: ")
//    hero.level = readln().toInt()
//    print("Введите стихию героя: ")
//    hero.element = readln()

//}
    fun main() {

//        println("ЗАДАНИЕ 1")
//        val sword = Weapon()
//        sword.name = "Меч воина"
//        sword.damage = 25
//        sword.type = "Острое"
//        sword.showInfo()
//        sword.use()
//        sword.upgrade(5)
//        sword.showInfo()
//
//        println("\nЗАДАНИЕ 2")
//        val student = Student()
//        student.name = "Денис"
//        student.age = 18
//        student.introduce()
//        student.haveBirthday()
//
//        println("ЗАДАНИЕ 3")
//        val student1 = Student()
//        student1.name = "Иван"
//        student1.age = 19
//
//        val student2 = Student()
//        student2.name = "Денис"
//        student2.age = 20
//
//        val group = Group()
//        group.groupName = "ИСП-231"
//
//        group.addStudent(student1)
//        group.addStudent(student2)
//
//        group.listStudents()
//        group.celebrateBirthdays()
//        group.listStudents()
//
//        println("ЗАДАНИЕ 4")
//        val calculator = GeometryCalculator()
//
//        println("ПРЯМОУГОЛЬНИКИ")
//        calculator.rectangleInfo(4, 5)
//        calculator.rectangleInfo(3, 6)
//
//        println("ОКРУЖНОСТИ")
//        calculator.circleInfo(5.0)
//        calculator.circleInfo(10.0)
//
//        println("ТРЕУГОЛЬНИКИ")
//        calculator.triangleInfo(3, 4, 5)
//        calculator.triangleInfo(5, 5, 5)
//        calculator.triangleInfo(2, 3, 4)
   }


//        val quest = Quest.Quest(title = "Охота на гоблинов", duration = 2, reward = 3400, difficulty = "легкий")
//        quest.printInfo()

//        val sword = Item(name = "Меч", price = 45000)
//        val potion = Item(name = "Зелье маны", price = 350)
//        sword.displayInfo()
//        potion.displayInfo()


//    val urgentContract = Contract(
//        clientName = "Торговец Грам",
//        taskDescription = "Сопровождение каравана",
//        reward = 1500,
//        isUrgent = true
//    )
//    urgentContract.printContractInfo()
//    println()
//    val normalContract = Contract(
//        clientName = "Безымянный",
//        taskDescription = "Уничтожить крыс в подвале",
//        reward = 100
//    )
//    normalContract.printContractInfo()

//    val fireSpell = Spell(name = "Огненная стена", width = 5, height = 3, symbol = "🔥")
//    println(fireSpell.description())

//    val enemy1 = Enemy(name = "Гоблин", hp = 30)
//    println("${enemy1.name}: ${enemy1.getThreatLevel()}")
//
//    val enemy2 = Enemy(name = "Орк", hp = 100)
//    println("${enemy2.name}: ${enemy2.getThreatLevel()}")
//
//    val enemy3 = Enemy(name = "Дракон", hp = 200)
//    println("${enemy3.name}: ${enemy3.getThreatLevel()}")
//
//    val zombie = Enemy(name = "Зомби", hp = -100)
//    println("${zombie.name}: ${zombie.getThreatLevel()}")


//        val quest1 = Quest(title = "Охота", duration = 2, reward = 300, difficulty = "Средний")
//        println("Золото в час: ${quest1.goldPerHour()}") // 150
//
//        val quest2 = Quest(title = "Рыбалка", duration = 0, reward = 500, difficulty = "Лёгкий")
//        println("Золото в час: ${quest2.goldPerHour()}") // 0
//
//        val quest3 = Quest(title = "Неверный квест", duration = -2, reward = 100, difficulty = "Лёгкий")
//        println("Золото в час: ${quest3.goldPerHour()}") // 0 с сообщением об ошибке

//1
//        val sword = Item("Меч дракона", "оружие", 500)
//        val armor = Item("Кожаный доспех", "броня", 200)
//        val potion = Item("Зелье здоровья", "зелье") // value = 0
//
//        sword.printInfo()
//        armor.printInfo()
//        potion.printInfo()

//2
//      val forest = Location("Темный лес", "Высокий", 5)
//        val village = Location("Тихая деревня", "Низкий", 1)
//        val cave = Location()
//
//        forest.printInfo()
//        village.printInfo()
//        cave.printInfo()

//3

//    val hero = Hero("Мерлин", level = 3)
//
//    val smallSpell = Spell("Огонь", 3, 3, "*")
//    val bigSpell = Spell("Очень длинное название заклинания", 6, 6, "*")
//
//    println("${hero.name} может кастовать ${smallSpell.name}: ${hero.canCast(smallSpell)}")
//    println("${hero.name} может кастовать ${bigSpell.name}: ${hero.canCast(bigSpell)}")

//4
//    val weakEnemy = Enemy("Гоблин", 30, "Земля", 1)
//    val strongEnemy = Enemy("Орк", 100, "Огонь", 3)
//    val boss = Enemy("Дракон", 500, "Огонь", 5)
//
//    weakEnemy.printEnemyInfo()
//    println()
//    strongEnemy.printEnemyInfo()
//    println()
//    boss.printEnemyInfo()








}

