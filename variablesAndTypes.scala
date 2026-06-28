// val is to unmutable values
// var is to mutable values

// // use double quotes ""
val name: String = "Fred"

// Int -> integer numbers
var age: Int = 20
age = 29

// Long -> big numbers
val size: Long = 800000000L

// Double -> decimal numbers
val price: Double = 19.9
val height: Double = 2.87

// Float -> decimal with less precision
val temperature: Float = 35.6f
val price: Float = 10.9f

// Boolean -> true or false
var isOn: Boolean = true

// Char -> unique char
// use single quotes ''
val firstLetter: Char = 'A'
val vogal: Char = 'O'

// Byte -> small integers
// -128 to 127
var waterml: Byte = 100

// Short -> an integer smaller than int but larger than Byte
val stock: Short = 1000

// Any type
var something: Any = "dog"
var age: Any = 29

// Unit -> function returns nothing
def sayHello(): Unit = println("Unit: this function only prints something")


val nickname: Option[String] = Some("Fred")
val emptyNickname: Option[String] = None
