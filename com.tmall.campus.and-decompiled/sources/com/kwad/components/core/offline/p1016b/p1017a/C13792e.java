package com.kwad.components.core.offline.p1016b.p1017a;

import android.content.Context;
import com.kwad.components.core.C13568a;
import com.kwad.components.core.p1037t.C13958a;
import com.kwad.components.offline.api.BuildConfig;
import com.kwad.components.offline.api.core.api.IEnvironment;
import com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener;
import com.kwad.sdk.C15371j;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.components.DevelopMangerComponents;
import com.kwad.sdk.core.config.C14967c;
import com.kwad.sdk.core.network.C15100p;
import com.kwad.sdk.internal.api.C15367a;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;
import com.kwad.sdk.utils.AbiUtil;
import com.kwad.sdk.utils.C15562aq;
import com.kwad.sdk.utils.C15580bf;
import com.kwad.sdk.utils.C15594bt;
import com.kwad.sdk.utils.SystemUtil;
import com.kwad.sdk.utils.p1173d.C15616a;

/* JADX INFO: renamed from: com.kwad.components.core.offline.b.a.e */
/* JADX INFO: loaded from: classes5.dex */
final class C13792e implements IEnvironment {
    @Override // com.kwad.components.offline.api.core.api.IEnvironment
    public final boolean isDebug() {
        return false;
    }

    @Override // com.kwad.components.offline.api.core.api.IEnvironment
    public final Context getContext() {
        return ServiceProvider.getContext();
    }

    @Override // com.kwad.components.offline.api.core.api.IEnvironment
    public final String getAppId() {
        return ServiceProvider.getAppId();
    }

    @Override // com.kwad.components.offline.api.core.api.IEnvironment
    public final String getSdkVersion() {
        return BuildConfig.VERSION_NAME;
    }

    @Override // com.kwad.components.offline.api.core.api.IEnvironment
    public final String getAppVersion() {
        return BuildConfig.VERSION_NAME;
    }

    @Override // com.kwad.components.offline.api.core.api.IEnvironment
    public final String getApiVersion() {
        return ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getApiVersion();
    }

    @Override // com.kwad.components.offline.api.core.api.IEnvironment
    public final String getOsVersion() {
        return C15594bt.getOsVersion();
    }

    @Override // com.kwad.components.offline.api.core.api.IEnvironment
    public final String getProcessName(Context context) {
        return SystemUtil.getProcessName(context);
    }

    @Override // com.kwad.components.offline.api.core.api.IEnvironment
    public final boolean isInMainProcess(Context context) {
        return SystemUtil.isInMainProcess(context);
    }

    @Override // com.kwad.components.offline.api.core.api.IEnvironment
    public final String getDeviceId() {
        return C15594bt.getDeviceId();
    }

    @Override // com.kwad.components.offline.api.core.api.IEnvironment
    public final String getUserAgent() {
        return C15100p.getUserAgent();
    }

    @Override // com.kwad.components.offline.api.core.api.IEnvironment
    public final boolean isDevelopEnable() {
        return C13568a.f58461pe.booleanValue();
    }

    @Override // com.kwad.components.offline.api.core.api.IEnvironment
    public final String localIpAddress() {
        if (C13568a.f58461pe.booleanValue()) {
            C14513d.m67002f(DevelopMangerComponents.class);
            return "10.88.32.56";
        }
        return "10.88.32.56";
    }

    @Override // com.kwad.components.offline.api.core.api.IEnvironment
    public final boolean isArm64(Context context) {
        return AbiUtil.isArm64(context);
    }

    @Override // com.kwad.components.offline.api.core.api.IEnvironment
    public final String getOperator(Context context) {
        return String.valueOf(C15562aq.m70993dB(context));
    }

    @Override // com.kwad.components.offline.api.core.api.IEnvironment
    public final double getLatitude(Context context) {
        C15367a c15367a;
        C15616a c15616aM71115dg = C15580bf.m71115dg(context);
        if (c15616aM71115dg == null || (c15367a = c15616aM71115dg.bsT) == null) {
            return 0.0d;
        }
        return c15367a.getLatitude();
    }

    @Override // com.kwad.components.offline.api.core.api.IEnvironment
    public final double getLongitude(Context context) {
        C15367a c15367a;
        C15616a c15616aM71115dg = C15580bf.m71115dg(context);
        if (c15616aM71115dg == null || (c15367a = c15616aM71115dg.bsT) == null) {
            return 0.0d;
        }
        return c15367a.getLongitude();
    }

    @Override // com.kwad.components.offline.api.core.api.IEnvironment
    public final String getKpn() {
        return "UNIVERSE.AD.LIVE";
    }

    @Override // com.kwad.components.offline.api.core.api.IEnvironment
    public final String getKpf() {
        return "ANDROID_PHONE";
    }

    @Override // com.kwad.components.offline.api.core.api.IEnvironment
    public final String getBiz() {
        return C15371j.aGb;
    }

    @Override // com.kwad.components.offline.api.core.api.IEnvironment
    public final int getStatusBarHeight(Context context) {
        return C14445a.getStatusBarHeight(context);
    }

    @Override // com.kwad.components.offline.api.core.api.IEnvironment
    public final boolean requestAudioFocus(Context context, boolean z) {
        return C13958a.m64675aO(context).m64678bd(z);
    }

    @Override // com.kwad.components.offline.api.core.api.IEnvironment
    public final void addOnAudioConflictListener(Context context, OfflineOnAudioConflictListener offlineOnAudioConflictListener) {
        if (context == null || offlineOnAudioConflictListener == null) {
            return;
        }
        C13958a.m64675aO(context).m64676a(offlineOnAudioConflictListener);
    }

    @Override // com.kwad.components.offline.api.core.api.IEnvironment
    public final void removeOnAudioConflictListener(Context context, OfflineOnAudioConflictListener offlineOnAudioConflictListener) {
        if (context == null || offlineOnAudioConflictListener == null) {
            return;
        }
        C13958a.m64675aO(context).m64677b(offlineOnAudioConflictListener);
    }

    @Override // com.kwad.components.offline.api.core.api.IEnvironment
    public final boolean isTKCrashCollectEnable() {
        return C14967c.aPR.getValue().booleanValue();
    }
}
