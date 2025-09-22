package rmp_2 // Пакет проекта; позволяет группировать файлы и импортировать их по имени пакета

fun main() { // Точка входа в приложение: функция main без параметров
    val manager = TicketManager() // val — неизменяемая переменная; создаём экземпляр класса TicketManager

    // Добавление билетов
    printSectionTitle("Добавление билетов") // вывод заголовка раздела
    val add1 = manager.addTicket(EventTicket("23.09.25", "Балет \"Кармен\"", "A12", 1200.0, false)) // создаём объект EventTicket и добавляем его; результат — Boolean
    println("  Добавлен билет 1: $add1") // интерполяция строки: $переменная вставляется в текст
    val add2 = manager.addTicket(EventTicket("24.09.25", "Кинопоказ \"Клаус\"", "B35", 450.0, true)) // второй билет
    println("  Добавлен билет 2: $add2")
    val add3 = manager.addTicket(EventTicket("25.09.25", "Театр \"Гамлет\"", "C07", 700.0, false)) // третий билет
    println("  Добавлен билет 3: $add3")
    val add4 = manager.addTicket(EventTicket("26.09.25", "Стендап \"Смешарики\"", "D22", 600.0, false)) // четвертый билет
    println("  Добавлен билет 4: $add4")
    val add5 = manager.addTicket(EventTicket("27.09.25", "Лекция \"Космос\"", "E41", 350.0, true)) // пятый билет
    println("  Добавлен билет 5: $add5")
    printTickets("Текущие билеты после добавления:", manager.getTickets()) // печатаем список — используем вспомогательную функцию

    // Поиск по критерию
    printSectionTitle("Поиск") // заголовок раздела
    val byTitle = manager.findTickets(TicketCriteria.TITLE, "Театр \"Гамлет\"") // вызываем метод поиска по названию
    printTickets("Найдено по названию 'Театр \"Гамлет\"':", byTitle) // печатаем найденные элементы

    // Фильтрация по предикату (только свободные)
    printSectionTitle("Фильтрация") // заголовок раздела
    val freeOnly = manager.filterTickets { !it.isBooked } // лямбда: для каждого билета (it) оставляем те, что не забронированы
    printTickets("Только свободные билеты:", freeOnly) // вывод результата

    // Использование метода-расширения для сортировки
    val sortedTickets = manager.getTickets().sortByPrice(SortCriteria.ASCENDING) // берём все билеты и сортируем функцией-расширением
    printSectionTitle("Сортировка по цене (возрастание)") // заголовок раздела
    printTickets(null, sortedTickets) // печать без дополнительного подзаголовка

    // Удаление (последний шаг)
    printSectionTitle("Удаление") // заголовок раздела
    val toRemove = EventTicket("24.09.25", "Кинопоказ \"Клаус\"", "B35", 450.0, true) // создаём объект, равный ранее добавленному
    println("  Удалён ли билет (24.09.25, Кинопоказ \"Клаус\", B35, 450.0, занят): ${manager.removeTicket(toRemove)}") // выводим результат удаления
    printTickets("Список после удаления:", manager.getTickets()) // печатаем итоговый список
}

private fun printTickets(title: String?, tickets: List<EventTicket>) { // private — видно только в этом файле; печатает список билетов
    if (title != null) println("  ${title}") // если заголовок не null — печатаем его
    if (tickets.isEmpty()) { // проверяем пустой ли список
        println("  (пусто)") // сообщение о пустом списке
        return // ранний выход из функции
    }
    tickets.forEachIndexed { index, t -> // перебор списка с индексом; t — текущий билет
        val status = if (t.isBooked) "забронировано" else "свободно" // тернарного оператора нет; используем if как выражение
        println("  ${index + 1}. ${t.date} | ${t.title} | место ${t.seat} | ${t.price} ₽ | ${status}") // вывод строки с интерполяцией
    }
}

private fun printSectionTitle(title: String) { // вспомогательная функция для красивого вывода разделов
    println() // пустая строка: визуальный отступ
    println("— ${title} —") // печать заголовка с тире по краям
}