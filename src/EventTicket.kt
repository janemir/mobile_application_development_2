package rmp_2 // Объявление пакета: пространство имён, где находятся классы этого файла

data class EventTicket( // data class автоматически генерирует equals/hashCode/toString/copy
    var date: String, // var — изменяемое свойство; тип String — строка (дата события)
    var title: String, // название события (балет, кино и т.п.)
    var seat: String, // место в зале (например, A12)
    var price: Double, // цена в виде числа с плавающей точкой
    var isBooked: Boolean // занято ли место: true/false
) // круглые скобки содержат свойства первичного конструктора

enum class TicketCriteria { // enum class — перечисление фиксированных значений
    DATE, TITLE, SEAT, PRICE, ISBOOKED // элементы перечисления
} // фигурные скобки ограничивают тело перечисления

enum class SortCriteria { // перечисление направлений сортировки
    ASCENDING, DESCENDING // по возрастанию, по убыванию
} 

interface TicketManagement { // interface — контракт: какие функции должен реализовать класс
    fun addTicket(ticket: EventTicket): Boolean // fun — объявление функции; возвращает Boolean
    fun removeTicket(ticket: EventTicket): Boolean // удаление из списка
    fun findTickets(criteria: TicketCriteria, value: Any): List<EventTicket> // поиск по критерию
    fun filterTickets(predicate: (EventTicket) -> Boolean): List<EventTicket> // фильтрация по лямбда-условию
    fun getTickets(): List<EventTicket> // вернуть неизменяемый список билетов
}

class TicketManager : TicketManagement { // класс реализует интерфейс после двоеточия
    private val tickets: MutableList<EventTicket> = mutableListOf() // private — доступ только внутри класса; MutableList — изменяемый список; mutableListOf() — создание пустого списка

    override fun addTicket(ticket: EventTicket): Boolean { // override — реализация метода интерфейса
        if (tickets.find { it.date == ticket.date && it.title == ticket.title && it.seat == ticket.seat } == null) { // if — условие; find { ... } — лямбда ищет первый элемент; it — текущий элемент списка
            tickets.add(ticket) // добавляем, если дубликат не найден
            return true // возвращаем true — добавление успешно
        }
        return false // иначе возвращаем false — такой билет уже есть
    }

    override fun removeTicket(ticket: EventTicket): Boolean { // удаление по совпадению объекта
        return tickets.remove(ticket) // remove возвращает Boolean, удалён ли элемент
    }

    override fun findTickets(criteria: TicketCriteria, value: Any): List<EventTicket> { // поиск по указанному полю
        return when (criteria) { // when — ветвление по значению (аналог switch)
            TicketCriteria.DATE -> tickets.filter { it.date == value as String } // filter — оставляет элементы, удовлетворяющие условию
            TicketCriteria.TITLE -> tickets.filter { it.title == value as String }
            TicketCriteria.SEAT -> tickets.filter { it.seat == value as String }
            TicketCriteria.PRICE -> tickets.filter { it.price == value as Double }
            TicketCriteria.ISBOOKED -> tickets.filter { it.isBooked == value as Boolean }
        } // результат — список подходящих билетов
    }

    override fun filterTickets(predicate: (EventTicket) -> Boolean): List<EventTicket> { // принимает функцию-условие
        return tickets.filter(predicate) // передаём предикат в стандартный filter
    }

    override fun getTickets(): List<EventTicket> = tickets.toList() // toList — создаёт копию как неизменяемый список
} // конец класса TicketManager

// Расширения
fun List<EventTicket>.sortByPrice(direction: SortCriteria): List<EventTicket> { // функция-расширение для List<EventTicket>
    return when (direction) { // when по направлению
        SortCriteria.ASCENDING -> this.sortedBy { it.price } // sortedBy — сортирует по ключу по возрастанию
        SortCriteria.DESCENDING -> this.sortedByDescending { it.price } // sortedByDescending — по убыванию
    }
} // конец функции расширения