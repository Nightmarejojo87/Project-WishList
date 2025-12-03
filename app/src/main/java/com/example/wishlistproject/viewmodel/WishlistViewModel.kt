package com.example.wishlistproject.viewmodel

import androidx.lifecycle.ViewModel
import com.example.wishlistproject.data.Item
import com.example.wishlistproject.data.ItemStatus
import com.example.wishlistproject.data.Wishlist
import com.google.firebase.auth.ktx.auth
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.firestore.ktx.toObjects
import com.google.firebase.ktx.Firebase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class WishlistViewModel : ViewModel() {

    private val db = Firebase.firestore
    private val auth = Firebase.auth

    private val _wishlists = MutableStateFlow<List<Wishlist>>(emptyList())
    val wishlists: StateFlow<List<Wishlist>> = _wishlists

    private val _items = MutableStateFlow<List<Item>>(emptyList())
    val items: StateFlow<List<Item>> = _items

    private val _itemStatus = MutableStateFlow<Map<String, ItemStatus>>(emptyMap())
    val itemStatus: StateFlow<Map<String, ItemStatus>> = _itemStatus

    fun createWishlist(name: String) {
        val userId = auth.currentUser?.uid ?: return
        val wishlist = Wishlist(name = name, creatorId = userId)
        db.collection("wishlists").add(wishlist)
    }

    fun getWishlistsForCurrentUser() {
        val userId = auth.currentUser?.uid ?: return
        db.collection("wishlists")
            .whereEqualTo("creatorId", userId)
            .addSnapshotListener { snapshot, _ ->
                snapshot?.let {
                    _wishlists.value = it.toObjects()
                }
            }
    }
    
    fun getSharedWishlists() {
        val userId = auth.currentUser?.uid ?: return
        db.collection("wishlists")
            .whereArrayContains("sharedWith", userId)
            .addSnapshotListener { snapshot, _ ->
                snapshot?.let {
                    _wishlists.value = it.toObjects()
                }
            }
    }

    fun addItemToWishlist(wishlistId: String, itemName: String, itemUrl: String) {
        val item = Item(name = itemName, url = itemUrl, wishlistId = wishlistId)
        db.collection("items").add(item)
    }

    fun getItemsForWishlist(wishlistId: String) {
        db.collection("items")
            .whereEqualTo("wishlistId", wishlistId)
            .addSnapshotListener { snapshot, _ ->
                snapshot?.let {
                    _items.value = it.toObjects()
                }
            }
    }

    fun tagItem(itemId: String, wishlistId: String, status: String) {
        val userId = auth.currentUser?.uid ?: return
        val itemStatus = ItemStatus(itemId = itemId, wishlistId = wishlistId, status = status, taggedBy = userId)
        db.collection("itemStatuses").add(itemStatus)
    }

    fun getItemStatusesForWishlist(wishlistId: String) {
        db.collection("itemStatuses")
            .whereEqualTo("wishlistId", wishlistId)
            .addSnapshotListener { snapshot, _ ->
                snapshot?.let {
                    val statuses = it.toObjects<ItemStatus>()
                    _itemStatus.value = statuses.associateBy { it.itemId }
                }
            }
    }
}
