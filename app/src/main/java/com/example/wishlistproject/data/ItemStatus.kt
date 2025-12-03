package com.example.wishlistproject.data

import com.google.firebase.firestore.DocumentId

/**
 * Représente le statut d'un article, visible uniquement par les "pères noël".
 * @property id L'identifiant unique du statut, généré par Firestore.
 * @property itemId L'identifiant de l'article concerné.
 * @property wishlistId L'identifiant de la liste de souhaits.
 * @property status Le statut de l'article (ex: "réservé", "acheté").
 * @property taggedBy L'identifiant de l'utilisateur qui a marqué l'article.
 */
data class ItemStatus(
    @DocumentId val id: String = "",
    val itemId: String = "",
    val wishlistId: String = "",
    val status: String = "",
    val taggedBy: String = ""
)
