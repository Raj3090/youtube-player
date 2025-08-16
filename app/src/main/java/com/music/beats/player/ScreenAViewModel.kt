package com.music.beats.player

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class ScreenAViewModel: ViewModel() {

    private var _urls = MutableStateFlow(
        listOf(
            "https://picsum.photos/200/300",
            "https://picsum.photos/300/400",
            "https://picsum.photos/300/300",
            "https://picsum.photos/300/300",
            "https://picsum.photos/300/300",
            "https://picsum.photos/300/300",
            "https://picsum.photos/300/300",
            "https://picsum.photos/300/300",
            "https://picsum.photos/300/300",
            "https://picsum.photos/300/300",
            "https://picsum.photos/300/300",
            "https://picsum.photos/300/300",
            "https://picsum.photos/300/300",
            "https://picsum.photos/300/300",
            "https://picsum.photos/300/300",
            "https://picsum.photos/300/300",
            "https://picsum.photos/300/300",
            "https://picsum.photos/300/300",
            "https://picsum.photos/300/300",
            "https://picsum.photos/300/300",
            "https://picsum.photos/300/300",
            "https://picsum.photos/300/300"
        )
    )

    val urls: StateFlow<List<String>>
        get() =_urls
}