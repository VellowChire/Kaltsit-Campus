package com.byazt.dxk;

import androidx.annotation.NonNull;
import com.byazt.p335du.C7565w;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.dxk.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 935, 63})
public class C7579a {

    /* JADX INFO: renamed from: a */
    public static String f32186a = "download_start";

    /* JADX INFO: renamed from: dt */
    public static String f32187dt = "install_start";

    /* JADX INFO: renamed from: fo */
    public static String f32188fo = "rm_entry_finish";

    /* JADX INFO: renamed from: g */
    public static String f32189g = "load_finish";

    /* JADX INFO: renamed from: i */
    public static String f32190i = "install_finish";

    /* JADX INFO: renamed from: l */
    public static volatile C7579a f32191l = null;

    /* JADX INFO: renamed from: mj */
    public static String f32192mj = "7z_unzip_finish";

    /* JADX INFO: renamed from: t */
    public static String f32193t = "download_finish";

    /* JADX INFO: renamed from: vf */
    public static String f32194vf = "request_finish";

    /* JADX INFO: renamed from: w */
    public static String f32195w = "7z_unzip_start";

    /* JADX INFO: renamed from: y */
    public static String f32196y = "load_start";

    /* JADX INFO: renamed from: z */
    public static String f32197z = "e_create_ac_failed";

    /* JADX INFO: renamed from: ju */
    public final List<InterfaceC7580vf> f32198ju = new ArrayList();

    /* JADX INFO: renamed from: com.byazt.dxk.a$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 935, 108})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public static int f32199a = 2;

        /* JADX INFO: renamed from: c */
        public static int f32200c = 32000;

        /* JADX INFO: renamed from: cp */
        public static int f32201cp = 32002;

        /* JADX INFO: renamed from: cz */
        public static int f32202cz = 22999;

        /* JADX INFO: renamed from: dt */
        public static int f32203dt = -2;

        /* JADX INFO: renamed from: e */
        public static int f32204e = 32004;

        /* JADX INFO: renamed from: fo */
        public static int f32205fo = 20000;

        /* JADX INFO: renamed from: g */
        public static int f32206g = 12004;

        /* JADX INFO: renamed from: gn */
        public static int f32207gn = 40000;

        /* JADX INFO: renamed from: h */
        public static int f32208h = 22000;

        /* JADX INFO: renamed from: i */
        public static int f32209i = 12000;

        /* JADX INFO: renamed from: jq */
        public static int f32210jq = 30000;

        /* JADX INFO: renamed from: ju */
        public static int f32211ju = 21002;

        /* JADX INFO: renamed from: l */
        public static int f32212l = 21001;

        /* JADX INFO: renamed from: lg */
        public static int f32213lg = 22001;

        /* JADX INFO: renamed from: mg */
        public static int f32214mg = 32999;

        /* JADX INFO: renamed from: mj */
        public static int f32215mj = 12002;

        /* JADX INFO: renamed from: n */
        public static int f32216n = 41000;

        /* JADX INFO: renamed from: ot */
        public static int f32217ot = 32001;

        /* JADX INFO: renamed from: p */
        public static int f32218p = 32003;

        /* JADX INFO: renamed from: pw */
        public static int f32219pw = 32005;

        /* JADX INFO: renamed from: qa */
        public static int f32220qa = 22002;

        /* JADX INFO: renamed from: r */
        public static int f32221r = 42000;

        /* JADX INFO: renamed from: s */
        public static int f32222s = 50000;

        /* JADX INFO: renamed from: t */
        public static int f32223t = -1;

        /* JADX INFO: renamed from: td */
        public static int f32224td = 32007;

        /* JADX INFO: renamed from: tn */
        public static int f32225tn = 31000;

        /* JADX INFO: renamed from: vf */
        public static int f32226vf = 1;

        /* JADX INFO: renamed from: w */
        public static int f32227w = 12001;

        /* JADX INFO: renamed from: ww */
        public static int f32228ww = 32006;

        /* JADX INFO: renamed from: xj */
        public static int f32229xj = 50004;

        /* JADX INFO: renamed from: y */
        public static int f32230y = 12003;

        /* JADX INFO: renamed from: yz */
        public static int f32231yz = 32008;

        /* JADX INFO: renamed from: z */
        public static int f32232z = 21000;
    }

    /* JADX INFO: renamed from: vf */
    public static C7579a m32427vf() {
        if (f32191l == null) {
            synchronized (C7579a.class) {
                f32191l = new C7579a();
            }
        }
        return f32191l;
    }

    private C7579a() {
    }

    /* JADX INFO: renamed from: vf */
    public void m32428vf(@NonNull InterfaceC7580vf interfaceC7580vf) {
        synchronized (this.f32198ju) {
            this.f32198ju.add(interfaceC7580vf);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m32429vf(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        synchronized (this.f32198ju) {
            try {
                Iterator<InterfaceC7580vf> it = this.f32198ju.iterator();
                while (it.hasNext()) {
                    try {
                        it.next().mo32430vf(str, jSONObject, jSONObject2, jSONObject3);
                    } catch (Throwable th) {
                        C7565w.m32366vf(th);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
