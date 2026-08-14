package com.kwad.sdk.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.telephony.CellInfo;
import android.telephony.CellLocation;
import android.telephony.CellSignalStrength;
import android.telephony.TelephonyManager;
import android.telephony.cdma.CdmaCellLocation;
import android.telephony.gsm.GsmCellLocation;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.content.ContextCompat;
import com.kuaishou.weapon.p887p0.C12995g;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.p1157k.p1158a.C15375b;
import com.kwad.sdk.p1157k.p1158a.C15379f;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15530h;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.kwad.sdk.utils.bj */
/* JADX INFO: loaded from: classes5.dex */
public final class C15584bj {
    private static Context bqf;
    private static Map<String, AbstractC15625m> bqg = new HashMap();

    public static void init(Context context) {
        if (context == null) {
            return;
        }
        InterfaceC15530h interfaceC15530h = (InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class);
        if (interfaceC15530h == null) {
            C14994c.m68247d("SensitiveInfoCollectors", "init sdkConfigProvider is null");
            return;
        }
        if (m71149Wn()) {
            if (bqg.containsKey("baseStationEnable")) {
                boolean zMo70129FH = interfaceC15530h.mo70129FH();
                AbstractC15625m abstractC15625mM71150ib = m71150ib("baseStationEnable");
                if (abstractC15625mM71150ib != null) {
                    abstractC15625mM71150ib.m71397cs(zMo70129FH);
                }
            }
            if (bqg.containsKey("simCardInfoEnable")) {
                boolean zMo70127FF = interfaceC15530h.mo70127FF();
                AbstractC15625m abstractC15625mM71150ib2 = m71150ib("simCardInfoEnable");
                if (abstractC15625mM71150ib2 != null) {
                    abstractC15625mM71150ib2.m71397cs(zMo70127FF);
                    return;
                }
                return;
            }
            return;
        }
        bqf = context.getApplicationContext();
        bqg.put("baseStationEnable", new a(interfaceC15530h.mo70129FH()));
        bqg.put("simCardInfoEnable", new b(interfaceC15530h.mo70127FF()));
    }

    @Nullable
    /* JADX INFO: renamed from: ib */
    private static <T> AbstractC15625m<T> m71150ib(String str) {
        try {
            return bqg.get(str);
        } catch (Exception unused) {
            return null;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: TB */
    public static C15375b m71147TB() {
        if (m71149Wn()) {
            return (C15375b) m71151ic("baseStationEnable");
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: TC */
    public static C15379f m71148TC() {
        if (m71149Wn()) {
            return (C15379f) m71151ic("simCardInfoEnable");
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: ic */
    private static <T> T m71151ic(String str) {
        AbstractC15625m abstractC15625mM71150ib = m71150ib(str);
        if (abstractC15625mM71150ib != null) {
            return (T) abstractC15625mM71150ib.m71396cX(bqf);
        }
        return null;
    }

    /* JADX INFO: renamed from: Wn */
    private static boolean m71149Wn() {
        return bqf != null;
    }

    /* JADX INFO: renamed from: com.kwad.sdk.utils.bj$a */
    public static class a extends AbstractC15625m<C15375b> {
        private static C15375b bqh;

        public a(boolean z) {
            super(z);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // com.kwad.sdk.utils.AbstractC15625m
        /* JADX INFO: renamed from: ek, reason: merged with bridge method [inline-methods] */
        public C15375b mo71154cY(Context context) {
            int lac;
            int cid;
            if (C15579be.readLocationDisable() || ((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70161ao(64L)) {
                return bqh;
            }
            C15375b c15375b = bqh;
            if (c15375b != null) {
                return c15375b;
            }
            CellInfo cellInfo = null;
            if (context == null || C15579be.readLocationDisable()) {
                return null;
            }
            if (ContextCompat.checkSelfPermission(context, C12995g.f54646g) == -1) {
                return null;
            }
            if (C15594bt.checkSelfPermission(context, C12995g.f54646g) == 0) {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                CellLocation cellLocation = telephonyManager.getCellLocation();
                if (cellLocation instanceof CdmaCellLocation) {
                    CdmaCellLocation cdmaCellLocation = (CdmaCellLocation) cellLocation;
                    cid = cdmaCellLocation.getBaseStationId();
                    lac = cdmaCellLocation.getNetworkId();
                } else if (cellLocation instanceof GsmCellLocation) {
                    GsmCellLocation gsmCellLocation = (GsmCellLocation) cellLocation;
                    cid = gsmCellLocation.getCid();
                    lac = gsmCellLocation.getLac();
                } else {
                    lac = -1;
                    cid = -1;
                }
                Iterator<CellInfo> it = telephonyManager.getAllCellInfo().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    CellInfo next = it.next();
                    if (next != null && next.isRegistered()) {
                        cellInfo = next;
                        break;
                    }
                }
                bqh = new C15375b(cid, lac, cellInfo != null ? m71152a(cellInfo) : -1);
            }
            return bqh;
        }

        @RequiresApi(api = 17)
        @SuppressLint({"BlockedPrivateApi"})
        /* JADX INFO: renamed from: a */
        private static int m71152a(CellInfo cellInfo) {
            if (cellInfo == null) {
                return -1;
            }
            try {
                return ((CellSignalStrength) C15547ab.callMethod(cellInfo, "getCellSignalStrength", new Object[0])).getLevel();
            } catch (Throwable unused) {
                return -1;
            }
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.utils.bj$b */
    public static class b extends AbstractC15625m<C15379f> {
        @Override // com.kwad.sdk.utils.AbstractC15625m
        @Nullable
        /* JADX INFO: renamed from: cY */
        public final /* synthetic */ C15379f mo71154cY(Context context) {
            return m71155el(context);
        }

        public b(boolean z) {
            super(z);
        }

        @Nullable
        /* JADX INFO: renamed from: el */
        private static C15379f m71155el(Context context) {
            C15379f c15379f = new C15379f();
            c15379f.bmF = C15580bf.m71112dX(context);
            c15379f.bmE = C15580bf.m71110dV(context);
            return c15379f;
        }
    }
}
