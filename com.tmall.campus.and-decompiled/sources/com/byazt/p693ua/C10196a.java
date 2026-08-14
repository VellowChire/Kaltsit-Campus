package com.byazt.p693ua;

import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: renamed from: com.byazt.ua.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 949, 63})
public class C10196a {

    /* JADX INFO: renamed from: a */
    public String f46125a;

    /* JADX INFO: renamed from: dt */
    public String f46126dt;

    /* JADX INFO: renamed from: i */
    public long f46127i;

    /* JADX INFO: renamed from: t */
    public String f46128t;

    /* JADX INFO: renamed from: vf */
    public String f46129vf;

    /* JADX INFO: renamed from: vf */
    public void m49817vf(String str) {
        this.f46129vf = str;
    }

    /* JADX INFO: renamed from: a */
    public void m49812a(String str) {
        this.f46125a = str;
    }

    /* JADX INFO: renamed from: t */
    public void m49814t(String str) {
        this.f46128t = str;
    }

    /* JADX INFO: renamed from: vf */
    public String m49815vf() {
        return this.f46126dt;
    }

    /* JADX INFO: renamed from: dt */
    public void m49813dt(String str) {
        this.f46126dt = str;
    }

    /* JADX INFO: renamed from: vf */
    public void m49816vf(long j) {
        this.f46127i = j;
    }

    public String toString() {
        return "MediationBehaviorDbData{primeRit='" + this.f46129vf + DinamicTokenizer.TokenSQ + ", adnRit='" + this.f46125a + DinamicTokenizer.TokenSQ + ", adnName='" + this.f46128t + DinamicTokenizer.TokenSQ + ", adAction='" + this.f46126dt + DinamicTokenizer.TokenSQ + ", timeStamp=" + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(this.f46127i)) + DinamicTokenizer.TokenRBR;
    }
}
