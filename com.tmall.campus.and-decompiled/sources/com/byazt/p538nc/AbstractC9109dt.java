package com.byazt.p538nc;

import android.text.TextUtils;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: renamed from: com.byazt.nc.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 258, 71})
public abstract class AbstractC9109dt {

    /* JADX INFO: renamed from: a */
    public String f40387a;

    /* JADX INFO: renamed from: dt */
    public String f40388dt;

    /* JADX INFO: renamed from: i */
    public int f40389i;

    /* JADX INFO: renamed from: t */
    public String f40390t;

    /* JADX INFO: renamed from: vf */
    public String f40391vf;

    /* JADX INFO: renamed from: w */
    public boolean f40392w;

    /* JADX INFO: renamed from: vf */
    public boolean m42746vf() {
        return this.f40392w;
    }

    /* JADX INFO: renamed from: a */
    public String m42741a() {
        return this.f40391vf;
    }

    /* JADX INFO: renamed from: t */
    public String m42745t() {
        return this.f40387a;
    }

    /* JADX INFO: renamed from: dt */
    public String m42742dt() {
        if (TextUtils.isEmpty(this.f40387a)) {
            return this.f40391vf;
        }
        return this.f40391vf + "_" + this.f40387a;
    }

    /* JADX INFO: renamed from: i */
    public String m42743i() {
        return this.f40390t;
    }

    /* JADX INFO: renamed from: w */
    public String m42747w() {
        return this.f40388dt;
    }

    /* JADX INFO: renamed from: mj */
    public int m42744mj() {
        return this.f40389i;
    }

    public AbstractC9109dt(String str, String str2, String str3, String str4, int i) {
        this.f40391vf = str;
        this.f40390t = str3;
        this.f40389i = i;
        this.f40387a = str2;
        this.f40392w = !TextUtils.isEmpty(str2);
        this.f40388dt = str4;
    }

    /* JADX INFO: renamed from: y */
    public boolean mo42748y() {
        return this.f40389i == 1;
    }

    public String toString() {
        return "BaseIntervalBean{waterfallId='" + this.f40391vf + DinamicTokenizer.TokenSQ + ", showRulesVersion='" + this.f40390t + DinamicTokenizer.TokenSQ + ", timingMode=" + this.f40389i + DinamicTokenizer.TokenRBR;
    }
}
