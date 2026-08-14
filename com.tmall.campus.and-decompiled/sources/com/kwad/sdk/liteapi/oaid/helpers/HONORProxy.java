package com.kwad.sdk.liteapi.oaid.helpers;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.kwad.sdk.liteapi.LiteApiLogger;
import com.kwad.sdk.liteapi.oaid.interfaces.HONORProxyInterface;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public class HONORProxy {
    public C15418c info;
    public Context mContext;
    public final BinderC15416a mBinderOne = new BinderC15416a();
    public final BinderC15417b mBinderTwo = new BinderC15417b();
    public final CountDownLatch mCountDownLatch = new CountDownLatch(2);

    /* JADX INFO: renamed from: com.kwad.sdk.liteapi.oaid.helpers.HONORProxy$c */
    public static final class C15418c {
        public boolean aUJ;

        /* JADX INFO: renamed from: id */
        public String f59688id;
    }

    /* JADX INFO: renamed from: com.kwad.sdk.liteapi.oaid.helpers.HONORProxy$a */
    public class BinderC15416a extends HONORProxyInterface.AbstractBinderC15427a {
        @Override // com.kwad.sdk.liteapi.oaid.interfaces.HONORProxyInterface.AbstractBinderC15427a, com.kwad.sdk.liteapi.oaid.interfaces.HONORProxyInterface
        /* JADX INFO: renamed from: a */
        public final void mo70225a(int i, long j, boolean z, float f, double d, String str) {
        }

        public BinderC15416a() {
        }

        @Override // com.kwad.sdk.liteapi.oaid.interfaces.HONORProxyInterface.AbstractBinderC15427a, com.kwad.sdk.liteapi.oaid.interfaces.HONORProxyInterface
        /* JADX INFO: renamed from: a */
        public final void mo70226a(int i, Bundle bundle) {
            LiteApiLogger.m70220d("HONORDeviceIDHelper", "OAIDCallBack handleResult retCode = " + i + " retInfo = " + bundle);
            if (i == 0) {
                try {
                    C15418c c15418c = HONORProxy.this.info;
                    if (c15418c != null) {
                        c15418c.f59688id = bundle.getString("oa_id_flag");
                        LiteApiLogger.m70220d("HONORDeviceIDHelper", "OAIDCallBack handleResult success");
                    }
                } catch (Throwable th) {
                    LiteApiLogger.m70220d("HONORDeviceIDHelper", "OAIDCallBack handleResult error: " + th.getMessage());
                    return;
                }
            }
            HONORProxy.countDown(HONORProxy.this);
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.liteapi.oaid.helpers.HONORProxy$b */
    public class BinderC15417b extends HONORProxyInterface.AbstractBinderC15427a {
        @Override // com.kwad.sdk.liteapi.oaid.interfaces.HONORProxyInterface.AbstractBinderC15427a, com.kwad.sdk.liteapi.oaid.interfaces.HONORProxyInterface
        /* JADX INFO: renamed from: a */
        public final void mo70225a(int i, long j, boolean z, float f, double d, String str) {
        }

        public BinderC15417b() {
        }

        @Override // com.kwad.sdk.liteapi.oaid.interfaces.HONORProxyInterface.AbstractBinderC15427a, com.kwad.sdk.liteapi.oaid.interfaces.HONORProxyInterface
        /* JADX INFO: renamed from: a */
        public final void mo70226a(int i, Bundle bundle) {
            LiteApiLogger.m70220d("HONORDeviceIDHelper", "OAIDLimitCallback handleResult retCode=" + i + " retInfo= " + bundle);
            if (i == 0) {
                try {
                    if (HONORProxy.this.info != null) {
                        boolean z = bundle.getBoolean("oa_id_limit_state");
                        HONORProxy.this.info.aUJ = z;
                        LiteApiLogger.m70220d("HONORDeviceIDHelper", "OAIDLimitCallback handleResult success  isLimit=" + z);
                    }
                } catch (Throwable th) {
                    LiteApiLogger.m70220d("HONORDeviceIDHelper", "OAIDLimitCallback handleResult error:  " + th.getMessage());
                    return;
                }
            }
            HONORProxy.countDown(HONORProxy.this);
        }
    }

    public boolean isAdvertisingIdAvailable(Context context) {
        PackageManager packageManager;
        Intent intent;
        try {
            packageManager = context.getPackageManager();
            intent = new Intent("com.hihonor.id.HnOaIdService");
            intent.setPackage("com.hihonor.id");
        } catch (Exception unused) {
        }
        return !packageManager.queryIntentServices(intent, 0).isEmpty();
    }

    public static void countDown(HONORProxy hONORProxy) {
        try {
            hONORProxy.mCountDownLatch.countDown();
        } catch (Exception e) {
            LiteApiLogger.m70220d("HONORDeviceIDHelper", "doCountDown  error:  " + e.getMessage());
        }
    }
}
