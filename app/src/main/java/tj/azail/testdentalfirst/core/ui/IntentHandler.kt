package tj.azail.testdentalfirst.core.ui

interface IntentHandler<T> {
    fun handleIntent(intent: T)
}
