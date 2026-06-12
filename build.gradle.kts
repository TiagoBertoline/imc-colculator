// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    // Se o plugin do Kotlin estiver usando a sintaxe antiga de id no seu projeto, pode manter. Se estiver igual abaixo, mantenha.
    id("org.jetbrains.kotlin.android") version "1.9.0" apply false

    // ADICIONE ESTA LINHA ABAIXO:
    id("com.google.gms.google-services") version "4.4.2" apply false
}