import java.io.File
import kotlin.math.pow


data class Customer (
    val id: Long,
    val name: String,
    val surname: String,
    val middleName: String,
    val address: String,
    val creditCardNumber: Long,
    val bankAccountNumber: Long
)


fun main() {
    val filename = "data.txt"
    val file = File(filename)
    val customers = mutableListOf<Customer>()
    if (!file.exists()) {
        file.createNewFile()
        println("Error: Could not open file $filename for reading. The file was created.")
    }else{
        customers.addAll(readCustomersFromFile(filename))
    }

    while (true) {
        println("Выберите действие:")
        println("1 - Добавить запись")
        println("2 - Удалить запись по id")
        println("3 - Вывести все данные")
        println("4 - Список покупок в алфавитном порядке")
        println("5 - Список покупцев, у которых номер кредитной карты находится в заданом интервале.")
        println("6 - Список покупателей, у которых номер банковского счета заканчивается на вказаную цифру.")
        println("7 - Закончить работу")
        val userChoice = readln().toInt()

        when (userChoice) {
            1 -> customers.add(readCustomerFromTerminal())
            2 -> {
                println("Введите id:")
                customers.removeAt(readln().toInt())
            }
            3 -> printCustomers(customers)
            4 ->printCustomers(customers.sortedBy { it.surname })
            5 -> {
                println("Введите минимум:")
                val minCCN = readln().toLong()
                println("Введите максимум:")
                val maxCCN = readln().toLong()
                printCustomers(customers.filter { it.creditCardNumber in minCCN..maxCCN })
            }
            6 -> {
                println("Последняя цифра:")
                val accountEnding = readln().toLong()
                printCustomers(customers.filter { (it.bankAccountNumber % 10 == accountEnding) })
            }
            7-> {
                writeCustomersToFile(customers,filename)
                return
            }

        }
    }
}

fun readCustomerFromTerminal(): Customer {
    println("Enter customer ID:")
    val id = readln().toLong()
    println("Enter customer surname:")
    val surname = readln()
    println("Enter customer name:")
    val name = readln()
    println("Enter customer middle name:")
    val middleName = readln()
    println("Enter customer address:")
    val address = readln()
    println("Enter customer credit card number:")
    val creditCardNumber = readln().toLong()
    println("Enter customer bank account number:")
    val bankAccountNumber = readln().toLong()
    return Customer(id, surname, name, middleName, address, creditCardNumber, bankAccountNumber)
}



fun printCustomers(customers: List<Customer>) {
    println("----------------------------------------")
    customers.forEach { customer ->
        println(
            """
            ID: ${customer.id}
            ${customer.surname} ${customer.name} ${customer.middleName}
            address: ${customer.address}
            credit card number: ${customer.creditCardNumber}
            bank account number: ${customer.bankAccountNumber}
        """.trimIndent()
        )
    }
    println("----------------------------------------")
}

fun readCustomersFromFile(filename: String): MutableList<Customer> {
    val customers = mutableListOf<Customer>()
    val lines = File(filename).readLines()
    val n = lines[0].toInt()
    for (i in 0..<n) {
        val customer = Customer(
            id = lines[i * 5 + 1].toLong(),
            surname = lines[i * 5 + 2].split(" ")[0],
            name = lines[i * 5 + 2].split(" ")[1],
            middleName = lines[i * 5 + 2].split(" ")[2],
            address = lines[i * 5 + 3],
            creditCardNumber = lines[i * 5 + 4].toLong(),
            bankAccountNumber = lines[i * 5 + 5].toLong()
        )
        customers.add(customer)
    }

    return customers
}

fun writeCustomersToFile(customers: List<Customer>, filename: String) {
    File(filename).printWriter().use { out ->
        out.println(customers.size)
        customers.forEach { c ->
            out.println(c.id)
            out.println("${c.surname} ${c.name} ${c.middleName}")
            out.println(c.address)
            out.println(c.creditCardNumber)
            out.println(c.bankAccountNumber)
        }
    }
}