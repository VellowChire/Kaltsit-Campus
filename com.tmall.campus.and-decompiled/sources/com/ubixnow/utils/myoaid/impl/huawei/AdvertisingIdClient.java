package com.ubixnow.utils.myoaid.impl.huawei;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Keep;
import com.ubixnow.ooooo.AbstractC23640c;
import com.ubixnow.ooooo.C23638a;
import com.ubixnow.ooooo.InterfaceC23642e;
import com.ubixnow.ooooo.O0O0;
import com.ubixnow.ooooo.O0OO00;
import com.ubixnow.ooooo.Oo0000;
import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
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

    public static class OooO00o implements Runnable {
        public final /* synthetic */ Context OooO00o;

        public OooO00o(Context context) {
            this.OooO00o = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                AdvertisingIdClient.requestAdvertisingIdInfo(this.OooO00o);
            } catch (Throwable th) {
                Log.w("AdIdClient", "update Id err: " + th.getClass().getSimpleName());
            }
        }
    }

    private static Info getIdInfoViaAIDL(Context context) throws IOException {
        try {
            context.getPackageManager().getPackageInfo(C23638a.OooO00o(context), 64);
            O0OO00 o0oo00 = new O0OO00();
            Intent intent = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
            intent.setPackage(C23638a.OooO00o(context));
            try {
                if (!context.bindService(intent, o0oo00, 1)) {
                    throw new IOException("bind failed");
                }
                try {
                    try {
                        InterfaceC23642e interfaceC23642eOooO00o = InterfaceC23642e.OooO0O0.OooO00o(o0oo00.OooO00o());
                        return new Info(interfaceC23642eOooO00o.OooOO0O(), interfaceC23642eOooO00o.OooO0oO());
                    } catch (RemoteException unused) {
                        throw new IOException("bind hms service RemoteException");
                    }
                } catch (InterruptedException unused2) {
                    throw new IOException("bind hms service InterruptedException");
                }
            } finally {
                try {
                    context.unbindService(o0oo00);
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
            context.getPackageManager().getPackageInfo(C23638a.OooO00o(context), 128);
            new Intent("com.uodis.opendevice.OPENIDS_SERVICE").setPackage(C23638a.OooO00o(context));
            return !r1.queryIntentServices(r2, 0).isEmpty();
        } catch (PackageManager.NameNotFoundException | Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Info requestAdvertisingIdInfo(Context context) throws IOException {
        return Oo0000.OooO0Oo(context) ? Oo0000.OooO0OO(context) : getIdInfoViaAIDL(context);
    }

    private static void updateAdvertisingIdInfo(Context context) {
        AbstractC23640c.OooO00o.execute(new OooO00o(context));
    }

    @Keep
    public static boolean verifyAdId(Context context, String str, boolean z) throws O0O0 {
        Info infoRequestAdvertisingIdInfo = requestAdvertisingIdInfo(context);
        if (infoRequestAdvertisingIdInfo != null) {
            return TextUtils.equals(str, infoRequestAdvertisingIdInfo.getId()) && z == infoRequestAdvertisingIdInfo.isLimitAdTrackingEnabled();
        }
        Log.w("AdIdClient", "info is null");
        return false;
    }

    @Keep
    public static Info getAdvertisingIdInfo(Context context) throws IOException {
        try {
            if (TextUtils.isEmpty(Settings.Global.getString(context.getContentResolver(), "pps_oaid_c"))) {
                return null;
            }
            Info infoOooO00o = Oo0000.OooO00o(context);
            if (infoOooO00o != null) {
                return infoOooO00o;
            }
            return null;
        } catch (Throwable th) {
            Log.w("AdIdClient", "get Id err: " + th.getClass().getSimpleName());
            return null;
        }
    }
}
