package com.heytap.mcssdk.p837c;

import com.heytap.msp.push.mode.BaseMode;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.heytap.mcssdk.c.a */
/* JADX INFO: loaded from: classes4.dex */
public class C12354a extends BaseMode {

    /* JADX INFO: renamed from: b */
    public String f52596b;

    /* JADX INFO: renamed from: c */
    public String f52597c;

    /* JADX INFO: renamed from: d */
    public String f52598d;

    /* JADX INFO: renamed from: e */
    public String f52599e;

    /* JADX INFO: renamed from: f */
    public int f52600f;

    /* JADX INFO: renamed from: g */
    public String f52601g;

    /* JADX INFO: renamed from: h */
    public int f52602h = -2;

    /* JADX INFO: renamed from: i */
    public String f52603i;

    /* JADX INFO: renamed from: a */
    public static <T> String m55933a(List<T> list) {
        StringBuilder sb = new StringBuilder();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            sb.append("&");
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public void m55934a(int i) {
        this.f52600f = i;
    }

    /* JADX INFO: renamed from: a */
    public void m55935a(String str) {
        this.f52596b = str;
    }

    /* JADX INFO: renamed from: b */
    public void m55936b(int i) {
        this.f52602h = i;
    }

    /* JADX INFO: renamed from: b */
    public void m55937b(String str) {
        this.f52597c = str;
    }

    /* JADX INFO: renamed from: e */
    public int m55938e() {
        return this.f52600f;
    }

    /* JADX INFO: renamed from: e */
    public void m55939e(String str) {
        this.f52601g = str;
    }

    /* JADX INFO: renamed from: f */
    public String m55940f() {
        return this.f52601g;
    }

    /* JADX INFO: renamed from: f */
    public void m55941f(String str) {
        this.f52603i = str;
    }

    /* JADX INFO: renamed from: g */
    public int m55942g() {
        return this.f52602h;
    }

    @Override // com.heytap.msp.push.mode.BaseMode
    public int getType() {
        return 4105;
    }

    public String toString() {
        return "CallBackResult{, mRegisterID='" + this.f52598d + DinamicTokenizer.TokenSQ + ", mSdkVersion='" + this.f52599e + DinamicTokenizer.TokenSQ + ", mCommand=" + this.f52600f + DinamicTokenizer.TokenSQ + ", mContent='" + this.f52601g + DinamicTokenizer.TokenSQ + ", mAppPackage=" + this.f52603i + DinamicTokenizer.TokenSQ + ", mResponseCode=" + this.f52602h + DinamicTokenizer.TokenRBR;
    }
}
