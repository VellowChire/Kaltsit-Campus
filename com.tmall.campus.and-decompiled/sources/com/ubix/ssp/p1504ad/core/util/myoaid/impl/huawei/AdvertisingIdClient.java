package com.ubix.ssp.p1504ad.core.util.myoaid.impl.huawei;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Keep;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1539i.p1541b.InterfaceC23300a;
import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
@Keep
public class AdvertisingIdClient {
    private static final String SETTINGS_AD_ID = "pps_oaid";
    private static final String SETTINGS_TRACK_LIMIT = "pps_track_limit";
    private static final String TAG = "AdvertisingIdClient";

    @Keep
    public static final class Info {
        private final String advertisingId;
        private final boolean limitAdTrackingEnabled;

        @Keep
        public Info(String str, boolean z) {
            this.advertisingId = str;
            this.limitAdTrackingEnabled = z;
        }

        @Keep
        public String getId() {
            return this.advertisingId;
        }

        @Keep
        public boolean isLimitAdTrackingEnabled() {
            return this.limitAdTrackingEnabled;
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.core.util.myoaid.impl.huawei.AdvertisingIdClient$a */
    public static class RunnableC23150a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f71732a;

        public RunnableC23150a(Context context) {
            this.f71732a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                AdvertisingIdClient.requestAdvertisingIdInfo(this.f71732a);
            } catch (Throwable th) {
                Log.w("AdIdClient", "update Id err: " + th.getClass().getSimpleName());
            }
        }
    }

    @Keep
    public static Info getAdvertisingIdInfo(Context context) {
        try {
            if (TextUtils.isEmpty(Settings.Global.getString(context.getContentResolver(), "pps_oaid_c"))) {
                return null;
            }
            Info infoM78903a = C23153c.m78903a(context);
            return infoM78903a != null ? infoM78903a : requestAdvertisingIdInfo(context);
        } catch (Throwable th) {
            Log.w("AdIdClient", "get Id err: " + th.getClass().getSimpleName());
            return null;
        }
    }

    private static Info getIdInfoViaAIDL(Context context) throws IOException {
        try {
            context.getPackageManager().getPackageInfo(C23154d.m78909a(context), 64);
            ServiceConnectionC23152b serviceConnectionC23152b = new ServiceConnectionC23152b();
            Intent intent = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
            intent.setPackage(C23154d.m78909a(context));
            try {
                if (!context.bindService(intent, serviceConnectionC23152b, 1)) {
                    throw new IOException("bind failed");
                }
                try {
                    try {
                        InterfaceC23300a interfaceC23300aM79904a = InterfaceC23300a.a.m79904a(serviceConnectionC23152b.m78902a());
                        return new Info(interfaceC23300aM79904a.mo79903j(), interfaceC23300aM79904a.mo79902g());
                    } catch (RemoteException unused) {
                        throw new IOException("bind hms service RemoteException");
                    }
                } catch (InterruptedException unused2) {
                    throw new IOException("bind hms service InterruptedException");
                }
            } finally {
                try {
                    context.unbindService(serviceConnectionC23152b);
                } catch (Throwable th) {
                    Log.w("AdIdClient", "unbind " + th.getClass().getSimpleName());
                }
            }
        } catch (PackageManager.NameNotFoundException unused3) {
            throw new IOException("Service not found");
        } catch (Exception unused4) {
            throw new IOException("Service not found: Exception");
        }
    }

    @Keep
    public static boolean isAdvertisingIdAvailable(Context context) {
        try {
            context.getPackageManager().getPackageInfo(C23154d.m78909a(context), 128);
            new Intent("com.uodis.opendevice.OPENIDS_SERVICE").setPackage(C23154d.m78909a(context));
            return !r1.queryIntentServices(r2, 0).isEmpty();
        } catch (PackageManager.NameNotFoundException | Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Info requestAdvertisingIdInfo(Context context) {
        if (C23153c.m78907d(context)) {
            C23329t.m80223e(TAG, "requestAdvertisingIdInfo via provider");
            return C23153c.m78906c(context);
        }
        C23329t.m80223e(TAG, "requestAdvertisingIdInfo via aidl");
        return getIdInfoViaAIDL(context);
    }

    private static void updateAdvertisingIdInfo(Context context) {
        AbstractC23156f.f71759a.execute(new RunnableC23150a(context));
    }

    @Keep
    public static boolean verifyAdId(Context context, String str, boolean z) {
        Info infoRequestAdvertisingIdInfo = requestAdvertisingIdInfo(context);
        if (infoRequestAdvertisingIdInfo != null) {
            return TextUtils.equals(str, infoRequestAdvertisingIdInfo.getId()) && z == infoRequestAdvertisingIdInfo.isLimitAdTrackingEnabled();
        }
        Log.w("AdIdClient", "info is null");
        return false;
    }
}
