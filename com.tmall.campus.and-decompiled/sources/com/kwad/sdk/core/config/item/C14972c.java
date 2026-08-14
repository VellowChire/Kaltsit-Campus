package com.kwad.sdk.core.config.item;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.service.ServiceProvider;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.config.item.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C14972c extends AbstractC14971b<Integer> {
    public C14972c() {
        super("batchReportCacheType", 2);
    }

    @Override // com.kwad.sdk.core.config.item.AbstractC14971b
    /* JADX INFO: renamed from: l */
    public final void mo68222l(JSONObject jSONObject) {
        if (jSONObject != null) {
            setValue(Integer.valueOf(jSONObject.optInt(getKey(), m68224Lc().intValue())));
        } else {
            setValue(m68224Lc());
        }
    }

    @Override // com.kwad.sdk.core.config.item.AbstractC14971b
    /* JADX INFO: renamed from: b */
    public final void mo68221b(@NonNull SharedPreferences.Editor editor) {
        m68226i(ServiceProvider.m70651Ud(), getValue().intValue());
    }

    @Override // com.kwad.sdk.core.config.item.AbstractC14971b
    /* JADX INFO: renamed from: a */
    public final void mo68220a(@NonNull SharedPreferences sharedPreferences) {
        setValue(Integer.valueOf(m68225bO(ServiceProvider.m70651Ud())));
    }

    /* JADX INFO: renamed from: bO */
    public static int m68225bO(@Nullable Context context) {
        SharedPreferences sharedPreferences;
        try {
            C14994c.m68247d("batchReportCacheType", "loadBatchReportCacheType");
            if (context != null && (sharedPreferences = context.getSharedPreferences("ksadsdk_rep", 0)) != null) {
                return sharedPreferences.getInt("batchReportCacheType", 2);
            }
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
        }
        return 2;
    }

    /* JADX INFO: renamed from: i */
    private static void m68226i(@Nullable Context context, int i) {
        SharedPreferences sharedPreferences;
        C14994c.m68247d("batchReportCacheType", "saveBatchReportCacheType");
        if (context == null || (sharedPreferences = context.getSharedPreferences("ksadsdk_rep", 0)) == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putInt("batchReportCacheType", i);
        editorEdit.apply();
    }
}
