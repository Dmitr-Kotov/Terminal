package org.cat.eye.android.terminal.data

import retrofit2.http.GET

interface ApiService {

    @GET("aggs/ticker/AAPL/range/1/hour/2024-11-28/2025-11-28?adjusted=true&sort=desc&limit=50000&apiKey=pAc_9HWZhAjEZKWMRWGtyZme_JY0pn2X")
    suspend fun loadBars(): Result
}