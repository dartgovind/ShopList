package com.example.shoplist.util.filter

import com.example.shoplist.domain.model.ShoppingList


fun getActiveLists(allLists: List<ShoppingList>): List<ShoppingList> {

    //All Active Lists will store in this this List
    val activeLists = mutableListOf<ShoppingList>()

    //Traversing All The ShoppingList
    for (list in allLists) {

        //Now ShoppingList ke under jo list hai uska traversing karna
        for (item in list.items) {
            //if any item is not checked then break
            if (!item.isChecked) {
                //jo list incomplete hai usko active list me add kardo
                activeLists.add(list)
                break
            }
        }

        //or ye only 3 ka liya issa jaata nhi
        if (activeLists.size == 3) {
            break
        }
    }

    return activeLists
}
