package android.taobao.windvane.export.adapter;

import android.view.View;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public interface IAPMAdapter {
    void addProperty(@Nullable View view, String str, Object obj);

    void addPropertyIfAbsent(@Nullable View view, String str, Object obj);

    void addStage(@Nullable View view, String str, long j);

    void addStageIfAbsent(@Nullable View view, String str, long j);

    String getAPMInvalidViewToken();

    int getAPMViewTokenKey();

    String getAPMViewValidToken();

    int getViewManualCalculateKey();
}
