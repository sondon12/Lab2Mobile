package com.example.artspace

import com.example.artspace.R

object ArtworkRepository {

    val artworks = listOf(
        Artwork(
            R.drawable.bridge_golden_gate,
            R.string.golden_gate,
            R.string.author_1,
            1937,
            R.string.desc_golden_gate
        ),
        Artwork(
            R.drawable.bridge_tower,
            R.string.tower_bridge,
            R.string.author_2,
            1886,
            R.string.desc_tower
        ),
        Artwork(
            R.drawable.bridge_brooklyn,
            R.string.brooklyn_bridge,
            R.string.author_3,
            1883,
            R.string.desc_brooklyn
        ),
        Artwork(
            R.drawable.bridge_millau,
            R.string.millau_viaduct,
            R.string.author_4,
            2001,
            R.string.desc_millau
        ),
        Artwork(
            R.drawable.bridge_rialto,
            R.string.rialto_bridge,
            R.string.author_5,
            1591,
            R.string.desc_rialto
        )
    )
}