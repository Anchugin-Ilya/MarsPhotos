package com.example.marsphotos.data

import com.example.marsphotos.network.MarsApi

interface AppContainer {
    val marsPhotosRepository: MarsPhotosRepository
}

class DefaultAppContainer : AppContainer {
    override val marsPhotosRepository: MarsPhotosRepository by lazy {
        NetworkMarsPhotosRepository(MarsApi.retrofitService)
    }
}