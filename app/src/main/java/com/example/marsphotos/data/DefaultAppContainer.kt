
package com.example.marsphotos.data

import com.example.marsphotos.network.MarsApi

class DefaultAppContainer : AppContainer {

    override val marsPhotosRepository: MarsPhotosRepository by lazy {
        NetworkMarsPhotosRepository(MarsApi.retrofitService)
    }
}
