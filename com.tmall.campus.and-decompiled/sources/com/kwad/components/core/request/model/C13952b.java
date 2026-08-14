package com.kwad.components.core.request.model;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.p1157k.p1158a.C15375b;
import com.kwad.sdk.p1157k.p1158a.C15377d;
import com.kwad.sdk.p1157k.p1158a.C15378e;
import com.kwad.sdk.p1157k.p1158a.C15379f;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.AbiUtil;
import com.kwad.sdk.utils.C15548ac;
import com.kwad.sdk.utils.C15580bf;
import com.kwad.sdk.utils.C15586bl;
import com.kwad.sdk.utils.C15594bt;
import com.kwad.sdk.utils.C15613cf;
import com.kwad.sdk.utils.p1172c.C15605d;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.request.model.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13952b implements InterfaceC14555b {

    /* JADX INFO: renamed from: Ns */
    private String f59385Ns;

    /* JADX INFO: renamed from: Sb */
    private int f59386Sb;
    private String ajS;
    private int ajT;
    private String ajU;
    private Long ajV;
    private Long ajW;
    private Long ajX;
    private Long ajY;
    private String ajZ;
    private String aka;
    private long akc;
    private String akd;
    private long ake;
    private String akg;
    private String akh;
    private boolean aki;
    private List<a> akj;
    private C15379f akk;
    private C15377d akl;
    private C15375b akm;
    private List<C15378e> akn;
    private List<C15613cf.a> akb = new CopyOnWriteArrayList();
    private int akf = -1;
    private float screenBrightness = -1.0f;

    /* JADX INFO: renamed from: Se */
    private int f59387Se = -1;

    @Override // com.kwad.sdk.core.InterfaceC14555b
    public final void parseJson(@Nullable JSONObject jSONObject) {
    }

    private static Context getContext() {
        return ServiceProvider.m70651Ud();
    }

    @WorkerThread
    /* JADX INFO: renamed from: we */
    public static C13952b m64655we() {
        C13952b c13952b = new C13952b();
        c13952b.ajT = C15594bt.m71224WJ();
        c13952b.ajU = AbiUtil.m70668cK(getContext());
        c13952b.f59386Sb = C15594bt.m71254es(getContext());
        c13952b.ajV = Long.valueOf(C15594bt.m71255et(getContext()));
        c13952b.ajW = Long.valueOf(C15594bt.m71253ep(getContext()));
        c13952b.ajX = Long.valueOf(C15594bt.m71221WG());
        c13952b.ajY = Long.valueOf(C15594bt.m71222WH());
        c13952b.ajZ = C15580bf.m71108dT(getContext());
        c13952b.aka = C15580bf.m71109dU(getContext());
        c13952b.akb.addAll(C15580bf.m71125o(getContext(), 15));
        c13952b.akc = C15594bt.m71229WO();
        c13952b.ake = C15594bt.m71230WP();
        c13952b.akh = C15594bt.m71231WQ();
        c13952b.akg = C15594bt.m71232WR();
        c13952b.f59385Ns = C15594bt.m71233WS();
        c13952b.akd = C15594bt.m71234WT();
        Context context = getContext();
        if (context != null) {
            c13952b.akf = C15594bt.m71247eA(context);
            c13952b.akj = new CopyOnWriteArrayList(a.m64656aN(context));
            c13952b.m64654aM(context);
        }
        c13952b.akl = C15605d.m71306eJ(context);
        c13952b.akm = C15580bf.m71085TB();
        c13952b.akn = C15586bl.m71170Wp().m71177Wq();
        c13952b.akk = C15580bf.m71086TC();
        try {
            c13952b.ajS = Build.HARDWARE;
        } catch (Throwable unused) {
        }
        return c13952b;
    }

    /* JADX INFO: renamed from: aM */
    private void m64654aM(@NonNull Context context) {
        if (C14969e.m68211ao(512L)) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
        intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
        try {
            Intent intentRegisterReceiver = context.registerReceiver(null, intentFilter);
            if (intentRegisterReceiver != null) {
                int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
                this.aki = intExtra == 2 || intExtra == 5;
                int intExtra2 = intentRegisterReceiver.getIntExtra("plugged", -1);
                if (intExtra2 == 2) {
                    this.f59387Se = 1;
                    return;
                }
                if (intExtra2 == 1) {
                    this.f59387Se = 2;
                } else if (intExtra2 == 4) {
                    this.f59387Se = 3;
                } else if (intExtra2 == 0) {
                    this.f59387Se = 0;
                }
            }
        } catch (Exception e) {
            C14994c.printStackTrace(e);
        }
    }

    @Override // com.kwad.sdk.core.InterfaceC14555b
    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        C15548ac.putValue(jSONObject, "cpuCount", this.ajT);
        C15548ac.putValue(jSONObject, "cpuAbi", this.ajU);
        C15548ac.putValue(jSONObject, "batteryPercent", this.f59386Sb);
        C15548ac.putValue(jSONObject, "totalMemorySize", this.ajV.longValue());
        C15548ac.putValue(jSONObject, "availableMemorySize", this.ajW.longValue());
        C15548ac.putValue(jSONObject, "totalDiskSize", this.ajX.longValue());
        C15548ac.putValue(jSONObject, "availableDiskSize", this.ajY.longValue());
        C15548ac.putValue(jSONObject, "imsi", this.ajZ);
        C15548ac.putValue(jSONObject, "iccid", this.aka);
        C15548ac.putValue(jSONObject, "wifiList", this.akb);
        C15548ac.putValue(jSONObject, "bootTime", this.akc);
        C15548ac.putValue(jSONObject, "romName", this.f59385Ns);
        C15548ac.putValue(jSONObject, "romVersion", this.akd);
        C15548ac.putValue(jSONObject, "romBuildTimestamp", this.ake);
        C15548ac.putValue(jSONObject, "ringerMode", this.akf);
        C15548ac.putValue(jSONObject, "audioStreamInfo", this.akj);
        C15548ac.putValue(jSONObject, "baseBandVersion", this.akg);
        C15548ac.putValue(jSONObject, "fingerPrint", this.akh);
        C15548ac.putValue(jSONObject, "screenBrightness", this.screenBrightness);
        C15548ac.putValue(jSONObject, "isCharging", this.aki);
        C15548ac.putValue(jSONObject, "chargeType", this.f59387Se);
        C15379f c15379f = this.akk;
        if (c15379f != null) {
            C15548ac.m70816a(jSONObject, "simCardInfo", c15379f);
        }
        C15377d c15377d = this.akl;
        if (c15377d != null) {
            C15548ac.m70816a(jSONObject, "environmentInfo", c15377d);
        }
        C15375b c15375b = this.akm;
        if (c15375b != null) {
            C15548ac.m70816a(jSONObject, "baseStationInfo", c15375b);
        }
        List<C15378e> list = this.akn;
        if (list != null) {
            C15548ac.putValue(jSONObject, "sensorEventInfoList", list);
        }
        C15548ac.putValue(jSONObject, "machineName", this.ajS);
        return jSONObject;
    }

    /* JADX INFO: renamed from: com.kwad.components.core.request.model.b$a */
    @KsJson
    public static class a extends C15131a implements InterfaceC14555b {
        public int ako = -1;
        public int akp = -1;
        public int akq = -1;
        public int streamType;

        /* JADX INFO: renamed from: bT */
        private static int m64657bT(int i) {
            if (i == 0) {
                return 0;
            }
            int i2 = 1;
            if (i != 1) {
                i2 = 2;
                if (i != 2) {
                    i2 = 3;
                    if (i != 3) {
                        i2 = 4;
                        if (i != 4) {
                            i2 = 5;
                            if (i != 5) {
                                return 0;
                            }
                        }
                    }
                }
            }
            return i2;
        }

        private a(int i) {
            this.streamType = i;
        }

        /* JADX INFO: renamed from: aN */
        public static List<a> m64656aN(Context context) {
            ArrayList arrayList = new ArrayList();
            if (context == null || C14969e.m68211ao(256L)) {
                return arrayList;
            }
            try {
                AudioManager audioManager = (AudioManager) context.getSystemService("audio");
                if (audioManager == null) {
                    return arrayList;
                }
                for (int i = 0; i <= 5; i++) {
                    a aVar = new a(i);
                    int iM64657bT = m64657bT(i);
                    aVar.akq = audioManager.getStreamVolume(iM64657bT);
                    aVar.ako = audioManager.getStreamMaxVolume(iM64657bT);
                    if (Build.VERSION.SDK_INT >= 28) {
                        aVar.akp = audioManager.getStreamMinVolume(iM64657bT);
                    }
                    arrayList.add(aVar);
                }
            } catch (Exception unused) {
            }
            return arrayList;
        }
    }
}
