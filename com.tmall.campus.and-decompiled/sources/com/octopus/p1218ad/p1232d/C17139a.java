package com.octopus.p1218ad.p1232d;

import android.content.Context;
import android.os.Handler;
import com.octopus.p1218ad.internal.utilities.ViewUtil;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;

/* JADX INFO: renamed from: com.octopus.ad.d.a */
/* JADX INFO: compiled from: ATUtil.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17139a {

    /* JADX INFO: renamed from: a */
    public int f62993a = 0;

    /* JADX INFO: renamed from: b */
    public int f62994b = 0;

    /* JADX INFO: renamed from: a */
    public void m74315a(Context context, final double d, final double d2, int i) {
        if (context == null) {
            return;
        }
        try {
            this.f62993a = ViewUtil.getScreenWidth(context);
            this.f62994b = ViewUtil.getScreenHeight(context);
            new Handler().postDelayed(new Runnable() { // from class: com.octopus.ad.d.a.1
                @Override // java.lang.Runnable
                public void run() {
                    C17139a c17139a = C17139a.this;
                    int i2 = (int) (((double) c17139a.f62993a) * d);
                    try {
                        new ProcessBuilder("input", "tap", "" + i2, "" + ((int) (((double) c17139a.f62994b) * d2))).start();
                    } catch (Exception e) {
                        C17177f.m74450a("OctopusAd", "An Exception Caught", e);
                    }
                }
            }, i);
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
        }
    }
}
