package com.example.shoplist.util.filter

import com.example.shoplist.domain.model.ShoppingList


fun getActiveLists(allLists: List<ShoppingList>): List<ShoppingList> {

    //All Active Lists will store in this this List
    val activeLists = mutableListOf<ShoppingList>()

    //Traversing All The ShoppingList
    for (list in allLists) {

        //Abhi ka liya maan kar chal raha hai ki sab complete hai
        //taki sab activeList me naa add ho jaya ok
        var hasPendingItem = false

        //Now ShoppingList ke under jo list hai uska traversing karna
        for (item in list.items) {
            //if any item is not checked then break
            if (!item.isChecked) {
                //or now ye maan lo ki we have Pending item (Shopping complete nhi huwa hai)
                hasPendingItem = true
                break
            }
        }

        //Mean ye list complete nhi huwa hai
        // to isko add kardo activity list me
        if (hasPendingItem) {
            activeLists.add(list)
        }
        //or ye only 3 ka liya issa jaata nhi
        if (activeLists.size == 3) {
            break
        }
    }

    return activeLists
}
