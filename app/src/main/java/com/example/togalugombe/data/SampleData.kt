package com.example.togalugombe.data

import com.example.togalugombe.R
import com.example.togalugombe.model.Puppet
import com.example.togalugombe.model.Scene
import com.example.togalugombe.model.Artist

object SampleData {
    val scenes = listOf(
        // ✅ Fixed Mapping: Welcome scene added at the top
        Scene("Welcome", "Welcome to the story of Ramayana through Togalu Gombeyaata", R.drawable.ramaswelcome),
        
        // ✅ Fixed Mapping: Rama's Exile now points correctly to its specific drawable
        Scene("Rama's Exile", "Rama, Sita and Lakshmana leave for their 14-year exile", R.drawable.ramasexile),
        
        Scene("Surpanakha's Defeat", "Lakshmana punishes Surpanakha for her actions", R.drawable.surpanakhasdefeat),
        Scene("Golden Deer", "Maricha lures Rama away in the form of a golden deer", R.drawable.goldendeer),
        Scene("Sita Abduction", "Ravana abducts Sita and takes her to Lanka", R.drawable.sitaabduction),
        Scene("Search for Sita", "Hanuman and the Vanara army begin their search", R.drawable.searchforsita),
        Scene("Building Bridge", "The Vanara army builds a bridge across the ocean", R.drawable.buildingbridge),
        Scene("Final Battle", "The epic final battle between Rama and Ravana", R.drawable.finalbattle)
    )

    val puppets = listOf(
        Puppet("Rama", "Protagonist", "The prince of Ayodhya, known for Dharma.", "Represents Truth.", R.drawable.rama),
        Puppet("Sita", "Rama's Wife", "Incarnation of Lakshmi.", "Represents Devotion.", R.drawable.sita),
        Puppet("Ravana", "Antagonist", "King of Lanka.", "Represents Ego.", R.drawable.ravana),
        Puppet("Hanuman", "Devotee", "Powerful monkey god.", "Represents Courage.", R.drawable.hanuman),
        Puppet("Lakshmana", "Brother", "Faithful companion.", "Represents Duty.", R.drawable.lakshmana),
        Puppet("Jatayu", "Bird", "Tried saving Sita.", "Represents Sacrifice.", R.drawable.jatayu),
        Puppet("Sugriva", "King", "Vanara king.", "Represents Friendship.", R.drawable.sugriva),
        Puppet("Vibhishana", "Righteous", "Brother of Ravana.", "Represents Dharma.", R.drawable.vibhishana),
        Puppet("Kumbhakarna", "Giant", "Brother of Ravana.", "Represents Ignorance.", R.drawable.kumbhakarna),
        Puppet("Surpanakha", "Instigator", "Ravana's sister.", "Represents Desire.", R.drawable.surpanakha)
    )

    val artists = listOf(
        Artist("Gunduraju", "Hassan, Karnataka", "+91 98765 43210"),
        Artist("Hanumanthappa", "Bellary, Karnataka", "+91 91234 56789"),
        Artist("Lakshman Rao", "Tumkur, Karnataka", "+91 99887 76655"),
        Artist("Ramesh Bhat", "Shimoga, Karnataka", "+91 94433 22110")
    )
}
