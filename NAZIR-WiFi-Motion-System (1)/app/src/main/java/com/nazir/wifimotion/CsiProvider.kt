package com.nazir.wifimotion

/**
 * Vendor-specific raw CSI integration point.
 *
 * Android has no universal public raw-CSI API. Implement this interface only
 * when the target chipset/firmware exposes a documented non-root CSI interface.
 * Do not replace CSI with RSSI or fabricated samples.
 */
interface CsiProvider {
    fun isSupported(): Boolean
    fun start(onFrame: (CsiFrame) -> Unit, onError: (String) -> Unit)
    fun stop()
}

data class CsiFrame(
    val timestampNanos: Long,
    val subcarrierAmplitudes: FloatArray,
    val subcarrierPhasesRadians: FloatArray
)

/** Default implementation for stock Android devices without a verified CSI backend. */
class UnsupportedCsiProvider : CsiProvider {
    override fun isSupported() = false
    override fun start(onFrame: (CsiFrame) -> Unit, onError: (String) -> Unit) {
        onError("No supported raw CSI backend is installed for this device.")
    }
    override fun stop() = Unit
}
