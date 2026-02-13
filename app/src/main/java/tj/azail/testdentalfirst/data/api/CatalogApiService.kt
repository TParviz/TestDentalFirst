package tj.azail.testdentalfirst.data.api

import retrofit2.http.GET
import retrofit2.http.Url
import tj.azail.testdentalfirst.data.CatalogResponse

interface CatalogApiService {
    @GET
    suspend fun getCatalog(@Url url: String): CatalogResponse
}
