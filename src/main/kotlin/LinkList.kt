data class Customer (
    val id: Long,
    val name: String,
    val surname: String,
    val middleName: String,
    val address: String,
    val creditCardNumber: Long,
    val bankAccountNumber: Long
)
class LinkList {
    private class Node(val customer: Customer) {
        var next: Node? = null
    }

    private var head: Node? = null
    private var tail: Node? = null
    private var size = 0

    fun add(customer: Customer) {
        val newNode = Node(customer)
        if (head == null) {
            head = newNode
            tail = newNode
        } else {
            tail?.next = newNode
            tail = newNode
        }
        size++
    }

    fun print() {
        var current = head
        while (current != null) {
            println(current.customer)
            current = current.next
        }
    }

    fun getSize() = size

    fun remove(id: Long) {
        if (head == null) {
            return
        }
        if (head?.customer?.id == id) {
            val temp = head
            head = head?.next
            temp?.next = null
            size--
            return
        }
        var current = head
        while (current?.next != null) {
            if (current.next?.customer?.id == id) {
                val temp = current.next
                current.next = current.next?.next
                temp?.next = null
                size--
                return
            }
            current = current.next
        }
    }

    fun filterByName(name: String): LinkList {
        val result = LinkList()
        var current = head
        while (current != null) {
            if (current.customer.name == name) {
                result.add(current.customer)
            }
            current = current.next
        }
        return result

    }

    fun filterByCCNRange(minCCN: Long, maxCCN: Long): LinkList {
        val result = LinkList()
        var current = head
        while (current != null) {
            if (current.customer.creditCardNumber in minCCN..maxCCN) {
                result.add(current.customer)
            }
            current = current.next
        }
        return result
    }

    fun filterByAddresSequence(sequence: String): LinkList {
        val result = LinkList()
        var current = head
        while (current != null) {
            if (current.customer.address.contains(sequence)) {
                result.add(current.customer)
            }
            current = current.next
        }
        return result
    }

    fun filterByBANLastDigit(digit: Long): LinkList {
        val result = LinkList()
        var current = head
        while (current != null) {
            if (current.customer.bankAccountNumber % 10 == digit) {
                result.add(current.customer)
            }
            current = current.next
        }
        return result
    }

    fun findById(customerId: Long): Customer? {
        var current = head
        while (current != null) {
            if (current.customer.id == customerId) {
                return current.customer
            }
            current = current.next
        }
        return null;
    }

    fun toList(): MutableList<Customer> {
        val list = mutableListOf<Customer>()
        var current = head
        while (current != null) {
            list.add(current.customer)
            current = current.next
        }
        return list
    }

}