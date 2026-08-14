package p007cj.mobile.adsdk.lib.provider;

import android.content.Context;
import android.content.pm.ProviderInfo;
import androidx.core.content.FileProvider;

/* JADX INFO: loaded from: classes.dex */
public class PtgFileProvider extends FileProvider {
    @Override // androidx.core.content.FileProvider, android.content.ContentProvider
    public final void attachInfo(Context context, ProviderInfo providerInfo) {
        if (providerInfo.authority == null) {
            providerInfo.authority = context.getPackageName() + ".fileProvider";
        }
        super.attachInfo(context, providerInfo);
    }
}
