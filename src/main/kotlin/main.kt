import java.io.File





fun main() {
    val filename = "data.txt"
    val file = File(filename)
    var customers =LinkList()
    if (!file.exists()) {
        file.createNewFile()
        println("Error: Could not open file $filename for reading. The file was created.")
    }else{
        customers = readCustomersFromFile(filename)
    }

    while (true) {
        println("Выберите действие:")
        println("1 - Добавить запись")
        println("2 - Удалить запись по id")
        println("3 - Вывести все данные")
        println("4 - Список покупателей с определенным именем")
        println("5 - Список покупателей, у которых номер кредитной карты находится в определенном диапазоне")
        println("6 - Список покупателей, адрес которых содержит определенную последовательность букв (например, имя города)")
        println("7 - Список покупателей, у которых номер банковского счета заканчивается на определенную цифру")
        println("8 - Полная информация о клиенте по его id")
        println("9 - Закончить работу")

        val userChoice = readln().toInt()

        when (userChoice) {
            1 -> customers.add(readCustomerFromTerminal())
            2 -> {
                println("Введите id:")
                customers.remove(readln().toLong())
            }
            3 -> customers.print()

            4 -> {
            println("Введите имя покупателя:")
            val name = readln()
            val customersByName = customers.filterByName(name)
            println("Покупатели с именем $name:")
            customersByName.print()
            }
            5 -> {
                println("Введите минимум:")
                val minCCN = readln().toLong()
                println("Введите максимум:")
                val maxCCN = readln().toLong()
                val customersInCreditCardRange = customers.filterByCCNRange(minCCN,maxCCN)
                println("Покупатели с номером кредитной карты в диапазоне $minCCN-$maxCCN:")
                customersInCreditCardRange.print()
            }
            6 -> {
                println("Введите последовательность:")
                val sequence = readln()
                val customersByAddress = customers.filterByAddresSequence(sequence)
                println("Покупатели с адресом, содержащим $sequence:")
                customersByAddress.print()
            }
            7 -> {
                println("Введите цифру:")
                val digit = readln().toLong()
                val customersByBankAccountEnd = customers.filterByBANLastDigit(digit)
                println("Покупатели с номером банковского счета, заканчивающимся на $digit:")
                customersByBankAccountEnd.print()
            }
            8 -> {
                println("Введите id:")
                val customerId = readln().toLong()
                val customer = customers.findById(customerId)
                if (customer != null) {
                    println("--- Полная информация о клиенте с id $customerId: ---")
                    println("ID: ${customer.id}")
                    println("Фамилия, имя, отчество: ${customer.surname} ${customer.name} ${customer.middleName}")
                    println("Адрес: ${customer.address}")
                    println("Номер кредитной карты: ${customer.creditCardNumber}")
                    println("Номер банковского счета: ${customer.bankAccountNumber}")
                } else {
                    println("Клиент с указанным id не найден")
                }
            }
            9->{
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

fun readCustomersFromFile(filename: String): LinkList {
    val customers = LinkList()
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

fun writeCustomersToFile(customers: LinkList, filename: String) {
    val customersList = customers.toList()

    File(filename).printWriter().use { out ->
        out.println(customers.getSize())
        customersList.forEach { c ->
            out.println(c.id)
            out.println("${c.surname} ${c.name} ${c.middleName}")
            out.println(c.address)
            out.println(c.creditCardNumber)
            out.println(c.bankAccountNumber)
        }
    }
}