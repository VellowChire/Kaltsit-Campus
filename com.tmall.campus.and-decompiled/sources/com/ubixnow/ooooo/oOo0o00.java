package com.ubixnow.ooooo;

import android.content.Context;
import android.content.Intent;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: AdvertisingIdClient.java */
/* JADX INFO: loaded from: classes8.dex */
public class oOo0o00 {

    /* JADX INFO: compiled from: AdvertisingIdClient.java */
    public static final class OooO00o {
        public String OooO00o;
        public boolean OooO0O0;
    }

    private oOo0o00() {
    }

    public static OooO00o OooO00o(Context context) {
        oo000000 oo000000Var = new oo000000();
        oo000000Var.OooO0O0 = context;
        if (!oo000000Var.OooO00o(context)) {
            return null;
        }
        OooO00o oooO00o = oo000000Var.OooO00o;
        try {
            String string = Settings.Global.getString(context.getContentResolver(), "oaid");
            if (TextUtils.isEmpty(string)) {
                string = oO00OOOo.OooO0o0("oaid");
            }
            if (TextUtils.isEmpty(string)) {
                OooO00o(context, oo000000Var);
                return oooO00o;
            }
            oooO00o.OooO0O0 = false;
            oooO00o.OooO00o = string;
            return oooO00o;
        } catch (Exception unused) {
            OooO00o(context, oo000000Var);
            return oooO00o;
        }
    }

    public static boolean OooO0O0(Context context) {
        return new oo000000().OooO00o(context);
    }

    private static void OooO00o(Context context, oo000000 oo000000Var) {
        try {
            Intent intent = new Intent("com.hihonor.id.HnOaIdService");
            intent.setPackage("com.hihonor.id");
            context.bindService(intent, oo000000Var, 1);
            oo000000Var.OooO0o0.await(2000L, TimeUnit.MILLISECONDS);
            oo000000Var.OooO00o();
        } catch (Exception e) {
            e.printStackTrace();
            Log.e("AdvertisingIdPlatform", "getAdvertisingIdInfo error=" + e.getMessage());
            oo000000Var.OooO00o();
        }
    }
}
