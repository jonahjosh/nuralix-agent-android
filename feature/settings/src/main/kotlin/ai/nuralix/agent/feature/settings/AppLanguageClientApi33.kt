package ai.nuralix.agent.feature.settings

import android.app.LocaleConfig
import android.app.LocaleManager
import android.content.Context
import android.os.Build
import android.os.LocaleList
import androidx.annotation.RequiresApi
import java.util.Locale

/** Per-app language through Android 13's LocaleManager. */
@RequiresApi(Build.VERSION_CODES.TIRAMISU)
internal object AppLanguageClientApi33 {
    fun create(context: Context): AppLanguageClient {
        val manager = context.getSystemService(LocaleManager::class.java)
        return AppLanguageClient(
            supported = {
                val locales = LocaleConfig(context).supportedLocales
                val list = mutableListOf<Locale>()
                if (locales != null) {
                    for (index in 0 until locales.size()) list.add(locales.get(index))
                }
                list
            },
            current = {
                val locales = manager.applicationLocales
                if (locales.isEmpty) null else locales.get(0)
            },
            systemLocales = {
                val locales = manager.systemLocales
                val list = mutableListOf<Locale>()
                for (index in 0 until locales.size()) list.add(locales.get(index))
                if (list.isEmpty()) list.add(Locale.getDefault())
                list
            },
            set = { locale ->
                manager.applicationLocales = if (locale == null) LocaleList.getEmptyLocaleList() else LocaleList(locale)
            },
        )
    }
}
