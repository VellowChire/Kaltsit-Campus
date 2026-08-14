package com.qumeng.advlib.core;

import android.os.Bundle;
import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes6.dex */
public class ICliUtils {

    @Keep
    public interface BannerStateListener {
        void onADDeliveredResult(boolean z, String str);

        void onADEventTriggered(int i, Bundle bundle);

        void onADShown();
    }

    /* JADX INFO: renamed from: com.qumeng.advlib.core.ICliUtils$a */
    public interface InterfaceC17422a {
        /* JADX INFO: renamed from: a */
        void m76380a(ICliBundle iCliBundle);
    }
}
