package com.example.lenden.models.values

import com.example.lenden.models.Category


enum class DefaultCategory(
    val id: Int,
    val categoryName: String,
    val iconIdentifier: String,
    val parentId: Int? = null
) {
    // --- Food & Dining ---
    FOOD_AND_DINING(1, "Food & Dining", "outline_food_bank_24", null),
    FOOD_GROCERIES(2, "Groceries", "ic_shopping_cart", 1),
    RESTAURANTS_DINING(3, "Restaurants", "ic_utensils", 1),
    ONLINE_ORDERS(4, "Online Orders", "ic_mobile_alt", 1),

    // --- Home & Utilities ---
    HOME_AND_UTILITIES(10, "Home & Utilities", "ic_home_main", null),
    RENT(11, "Rent", "ic_home", 10),
    ELECTRICITY_BILL(12, "Electricity Bill", "ic_bolt", 10),
    WATER_BILL(13, "Water Bill", "ic_tint", 10),
    GAS_BILL(14, "Gas", "ic_fire", 10),
    INTERNET_TV(15, "Internet & TV", "ic_wifi", 10),
    MOBILE_RECHARGE(16, "Mobile", "ic_phone", 10),
    DOMESTIC_HELP(17, "Domestic Help", "ic_broom", 10),

    // --- Transportation ---
    TRANSPORTATION(20, "Transportation", "ic_transport_main", null),
    FUEL(21, "Fuel", "ic_gas_pump", 20),
    CABS_AUTO(22, "Cabs & Auto", "ic_taxi", 20),
    PUBLIC_TRANSPORT(23, "Public Transport", "ic_bus", 20),
    VEHICLE_MAINTENANCE(24, "Maintenance", "ic_tools", 20),

    // --- Shopping & Personal ---
    SHOPPING_AND_PERSONAL(30, "Shopping & Personal", "ic_bag_main", null),
    SHOPPING_CLOTHING(31, "Clothing & Apparel", "ic_tshirt", 30),
    ELECTRONICS(32, "Electronics", "ic_laptop", 30),
    HEALTH_WELLNESS(33, "Health & Wellness", "ic_heartbeat", 30),
    SALON_GROOMING(34, "Salon & Grooming", "ic_cut", 30),
    GIFTS(35, "Gifts", "ic_gift", 30),

    // --- Finance & Other ---
    FINANCE_AND_OTHER(40, "Finance & Other", "ic_finance_main", null),
    EDUCATION(41, "Education", "ic_graduation_cap", 40),
    ENTERTAINMENT(42, "Entertainment", "ic_film", 40),
    TRAVEL_VACATION(43, "Travel & Vacation", "ic_plane", 40),
    EMI_LOAN(44, "EMI / Loan", "ic_file_invoice_dollar", 40),
    INVESTMENTS(45, "Investments", "ic_chart_line", 40),
    OTHER(46, "Other", "ic_asterisk", 40);

    fun toCategory(): Category {
        return Category(
            id = this.id,
            name = this.categoryName,
            icon = this.iconIdentifier,
            parentId = this.parentId
        )
    }
}
