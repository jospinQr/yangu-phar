package org.megamind.yanguphar.ui.theme

import androidx.compose.ui.graphics.Color


import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme

// ========================================
// PALETTE DE COULEURS PHARMACIE
// ========================================

// Verts principaux (base pharmacie/médical)
val PharmacyGreen10 = Color(0xFF002114)
val PharmacyGreen20 = Color(0xFF003A2A)
val PharmacyGreen30 = Color(0xFF005140)
val PharmacyGreen40 = Color(0xFF006B56)
val PharmacyGreen50 = Color(0xFF00855D) // Vert principal
val PharmacyGreen60 = Color(0xFF26A085)
val PharmacyGreen70 = Color(0xFF4DB6A0)
val PharmacyGreen80 = Color(0xFF70CCBB)
val PharmacyGreen90 = Color(0xFF96E2D6)
val PharmacyGreen95 = Color(0xFFC4F1EA)
val PharmacyGreen99 = Color(0xFFF0FDF9)

// Bleus (informations, navigation)
val MedicalBlue10 = Color(0xFF001D36)
val MedicalBlue20 = Color(0xFF003258)
val MedicalBlue30 = Color(0xFF004B7A)
val MedicalBlue40 = Color(0xFF00659E)
val MedicalBlue50 = Color(0xFF0080C4)
val MedicalBlue60 = Color(0xFF2E96D1)
val MedicalBlue70 = Color(0xFF5AAEDD)
val MedicalBlue80 = Color(0xFF85C5E9)
val MedicalBlue90 = Color(0xFFB1DCF4)
val MedicalBlue95 = Color(0xFFD8EEFA)

// Oranges (alertes, actions importantes)
val AlertOrange10 = Color(0xFF2D1600)
val AlertOrange20 = Color(0xFF4A2800)
val AlertOrange30 = Color(0xFF6A3B00)
val AlertOrange40 = Color(0xFF8C4F00)
val AlertOrange50 = Color(0xFF4B50) // Orange principal
val AlertOrange60 = Color(0xFFD87C00)
val AlertOrange70 = Color(0xFFE69429)
val AlertOrange80 = Color(0xFFF2AC52)
val AlertOrange90 = Color(0xFFFCC37C)
val AlertOrange95 = Color(0xFFFFE0A6)

// Rouges (erreurs, urgences)
val EmergencyRed10 = Color(0xFF410E0B)
val EmergencyRed20 = Color(0xFF601410)
val EmergencyRed30 = Color(0xFF8C1D18)
val EmergencyRed40 = Color(0xFFB3261E)
val EmergencyRed50 = Color(0xFFDC362E)
val EmergencyRed60 = Color(0xFFE46962)
val EmergencyRed70 = Color(0xFFEC928E)
val EmergencyRed80 = Color(0xFFF2B8B5)
val EmergencyRed90 = Color(0xFFF9DEDC)
val EmergencyRed95 = Color(0xFFFCEEEE)

// Neutres (texte, arrière-plans)
val NeutralGrey10 = Color(0xFF191C1D)
val NeutralGrey20 = Color(0xFF2F3133)
val NeutralGrey30 = Color(0xFF46474A)
val NeutralGrey40 = Color(0xFF5E5E62)
val NeutralGrey50 = Color(0xFF77767A)
val NeutralGrey60 = Color(0xFF918F94)
val NeutralGrey70 = Color(0xFFACA9AE)
val NeutralGrey80 = Color(0xFFC8C5CA)
val NeutralGrey90 = Color(0xFFE4E1E6)
val NeutralGrey95 = Color(0xFFF2F0F4)
val NeutralGrey99 = Color(0xFFFFFBFF)

// ========================================
// COULEURS SÉMANTIQUES SPÉCIFIQUES PHARMACIE
// ========================================

// Succès (médicaments disponibles, validation)
val SuccessGreen = PharmacyGreen60
val SuccessGreenContainer = PharmacyGreen90

// Attention (stock faible, avertissements)
val WarningAmber = AlertOrange60
val WarningAmberContainer = AlertOrange90

// Erreur (rupture de stock, erreurs système)
val ErrorRed = EmergencyRed50
val ErrorRedContainer = EmergencyRed90

// Information (conseils, aide)
val InfoBlue = MedicalBlue60
val InfoBlueContainer = MedicalBlue90

// Prescription (ordonnances)
val PrescriptionPurple = Color(0xFF6750A4)
val PrescriptionPurpleContainer = Color(0xFFEADDFF)

// ========================================
// SCHÉMAS DE COULEURS MATERIAL 3
// ========================================

val PharmacyDarkColorScheme = darkColorScheme(
    // Couleurs principales
    primary = PharmacyGreen80,
    onPrimary = PharmacyGreen10,
    primaryContainer = PharmacyGreen30,
    onPrimaryContainer = PharmacyGreen99,

    // Couleurs secondaires (informations)
    secondary = MedicalBlue80,
    onSecondary = MedicalBlue10,
    secondaryContainer = MedicalBlue30,
    onSecondaryContainer = MedicalBlue90,

    // Couleurs tertiaires (actions importantes)
    tertiary = AlertOrange80,
    onTertiary = AlertOrange10,
    tertiaryContainer = AlertOrange30,
    onTertiaryContainer = AlertOrange90,

    // Arrière-plans
    background = NeutralGrey10,
    onBackground = NeutralGrey90,
    surface = NeutralGrey10,
    onSurface = NeutralGrey90,
    surfaceVariant = NeutralGrey20,
    onSurfaceVariant = NeutralGrey80,

    // États d'erreur
    error = EmergencyRed80,
    onError = EmergencyRed10,
    errorContainer = EmergencyRed30,
    onErrorContainer = EmergencyRed90,

    // Contours et diviseurs
    outline = NeutralGrey60,
    outlineVariant = NeutralGrey30,

    // Surface containers
    surfaceContainer = NeutralGrey20,
    surfaceContainerHigh = NeutralGrey30,
    surfaceContainerHighest = NeutralGrey40,
    surfaceContainerLow = NeutralGrey10,
    surfaceContainerLowest = Color.Transparent,
)

val PharmacyLightColorScheme = lightColorScheme(
    // Couleurs principales
    primary = PharmacyGreen50,
    onPrimary = Color.White,
    primaryContainer = PharmacyGreen90,
    onPrimaryContainer = PharmacyGreen99,

    // Couleurs secondaires (informations)
    secondary = MedicalBlue50,
    onSecondary = Color.White,
    secondaryContainer = MedicalBlue90,
    onSecondaryContainer = MedicalBlue10,

    // Couleurs tertiaires (actions importantes)
    tertiary = AlertOrange50,
    onTertiary = Color.White,
    tertiaryContainer = AlertOrange90,
    onTertiaryContainer = AlertOrange10,

    // Arrière-plans
    background = NeutralGrey99,
    onBackground = NeutralGrey10,
    surface = NeutralGrey99,
    onSurface = NeutralGrey10,
    surfaceVariant = NeutralGrey90,
    onSurfaceVariant = NeutralGrey30,

    // États d'erreur
    error = EmergencyRed50,
    onError = Color.White,
    errorContainer = EmergencyRed90,
    onErrorContainer = EmergencyRed10,

    // Contours et diviseurs
    outline = NeutralGrey50,
    outlineVariant = NeutralGrey80,

    // Surface containers
    surfaceContainer = NeutralGrey95,
    surfaceContainerHigh = NeutralGrey90,
    surfaceContainerHighest = NeutralGrey80,
    surfaceContainerLow = NeutralGrey99,
    surfaceContainerLowest = Color.White,
)

// ========================================
// COULEURS PERSONNALISÉES POUR COMPOSANTS SPÉCIFIQUES
// ========================================

// Extensions pour couleurs personnalisées
object PharmacyColors {
    // États des médicaments
    val MedicamentDisponible = SuccessGreen
    val MedicamentStockFaible = WarningAmber
    val MedicamentRupture = ErrorRed
    val MedicamentCommande = InfoBlue

    // Types de produits
    val Medicament = PharmacyGreen60
    val Parapharmacie = MedicalBlue60
    val Homeopathie = Color(0xFF8E24AA) // Violet
    val Veterinaire = Color(0xFF795548) // Marron

    // Priorités
    val PrioriteHaute = EmergencyRed50
    val PrioriteMoyenne = AlertOrange50
    val PrioriteBasse = PharmacyGreen50

    // Statuts commandes
    val CommandeEnAttente = AlertOrange60
    val CommandeValidee = PharmacyGreen60
    val CommandeLivree = MedicalBlue60
    val CommandeAnnulee = EmergencyRed60
}

// Fonction utilitaire pour obtenir une couleur selon le type
fun getColorByType(type: String): Color {
    return when (type.lowercase()) {
        "medicament", "médicament" -> PharmacyColors.Medicament
        "parapharmacie" -> PharmacyColors.Parapharmacie
        "homeopathie", "homéopathie" -> PharmacyColors.Homeopathie
        "veterinaire", "vétérinaire" -> PharmacyColors.Veterinaire
        else -> PharmacyGreen50
    }
}

// Fonction utilitaire pour obtenir une couleur selon le statut de stock
fun getStockStatusColor(quantite: Int, seuilMinimum: Int): Color {
    return when {
        quantite == 0 -> PharmacyColors.MedicamentRupture
        quantite <= seuilMinimum -> PharmacyColors.MedicamentStockFaible
        else -> PharmacyColors.MedicamentDisponible
    }
}

// Fonction utilitaire pour obtenir une couleur selon la priorité
fun getPriorityColor(priorite: String): Color {
    return when (priorite.lowercase()) {
        "haute", "urgente" -> PharmacyColors.PrioriteHaute
        "moyenne", "normale" -> PharmacyColors.PrioriteMoyenne
        "basse", "faible" -> PharmacyColors.PrioriteBasse
        else -> PharmacyColors.PrioriteMoyenne
    }
}