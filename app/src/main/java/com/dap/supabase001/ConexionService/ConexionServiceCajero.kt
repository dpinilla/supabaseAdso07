package com.dap.supabase001.ConexionService

import com.dap.supabase001.model.ModelCajero
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.postgrest.from
import kotlin.text.insert

class ConexionServiceCajero {
    companion object{
        val supabase = createSupabaseClient(
            supabaseUrl = "https://kyuqwwbyngwkbcsdwibd.supabase.co",
            supabaseKey = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6Imt5dXF3d2J5bmd3a2Jjc2R3aWJkIiwicm9sZSI6ImFub24iLCJpYXQiOjE3Njk1MzYwMTYsImV4cCI6MjA4NTExMjAxNn0.Jo5jG3vtypP8dwQiZ3eDvGAIw-91Jq0FPEY0eFv_7bA"
        ) {
            install(Postgrest)
        }
        suspend fun visualizaSupabase():List<ModelCajero>{
            return supabase.
                from("cajero").
                select().
                decodeList<ModelCajero>()
        }

        suspend fun insertaSupabase(data: ModelCajero){
            //val city = City(name = "The Shire", countryId = 554)
            val result =
                supabase
                    .from("cajero")
                    .insert(data) {
                select()
            }.decodeSingle<ModelCajero>()
        }
    }
}