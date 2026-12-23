import android.content.Context
import android.os.BatteryManager
import com.dellarosa.droidcheck.domain.repository.BatteryRepository

class BatteryRepositoryImpl(
    context: Context
) : BatteryRepository {

    private val batteryManager =
        context.applicationContext.getSystemService(
            Context.BATTERY_SERVICE
        ) as? BatteryManager

    override fun getBatteryPercentage(): Int? {

        val percentage = batteryManager?.getIntProperty(
            BatteryManager.BATTERY_PROPERTY_CAPACITY
        )

        return percentage?.takeIf { it in 0..100 }
    }
}