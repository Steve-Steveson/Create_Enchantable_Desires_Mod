package net.steveson.enchantdesires.config

import io.github.cotrin8672.cem.config.CemConfig

object CemConfigReader {
    @JvmStatic
    val shouldRenderGlint = CemConfig.CONFIG.renderGlint.get()


}