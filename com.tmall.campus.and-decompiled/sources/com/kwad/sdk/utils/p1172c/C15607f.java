package com.kwad.sdk.utils.p1172c;

import android.content.Context;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.kuaishou.weapon.p887p0.C12995g;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14960c;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15527e;
import com.kwad.sdk.utils.C15548ac;
import com.kwad.sdk.utils.C15613cf;
import com.taobao.accs.utl.UtilityImpl;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.kwad.sdk.utils.c.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C15607f extends AbstractC15602a<List<C15613cf.a>, a> {
    private static volatile boolean brE = false;

    /* JADX INFO: renamed from: com.kwad.sdk.utils.c.f$a */
    public static class a {
        public Context mContext;
        public int maxSize;
    }

    @Override // com.kwad.sdk.utils.p1172c.AbstractC15602a
    public final /* synthetic */ String dataToString(List<C15613cf.a> list) {
        return m71313ab(list);
    }

    @Override // com.kwad.sdk.utils.p1172c.AbstractC15602a
    /* JADX INFO: renamed from: x */
    public final /* synthetic */ List<C15613cf.a> mo71297x(a aVar) {
        return m71312a(aVar);
    }

    public C15607f() {
        super("ksad_wifi_info");
    }

    /* JADX INFO: renamed from: ab */
    private static String m71313ab(List<C15613cf.a> list) {
        try {
            return C15548ac.m70812Y(list).toString();
        } catch (Exception e) {
            InterfaceC15527e interfaceC15527e = (InterfaceC15527e) ServiceProvider.get(InterfaceC15527e.class);
            if (interfaceC15527e == null) {
                return null;
            }
            interfaceC15527e.gatherException(e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.utils.p1172c.AbstractC15602a
    /* JADX INFO: renamed from: iF, reason: merged with bridge method [inline-methods] */
    public List<C15613cf.a> mo71296iA(String str) {
        try {
            return C15548ac.m70813a(str, new InterfaceC14960c<C15613cf.a>() { // from class: com.kwad.sdk.utils.c.f.1
                @Override // com.kwad.sdk.core.InterfaceC14960c
                /* JADX INFO: renamed from: IA */
                public final /* synthetic */ InterfaceC14555b mo66964IA() {
                    return m71316XI();
                }

                /* JADX INFO: renamed from: XI */
                private static C15613cf.a m71316XI() {
                    return new C15613cf.a();
                }
            });
        } catch (Exception e) {
            InterfaceC15527e interfaceC15527e = (InterfaceC15527e) ServiceProvider.get(InterfaceC15527e.class);
            if (interfaceC15527e == null) {
                return null;
            }
            interfaceC15527e.gatherException(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static List<C15613cf.a> m71312a(a aVar) {
        WifiManager wifiManager;
        CopyOnWriteArrayList copyOnWriteArrayList = null;
        try {
            if (brE) {
                return null;
            }
            Context context = aVar.mContext;
            if (m71314eG(context) || (wifiManager = (WifiManager) context.getApplicationContext().getSystemService(UtilityImpl.NET_TYPE_WIFI)) == null) {
                return null;
            }
            CopyOnWriteArrayList copyOnWriteArrayList2 = new CopyOnWriteArrayList();
            try {
                WifiInfo connectionInfo = wifiManager.getConnectionInfo();
                List<ScanResult> scanResults = wifiManager.getScanResults();
                if (scanResults == null) {
                    return copyOnWriteArrayList2;
                }
                for (ScanResult scanResult : scanResults) {
                    C15613cf.a aVar2 = new C15613cf.a();
                    aVar2.brG = scanResult.SSID;
                    aVar2.brH = scanResult.BSSID;
                    aVar2.level = scanResult.level;
                    if (connectionInfo.getBSSID() != null && scanResult.BSSID != null && TextUtils.equals(connectionInfo.getBSSID().replace("\"", ""), scanResult.BSSID.replace("\"", "")) && connectionInfo.getSSID() != null && scanResult.SSID != null && TextUtils.equals(connectionInfo.getSSID().replace("\"", ""), scanResult.SSID.replace("\"", ""))) {
                        copyOnWriteArrayList2.add(0, aVar2);
                    } else {
                        copyOnWriteArrayList2.add(aVar2);
                    }
                    if (copyOnWriteArrayList2.size() >= aVar.maxSize) {
                        return copyOnWriteArrayList2;
                    }
                }
                return copyOnWriteArrayList2;
            } catch (Exception e) {
                e = e;
                copyOnWriteArrayList = copyOnWriteArrayList2;
            }
        } catch (Exception e2) {
            e = e2;
        }
        brE = true;
        C14994c.printStackTraceOnly(e);
        return copyOnWriteArrayList;
    }

    /* JADX INFO: renamed from: eG */
    private static boolean m71314eG(Context context) {
        return (context.getApplicationInfo().targetSdkVersion < 29 || Build.VERSION.SDK_INT < 29) ? ContextCompat.checkSelfPermission(context, C12995g.f54646g) == -1 && ContextCompat.checkSelfPermission(context, C12995g.f54647h) == -1 : ContextCompat.checkSelfPermission(context, C12995g.f54646g) == -1;
    }
}
