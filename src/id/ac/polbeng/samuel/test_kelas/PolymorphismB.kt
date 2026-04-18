package id.ac.polbeng.samuel.test_kelas


open class MyBase {

    open fun think() {
        println("Hey!! I am thinking")
    }
}

class MyDerived : MyBase() {

    override fun think() {
        println("I am from Child")
    }
}