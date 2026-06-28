package com.example.aquaguard.data.remote

import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.gotrue.Auth
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.storage.Storage

object SupabaseClient {
    const val SUPABASE_URL = "https://lsudrgfaaxyyfcdxgqis.supabase.co"
    const val SUPABASE_KEY = "sb_publishable_Lk3iyb86XhPKvqDfp4qpWg_AQz7y55b"

    // Singleton Supabase Client provider initialized with Auth, PostgreSQL and Storage features.
    val client: SupabaseClient = createSupabaseClient(
        supabaseUrl = SUPABASE_URL,
        supabaseKey = SUPABASE_KEY
    ) {
        install(Auth)
        install(Postgrest)
        install(Storage)
    }
}
