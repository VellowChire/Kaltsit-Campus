package com.kwad.sdk.crash;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.crash.model.C15285a;
import com.kwad.sdk.crash.model.C15287c;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.crash.c */
/* JADX INFO: loaded from: classes5.dex */
public class C15265c {
    private static final String TAG = "c";

    /* JADX INFO: renamed from: Nt */
    public final String f59674Nt;
    public final boolean aGw;
    public final boolean bdA;
    public final boolean bdB;
    public final C15287c bdE;
    public final C15285a bdF;
    public final InterfaceC15270h bdG;
    public final String[] bdH;
    public final String[] bdI;
    public final boolean bdJ;
    public final InterfaceC15268f bdK;
    public final String bdL;
    public final String bdM;
    public final String bdN;
    public final String bdO;
    public final String bdP;
    public final String bdQ;
    public final String bdR;
    public final String bdS;
    public final String bdT;
    public final List<C15260a> bdU;
    public final double bdv;
    public final String channel;
    public final Context context;
    public final String platform;
    public final String sdkVersion;

    public /* synthetic */ C15265c(a aVar, byte b) {
        this(aVar);
    }

    private C15265c(a aVar) {
        C15287c c15287c = new C15287c();
        this.bdE = c15287c;
        C15285a c15285a = new C15285a();
        this.bdF = c15285a;
        ArrayList arrayList = new ArrayList();
        this.bdU = arrayList;
        this.bdJ = aVar.bdJ;
        this.bdA = aVar.bdA;
        this.bdB = aVar.bdB;
        this.aGw = aVar.aGw;
        this.bdQ = aVar.bdQ;
        this.bdR = aVar.bdR;
        this.bdS = aVar.bdS;
        this.bdT = aVar.bdT;
        this.context = aVar.context;
        this.bdK = aVar.bdK;
        this.platform = aVar.platform;
        this.bdL = aVar.bdL;
        this.bdM = aVar.bdM;
        this.bdN = aVar.bdN;
        this.sdkVersion = aVar.sdkVersion;
        this.f59674Nt = aVar.f59675Nt;
        this.channel = aVar.channel;
        this.bdO = aVar.bdO;
        this.bdP = aVar.bdP;
        c15285a.mAppId = aVar.appId;
        c15285a.mAppName = aVar.appName;
        c15285a.beC = aVar.appVersion;
        c15285a.beB = aVar.appPackageName;
        c15287c.beM = aVar.sdkApiVersion;
        c15287c.beN = aVar.sdkApiVersionCode;
        c15287c.mSdkVersion = aVar.sdkVersion;
        c15287c.beL = aVar.aWw;
        c15287c.beK = aVar.bdV;
        c15287c.beO = aVar.sdkType;
        this.bdG = aVar.bdW;
        this.bdH = aVar.bdX;
        this.bdI = aVar.bdY;
        arrayList.addAll(aVar.bdU);
        this.bdv = aVar.bdv;
    }

    /* JADX INFO: renamed from: Qa */
    public final InterfaceC15268f m69632Qa() {
        return this.bdK;
    }

    public final boolean isDebugMode() {
        return this.bdJ;
    }

    /* JADX INFO: renamed from: com.kwad.sdk.crash.c$a */
    public static class a {

        /* JADX INFO: renamed from: Nt */
        private String f59675Nt;
        private int aWw;
        private String appId;
        private String appName;
        private String appPackageName;
        private String appVersion;
        private InterfaceC15268f bdK;
        private String bdL;
        private String bdM;
        private String bdN;
        private String bdO;
        private String bdP;
        private String bdV;
        private InterfaceC15270h bdW;
        private String[] bdX;
        public String[] bdY;
        private String channel;
        private Context context;
        private String platform;
        private String sdkApiVersion;
        private int sdkApiVersionCode;
        public int sdkType;
        private String sdkVersion;
        private boolean bdJ = false;
        private boolean bdA = false;
        private boolean bdB = false;
        private boolean aGw = false;
        private String bdQ = "";
        private String bdR = "";
        private String bdS = "";
        private String bdT = "";
        private List<C15260a> bdU = new ArrayList();
        private double bdv = 1.0d;

        /* JADX INFO: renamed from: bW */
        public final a m69668bW(boolean z) {
            this.bdA = z;
            return this;
        }

        /* JADX INFO: renamed from: bX */
        public final a m69669bX(boolean z) {
            this.bdB = z;
            return this;
        }

        /* JADX INFO: renamed from: bY */
        public final a m69670bY(boolean z) {
            this.aGw = z;
            return this;
        }

        /* JADX INFO: renamed from: fW */
        public final a m69677fW(String str) {
            this.bdQ = str;
            return this;
        }

        /* JADX INFO: renamed from: fX */
        public final a m69678fX(String str) {
            this.bdR = str;
            return this;
        }

        /* JADX INFO: renamed from: cw */
        public final a m69671cw(Context context) {
            this.context = context;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m69666a(InterfaceC15268f interfaceC15268f) {
            this.bdK = interfaceC15268f;
            return this;
        }

        /* JADX INFO: renamed from: fY */
        public final a m69679fY(String str) {
            this.platform = str;
            return this;
        }

        /* JADX INFO: renamed from: fZ */
        public final a m69680fZ(String str) {
            this.bdL = str;
            return this;
        }

        /* JADX INFO: renamed from: ga */
        public final a m69681ga(String str) {
            this.f59675Nt = str;
            return this;
        }

        /* JADX INFO: renamed from: gb */
        public final a m69682gb(String str) {
            this.channel = str;
            return this;
        }

        /* JADX INFO: renamed from: gc */
        public final a m69683gc(String str) {
            this.bdP = str;
            return this;
        }

        /* JADX INFO: renamed from: gd */
        public final a m69684gd(String str) {
            this.bdV = str;
            return this;
        }

        /* JADX INFO: renamed from: ge */
        public final a m69685ge(String str) {
            this.sdkVersion = str;
            return this;
        }

        /* JADX INFO: renamed from: eV */
        public final a m69674eV(int i) {
            this.aWw = i;
            return this;
        }

        /* JADX INFO: renamed from: gf */
        public final a m69686gf(String str) {
            this.sdkApiVersion = str;
            return this;
        }

        /* JADX INFO: renamed from: eW */
        public final a m69675eW(int i) {
            this.sdkApiVersionCode = i;
            return this;
        }

        /* JADX INFO: renamed from: eX */
        public final a m69676eX(int i) {
            this.sdkType = 1;
            return this;
        }

        /* JADX INFO: renamed from: gg */
        public final a m69687gg(String str) {
            this.appPackageName = str;
            return this;
        }

        /* JADX INFO: renamed from: gh */
        public final a m69688gh(String str) {
            this.appId = str;
            return this;
        }

        /* JADX INFO: renamed from: gi */
        public final a m69689gi(String str) {
            this.appName = str;
            return this;
        }

        /* JADX INFO: renamed from: gj */
        public final a m69690gj(String str) {
            this.appVersion = str;
            return this;
        }

        /* JADX INFO: renamed from: gk */
        public final a m69691gk(String str) {
            this.bdM = str;
            return this;
        }

        /* JADX INFO: renamed from: gl */
        public final a m69692gl(String str) {
            this.bdN = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m69667a(InterfaceC15270h interfaceC15270h) {
            this.bdW = interfaceC15270h;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public final a m69672d(String[] strArr) {
            this.bdX = strArr;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public final a m69673e(String[] strArr) {
            this.bdY = strArr;
            return this;
        }

        /* JADX INFO: renamed from: N */
        public final a m69664N(List<String> list) {
            for (String str : list) {
                if (!TextUtils.isEmpty(str)) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        C15260a c15260a = new C15260a();
                        c15260a.parseJson(jSONObject);
                        this.bdU.add(c15260a);
                    } catch (Exception e) {
                        C14994c.m68256w(C15265c.TAG, Log.getStackTraceString(e));
                    }
                }
            }
            return this;
        }

        /* JADX INFO: renamed from: k */
        public final a m69695k(double d) {
            this.bdv = d;
            return this;
        }

        /* JADX INFO: renamed from: gm */
        public final a m69693gm(String str) {
            this.bdS = str;
            return this;
        }

        /* JADX INFO: renamed from: gn */
        public final a m69694gn(String str) {
            this.bdT = str;
            return this;
        }

        /* JADX INFO: renamed from: Qc */
        public final C15265c m69665Qc() {
            return new C15265c(this, (byte) 0);
        }
    }
}
