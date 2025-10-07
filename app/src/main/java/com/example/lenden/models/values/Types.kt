package com.example.lenden.models.values

import com.example.lenden.models.Type

enum class PaymentType(
    val id: Int,
    val typeName: String,
    val iconIdentifier: String
) {
    CASH(1, "Cash", "ic_cash"),
    UPI(2, "UPI", "ic_upi"),
    DEBIT_CARD(3, "Debit Card", "ic_debit_card"),
    CREDIT_CARD(4, "Credit Card", "ic_credit_card"),
    NET_BANKING(5, "Net Banking", "ic_net_banking"),
    CHEQUE(6, "Cheque", "ic_cheque");

    fun toType(): Type {
        return Type(
            id = this.id,
            name = this.typeName,
            icon = this.iconIdentifier
        )
    }
}