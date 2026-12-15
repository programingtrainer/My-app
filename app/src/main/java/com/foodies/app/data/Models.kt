package com.foodies.app.data

data class MenuItem(val id: String, val name: String, val description: String, val price: Double)

data class Restaurant(
    val id: String,
    val name: String,
    val cuisine: String,
    val rating: Double,
    val etaMinutes: Int,
    val deliveryFee: Double,
    val menu: List<MenuItem>
)

/** Sample data for stage 1. Stage 2 replaces this with Room + a repository. */
object SampleData {
    val restaurants = listOf(
        Restaurant("r1", "برجر هاوس", "برجر", 4.6, 25, 10.0, listOf(
            MenuItem("m1", "كلاسيك برجر", "لحم بقري مع جبنة شيدر", 45.0),
            MenuItem("m2", "دبل تشيز", "قطعتين لحم وجبنة مضاعفة", 65.0),
            MenuItem("m3", "بطاطس مقرمشة", "حصة كبيرة", 18.0))),
        Restaurant("r2", "بيتزا نابولي", "بيتزا", 4.4, 35, 12.0, listOf(
            MenuItem("m4", "مارجريتا", "صلصة طماطم وموزاريلا", 55.0),
            MenuItem("m5", "بيبروني", "شرائح بيبروني حارة", 70.0))),
        Restaurant("r3", "مشويات الشام", "مشويات", 4.8, 40, 15.0, listOf(
            MenuItem("m6", "شاورما دجاج", "ساندوتش مع ثومية", 30.0),
            MenuItem("m7", "مشكل مشاوي", "كباب وشيش طاووق", 110.0))),
        Restaurant("r4", "سوشي زن", "آسيوي", 4.5, 45, 18.0, listOf(
            MenuItem("m8", "سلمون رول", "8 قطع", 80.0),
            MenuItem("m9", "رامن دجاج", "شوربة نودلز", 60.0)))
    )

    val cuisines: List<String> = restaurants.map { it.cuisine }.distinct()
    fun restaurant(id: String): Restaurant? = restaurants.firstOrNull { it.id == id }
}
