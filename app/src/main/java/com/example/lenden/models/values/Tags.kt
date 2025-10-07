package com.example.lenden.models.values

import com.example.lenden.models.Tags


enum class DefaultTag(
    val id: Int,
    val tagName: String
) {
    // --- General / Multi-Category Tags ---
    BILL(1, "Bill"),
    SUBSCRIPTION(2, "Subscription"),
    EMI(3, "EMI"),
    REIMBURSABLE(4, "Reimbursable"),
    FAMILY(5, "Family"),
    PERSONAL(6, "Personal"),
    GIFT(7, "Gift"),

    // --- Tags for Food & Dining ---
    BREAKFAST(10, "Breakfast"),
    LUNCH(11, "Lunch"),
    DINNER(12, "Dinner"),
    SNACKS(13, "Snacks"),
    TAKEAWAY(14, "Takeaway"),
    DINE_IN(15, "Dine-in"),

    // --- Tags for Transportation ---
    COMMUTE(20, "Commute"),
    OFFICE_TRAVEL(21, "Office Travel"),
    PERSONAL_TRIP(22, "Personal Trip"),

    // --- Tags for Shopping & Personal ---
    CLOTHING(30, "Clothing"),
    FOOTWEAR(31, "Footwear"),
    ACCESSORIES(32, "Accessories"),
    SKINCARE(33, "Skincare"),
    GROOMING(34, "Grooming"),

    // --- Tags for Home & Utilities ---
    MAINTENANCE(40, "Maintenance"),
    REPAIR(41, "Repair"),
    HOME_DECOR(42, "Home Decor"),

    // --- Tags for Finance & Other ---
    VACATION(50, "Vacation"),
    BUSINESS_TRIP(51, "Business Trip"),
    MEDICAL(52, "Medical"),
    EDUCATION_FEE(53, "Education Fee"),
    EMERGENCY(54, "Emergency");


    fun toTag(): Tags {
        return Tags(
            id = this.id,
            name = this.tagName
        )
    }
}
