package com.byazt.p817zn;

import android.content.Context;
import com.byazt.eyk.C7723a;
import com.byazt.p309cr.C7414a;
import com.byazt.p364fe.C7765vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p809zf.C11066vf;
import com.byazt.wft.C10438t;
import java.io.BufferedReader;
import java.io.InputStreamReader;

/* JADX INFO: renamed from: com.byazt.zn.mj */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 104, 120})
public class C11131mj {
    /* JADX INFO: renamed from: vf */
    public static boolean m54436vf() {
        try {
            if (C9420y.m44864qa().m44923oi()) {
                return true;
            }
            Context context = C9390c.getContext();
            if (context.getApplicationInfo() != null) {
                if ((context.getApplicationInfo().flags & 2) != 0) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public static void m54435vf(C7765vf c7765vf) {
        try {
            if (!c7765vf.m34180y() || C8826qa.m41140vf()) {
                return;
            }
            System.currentTimeMillis();
            if (Boolean.parseBoolean(new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop debug.ttcsj.debugmode").getInputStream())).readLine())) {
                C8826qa.m41119a();
                C7723a.m33728vf();
                C11066vf.m53989vf();
                C10438t.m50949a();
                C7414a.m31205vf().openDebugLog(true);
            }
        } catch (Exception unused) {
        }
    }
}
