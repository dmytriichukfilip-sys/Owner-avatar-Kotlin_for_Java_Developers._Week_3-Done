package nicestring

fun String.isNice(): Boolean {
    // Умова 1: Не містить "bu", "ba" або "be"
    // none повертає true, якщо жоден елемент не відповідає умові
    val condition1 = listOf("bu", "ba", "be").none { this.contains(it) }

    // Умова 2: Містить принаймні три голосні (a, e, i, o, u)
    val condition2 = this.count { it in "aeiou" } >= 3

    // Умова 3: Містить подвійну літеру (наприклад, "aa", "bb")
    // zipWithNext створює пари сусідніх символів: (s[0], s[1]), (s[1], s[2])...
    val condition3 = this.zipWithNext().any { (first, second) -> first == second }

    // Рахуємо, скільки умов виконано
    val satisfiedConditions = listOf(condition1, condition2, condition3).count { it }

    return satisfiedConditions >= 2
}