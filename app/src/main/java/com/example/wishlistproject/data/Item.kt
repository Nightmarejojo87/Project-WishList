package com.example.wishlistproject.data

import com.google.firebase.firestore.DocumentId

/**
 * Représente un article dans une liste de souhaits.
 * @property id L'identifiant unique de l'article, généré par Firestore.
 * @property name Le nom de l'article.
 * @property url Le lien vers le site d'achat de l'article.
 * @property wishlistId L'identifiant de la liste à laquelle cet article appartient.
 */
data class Item(
    @DocumentId val id: String = "",
    val name: String = "",
    val url: String = "",
    val wishlistId: String = ""
)
