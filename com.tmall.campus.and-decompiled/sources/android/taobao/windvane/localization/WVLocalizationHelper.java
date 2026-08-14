package android.taobao.windvane.localization;

import android.taobao.windvane.export.adapter.ILocalizationService;
import android.taobao.windvane.export.adapter.WVAdapterManager;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class WVLocalizationHelper {
    @NonNull
    public static String getLocalizedString(@NonNull String str) {
        String localizedString;
        ILocalizationService iLocalizationService = (ILocalizationService) WVAdapterManager.getInstance().getAdapter(ILocalizationService.class);
        if (iLocalizationService == null) {
            return str;
        }
        try {
            localizedString = iLocalizationService.getLocalizedString(str);
        } catch (Throwable unused) {
            localizedString = null;
        }
        return localizedString == null ? str : localizedString;
    }
}
