package taxipark

/*
 * Task #1. Find all the drivers who performed no trips.
 */
fun TaxiPark.findFakeDrivers(): Set<Driver> =
    allDrivers - trips.map { it.driver }.toSet()
/*
 * Task #2. Find all the clients who completed at least the given number of trips.
 */
fun TaxiPark.findFaithfulPassengers(minTrips: Int): Set<Passenger> =
    allPassengers.filter { p ->
        trips.count { p in it.passengers } >= minTrips
    }.toSet()
/*
 * Task #3. Find all the passengers, who were taken by a given driver more than once.
 */
fun TaxiPark.findFrequentPassengers(driver: Driver): Set<Passenger> =
    allPassengers.filter { p ->
        trips.count { it.driver == driver && p in it.passengers } > 1
    }.toSet()
/*
 * Task #4. Find the passengers who had a discount for majority of their trips.
 */
fun TaxiPark.findSmartPassengers(): Set<Passenger> =
    allPassengers.filter { p ->
        val tripsWithPassenger = trips.filter { p in it.passengers }
        val withDiscount = tripsWithPassenger.count { it.discount != null }
        val withoutDiscount = tripsWithPassenger.count { it.discount == null }
        withDiscount > withoutDiscount
    }.toSet()
/*
 * Task #5. Find the most frequent trip duration among minute periods 0..9, 10..19, 20..29, and so on.
 * Return any period if many are the most frequent, return `null` if there're no trips.
 */
fun TaxiPark.findTheMostFrequentTripDurationPeriod(): IntRange? {
    if (trips.isEmpty()) return null
    val periods = trips.groupBy { trip ->
        val start = (trip.duration / 10) * 10
        val end = start + 9
        start..end
    }
    return periods.maxByOrNull { it.value.size }?.key
}
/*
 * Task #6.
 * Check whether 20% of the drivers contribute 80% of the income.
 */
fun TaxiPark.checkParetoPrinciple(): Boolean {
    if (trips.isEmpty()) return false

    val totalIncome = trips.sumOf { it.cost }
    val sortedDriversIncome = trips
        .groupBy { it.driver }
        .map { it.value.sumOf { trip -> trip.cost } }
        .sortedDescending()

    val topDriversCount = (allDrivers.size * 0.2).toInt()
    val topDriversIncome = sortedDriversIncome.take(topDriversCount).sum()

    return topDriversIncome >= totalIncome * 0.8
}