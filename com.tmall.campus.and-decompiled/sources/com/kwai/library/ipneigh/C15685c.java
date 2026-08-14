package com.kwai.library.ipneigh;

import android.content.Context;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import com.taobao.accs.utl.UtilityImpl;

/* JADX INFO: renamed from: com.kwai.library.ipneigh.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C15685c {
    /* JADX INFO: renamed from: eV */
    public static C15686d m71653eV(Context context) {
        return m71651F(context, false);
    }

    /* JADX INFO: renamed from: F */
    private static C15686d m71651F(Context context, boolean z) {
        return m71652b(context, false, false);
    }

    /* JADX INFO: renamed from: b */
    private static C15686d m71652b(Context context, boolean z, boolean z2) {
        String strM71642j;
        try {
            if (!C15684b.isWifiConnected(context)) {
                return new C15686d("", false, "");
            }
            String strM71648gs = C15684b.m71648gs(((WifiManager) context.getApplicationContext().getSystemService(UtilityImpl.NET_TYPE_WIFI)).getDhcpInfo().gateway);
            if (z) {
                strM71642j = "";
            } else {
                strM71642j = C15683a.m71645iO("timeout 5 ip neigh show " + strM71648gs);
            }
            if (z || TextUtils.isEmpty(strM71642j)) {
                strM71642j = KwaiIpNeigh.m71642j(strM71648gs, false);
            }
            return new C15686d(C15684b.m71650iQ(strM71642j), !TextUtils.isEmpty(r3), strM71642j);
        } catch (Throwable th) {
            return new C15686d("", false, th.getMessage());
        }
    }
}
