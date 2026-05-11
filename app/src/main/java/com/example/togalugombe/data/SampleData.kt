package com.example.togalugombe.data

import com.example.togalugombe.R
import com.example.togalugombe.model.Puppet
import com.example.togalugombe.model.Scene
import com.example.togalugombe.model.Artist
import com.example.togalugombe.model.Epic

object SampleData {
    val epics = listOf(
        Epic(
            R.string.epic_ramayana,
            R.string.epic_ramayana_subtitle,
            R.string.duration_45m,
            R.drawable.rama,
            R.drawable.ramaswelcome
        ),
        Epic(
            R.string.epic_mahabharata,
            R.string.epic_mahabharata_subtitle,
            R.string.duration_60m,
            R.drawable.ravana,
            R.drawable.history_puppet,
            isLive = false
        ),
        Epic(
            R.string.epic_dashavatara,
            R.string.epic_dashavatara_subtitle,
            R.string.duration_50m,
            R.drawable.hanuman,
            R.drawable.history_puppet,
            isLive = false
        )
    )

    val scenes = listOf(
        Scene(
            R.string.scene_welcome_title,
            R.string.scene_welcome_desc,
            R.drawable.ramaswelcome,
            R.string.scene_welcome_story,
            R.string.scene_welcome_significance
        ),
        Scene(
            R.string.scene_exile_title,
            R.string.scene_exile_desc,
            R.drawable.ramasexile,
            R.string.scene_exile_story,
            R.string.scene_exile_significance
        ),
        Scene(
            R.string.scene_defeat_title,
            R.string.scene_defeat_desc,
            R.drawable.surpanakhasdefeat,
            R.string.scene_defeat_story,
            R.string.scene_defeat_significance
        ),
        Scene(
            R.string.scene_deer_title,
            R.string.scene_deer_desc,
            R.drawable.goldendeer,
            R.string.scene_deer_story,
            R.string.scene_deer_significance
        ),
        Scene(
            R.string.scene_abduction_title,
            R.string.scene_abduction_desc,
            R.drawable.sitaabduction,
            R.string.scene_abduction_story,
            R.string.scene_abduction_significance
        ),
        Scene(
            R.string.scene_search_title,
            R.string.scene_search_desc,
            R.drawable.searchforsita,
            R.string.scene_search_story,
            R.string.scene_search_significance
        ),
        Scene(
            R.string.scene_bridge_title,
            R.string.scene_bridge_desc,
            R.drawable.buildingbridge,
            R.string.scene_bridge_story,
            R.string.scene_bridge_significance
        ),
        Scene(
            R.string.scene_battle_title,
            R.string.scene_battle_desc,
            R.drawable.finalbattle,
            R.string.scene_battle_story,
            R.string.scene_battle_significance
        )
    )

    val puppets = listOf(
        Puppet(R.string.puppet_rama_name, R.string.puppet_rama_role, R.string.puppet_rama_desc, R.string.puppet_rama_symb, R.string.puppet_rama_detail, R.drawable.rama),
        Puppet(R.string.puppet_sita_name, R.string.puppet_sita_role, R.string.puppet_sita_desc, R.string.puppet_sita_symb, R.string.puppet_sita_detail, R.drawable.sita),
        Puppet(R.string.puppet_ravana_name, R.string.puppet_ravana_role, R.string.puppet_ravana_desc, R.string.puppet_ravana_symb, R.string.puppet_ravana_detail, R.drawable.ravana),
        Puppet(R.string.puppet_hanuman_name, R.string.puppet_hanuman_role, R.string.puppet_hanuman_desc, R.string.puppet_hanuman_symb, R.string.puppet_hanuman_detail, R.drawable.hanuman),
        Puppet(R.string.puppet_lakshmana_name, R.string.puppet_lakshmana_role, R.string.puppet_lakshmana_desc, R.string.puppet_lakshmana_symb, R.string.puppet_lakshmana_detail, R.drawable.lakshmana),
        Puppet(R.string.puppet_jatayu_name, R.string.puppet_jatayu_role, R.string.puppet_jatayu_desc, R.string.puppet_jatayu_symb, R.string.puppet_jatayu_detail, R.drawable.jatayu),
        Puppet(R.string.puppet_sugriva_name, R.string.puppet_sugriva_role, R.string.puppet_sugriva_desc, R.string.puppet_sugriva_symb, R.string.puppet_sugriva_detail, R.drawable.sugriva),
        Puppet(R.string.puppet_vibhishana_name, R.string.puppet_vibhishana_role, R.string.puppet_vibhishana_desc, R.string.puppet_vibhishana_symb, R.string.puppet_vibhishana_detail, R.drawable.vibhishana),
        Puppet(R.string.puppet_kumbhakarna_name, R.string.puppet_kumbhakarna_role, R.string.puppet_kumbhakarna_desc, R.string.puppet_kumbhakarna_symb, R.string.puppet_kumbhakarna_detail, R.drawable.kumbhakarna),
        Puppet(R.string.puppet_surpanakha_name, R.string.puppet_surpanakha_role, R.string.puppet_surpanakha_desc, R.string.puppet_surpanakha_symb, R.string.puppet_surpanakha_detail, R.drawable.surpanakha)
    )

    val artists = listOf(
        Artist(R.string.artist_gunduraju_name, R.string.artist_gunduraju_specialty, R.string.artist_gunduraju_location, "+91 98765 43210", R.drawable.history_puppet),
        Artist(R.string.artist_hanumanthappa_name, R.string.artist_hanumanthappa_specialty, R.string.artist_hanumanthappa_location, "+91 91234 56789", R.drawable.history_puppet),
        Artist(R.string.artist_lakshmanrao_name, R.string.artist_lakshmanrao_specialty, R.string.artist_lakshmanrao_location, "+91 99887 76655", R.drawable.history_puppet),
        Artist(R.string.artist_rameshbhat_name, R.string.artist_rameshbhat_specialty, R.string.artist_rameshbhat_location, "+91 94433 22110", R.drawable.history_puppet)
    )
}
