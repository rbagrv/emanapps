package com.example.business.data.model

data class BusinessSummary(
    val companyName: String = "Müəssisə",
    val voen: String = "",
    val activeCurrency: String = "AZN",
    val todaySales: Double = 0.0,
    val todayPurchases: Double = 0.0,
    val todayProfit: Double = 0.0,
    val monthSales: Double = 0.0,
    val monthPurchases: Double = 0.0,
    val monthProfit: Double = 0.0,
    val cashInHand: Double = 0.0,
    val bankBalance: Double = 0.0,
    val totalReceivables: Double = 0.0, // Debitorlar (Müştəri borcları)
    val overdueReceivables: Double = 0.0, // Gecikmiş borclar
    val totalPayables: Double = 0.0, // Təchizatçılara borc (Kreditorlar)
    val warehouseStockValue: Double = 0.0,
    val accountBalances: List<AccountBalanceItem> = emptyList(), // Kassa və Bank hesabları üzrə ad və qalıqlar
    val weeklyTrend: List<DayStat> = emptyList(),
    val categoryShares: List<CategoryShare> = emptyList()
)

data class DayStat(
    val dayName: String,
    val salesAmount: Double,
    val purchaseAmount: Double
)

data class CategoryShare(
    val category: String,
    val percentage: Int,
    val amount: Double
)

enum class InsightType {
    POSITIVE,
    WARNING,
    TIP,
    CRITICAL
}

data class SmartInsight(
    val id: String,
    val title: String,
    val description: String,
    val type: InsightType,
    val actionText: String? = null
)

data class TopProductStat(
    val name: String,
    val category: String,
    val soldCount: Double,
    val revenue: Double,
    val unit: String = "ədəd"
)

data class AccountBalanceItem(
    val code: String,
    val name: String,
    val type: String, // "Kassa", "Bank", "ƏDV"
    val balance: Double,
    val currency: String = "AZN"
)
