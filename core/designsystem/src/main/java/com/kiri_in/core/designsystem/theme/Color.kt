package com.kiri_in.core.designsystem.theme

import androidx.compose.ui.graphics.Color

/**
 * Bugatti Design System Palette
 * 
 * Based on the extreme monochromatic showroom aesthetic:
 * Pure Black, Brilliant White, and Technical Gray.
 */

// Core Canvas (Velvet Black)
val VelvetBlack = Color(0xFF000000)
val ShowroomWhite = Color(0xFFFFFFFF)
val SilverMist = Color(0xFF999999) 
val DarkGray = Color(0xFF111111) // Technical depth only

// Semantic Aliases for high-performance interaction
val KiriBackground = VelvetBlack
val KiriSurface = VelvetBlack
val KiriPrimary = ShowroomWhite
val KiriSecondary = SilverMist
val KiriError = SilverMist // Bugatti doesn't use red

// Legacy compatibility
val KiriEmerald = Color(0xFF10B981)
val KiriEmeraldDark = Color(0xFF065F46)
val KiriNavy = Color(0xFF1E293B)
val KiriGray = Color(0xFF64748B)
val KiriWhite = Color(0xFFF8FAFC)

val Ivory = ShowroomWhite
val Parchment = VelvetBlack
val OliveGray = SilverMist
val StoneGray = SilverMist
val TerracottaBrand = ShowroomWhite
val ErrorCrimson = SilverMist
val AnthropicNearBlack = VelvetBlack
val BorderCream = SilverMist
val LogoGradient = ShowroomWhite
val WarmSand = SilverMist
val CharcoalWarm = DarkGray

// Technical / Semantic
val ObsidianSurface = Color(0xFF030303)

// Interaction states
val HoverOverlay = Color(0x1AFFFFFF)
val ActiveOverlay = Color(0x33FFFFFF)

// Glassmorphic tokens
val GlassBackground = Color(0x1AFFFFFF)
val GlassBorder = Color(0x4DFFFFFF)
val GlassSurface = Color(0x0DFFFFFF)

// Gradients
val PremiumGradient = listOf(ShowroomWhite, SilverMist)
val KiriBrandGradient = listOf(VelvetBlack, DarkGray)
val SplashGradient = listOf(VelvetBlack, DarkGray)
val GlassGradient = listOf(Color(0x33FFFFFF), Color(0x0DFFFFFF))
