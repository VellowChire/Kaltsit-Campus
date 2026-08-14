package com.kwad.components.core.offline.p1016b.p1017a;

import android.content.Context;
import android.os.Vibrator;
import com.kwad.components.offline.api.core.api.IVibratorUtil;
import com.kwad.sdk.utils.C15599by;

/* JADX INFO: renamed from: com.kwad.components.core.offline.b.a.u */
/* JADX INFO: loaded from: classes5.dex */
public final class C13808u implements IVibratorUtil {
    @Override // com.kwad.components.offline.api.core.api.IVibratorUtil
    public final void vibrate(Context context, Vibrator vibrator, long j) {
        C15599by.vibrate(context, vibrator, j);
    }

    @Override // com.kwad.components.offline.api.core.api.IVibratorUtil
    public final void cancelVibrate(Context context, Vibrator vibrator) {
        C15599by.m71277b(context, vibrator);
    }
}
