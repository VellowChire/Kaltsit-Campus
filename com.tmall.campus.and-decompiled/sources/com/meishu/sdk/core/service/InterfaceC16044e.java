package com.meishu.sdk.core.service;

import android.app.Activity;

/* JADX INFO: renamed from: com.meishu.sdk.core.service.e */
/* JADX INFO: compiled from: OnAppStateListener.java */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC16044e {
    void onActivityDestroyed(Activity activity);

    void onActivityPause(Activity activity);

    void onActivityResume(Activity activity);

    boolean onAppStateUpdate(boolean z);
}
