package com.example.wishlistproject.data

import com.google.firebase.firestore.DocumentId

/**
 * Représente une liste de souhaits.
 * @property id L'identifiant unique de la liste, généré par Firestore.
 * @property name Le nom de la liste.
 * @property creatorId L'identifiant de l'utilisateur qui a créé la liste.
 * @property sharedWith La liste des identifiants des utilisateurs ("pères noël") avec qui cette liste est partagée.
 */
data class Wishlist(
    @DocumentId val id: String = "",
    val name: String = "",
    val creatorId: String = "",
    val sharedWith: List<String> = emptyList()
)
