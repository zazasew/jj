package com.morningdigest.app.data.facts

import com.morningdigest.app.data.model.DigestReport
import kotlin.math.abs
import kotlin.math.roundToInt

/**
 * Builds a short list of "talking points" from an already-fetched
 * [DigestReport] - weather, any active alert, markets, top headline - for
 * the assistant mascot's speech bubble. Each line is meant to be shown one
 * at a time (tap to cycle), like a little back-and-forth, rather than one
 * big paragraph dumped at once.
 *
 * Pure function over data the app already has - no extra fetch, no new
 * field, just a friendlier read of what's already in the report.
 */
object DailySummaryBuilder {

    fun buildTalkingPoints(report: DigestReport?, userName: String): List<String> {
        val name = userName.ifBlank { "there" }
        if (report == null) {
            return listOf("Hey $name! I don't have today's data yet — pull to refresh and I'll catch you up.")
        }

        val points = mutableListOf<String>()

        // Weather
        val w = report.weatherToday
        if (w.available) {
            val tempPart = w.temp?.roundToInt()?.let { "${it}°" } ?: "unknown temps"
            val desc = w.description?.replaceFirstChar { it.uppercase() } ?: "changeable weather"
            points += "Hi $name! It's $tempPart out there today — $desc."
        }
        WeatherOutfitAdvisor.suggestionFor(w)?.let { points += it }

        // Alerts take priority when present
        val alerts = report.weatherAlerts
        if (alerts.available && alerts.alerts.isNotEmpty()) {
            val a = alerts.alerts.first()
            points += "⚠️ Heads up — ${a.event}${if (a.senderName.isNotBlank()) " from ${a.senderName}" else ""} is active right now."
        }
        alerts.customAlerts.firstOrNull { it.leadWarning }?.let { match ->
            points += "⏰ ${match.label} — ${match.detail}."
        }

        // Markets
        val b = report.bitcoin
        if (b.available) {
            val change = b.change24hPercent ?: 0.0
            points += "Bitcoin is ${if (change >= 0) "up" else "down"} ${"%.1f".format(abs(change))}% today, sitting around €${"%,.0f".format(b.eur ?: 0.0)}."
        }
        val c = report.currency
        if (c.available && c.change24hPercent != null) {
            val change = c.change24hPercent
            points += "${c.baseCurrency} → ${c.targetCurrency} is ${if (change >= 0) "up" else "down"} ${"%.2f".format(abs(change))}% today."
        }

        // Top headline
        report.news.headlines.firstOrNull()?.let { h ->
            points += "Top story right now: ${h.title}"
        }

        // Fact of the day, as a lighter closing note
        if (report.dailyFact.text.isNotBlank()) {
            points += "Oh, and a fact for you: ${report.dailyFact.text}"
        }

        if (points.isEmpty()) {
            points += "Hey $name! Nothing urgent today — looks like smooth sailing."
        }
        return points
    }
}
