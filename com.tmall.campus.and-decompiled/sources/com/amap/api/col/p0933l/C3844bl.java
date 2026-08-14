package com.amap.api.col.p0933l;

import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;

/* JADX INFO: renamed from: com.amap.api.col.3l.bl */
/* JADX INFO: compiled from: DTInfo.java */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC3998hf(m4882a = "update_item")
public class C3844bl {

    /* JADX INFO: renamed from: h */
    @InterfaceC3999hg(m4884a = "localPath", m4885b = 6)
    public String f6065h;

    /* JADX INFO: renamed from: j */
    @InterfaceC3999hg(m4884a = "mCompleteCode", m4885b = 2)
    public int f6067j;

    /* JADX INFO: renamed from: l */
    @InterfaceC3999hg(m4884a = "mState", m4885b = 2)
    public int f6069l;

    /* JADX INFO: renamed from: a */
    @InterfaceC3999hg(m4884a = "title", m4885b = 6)
    public String f6058a = null;

    /* JADX INFO: renamed from: b */
    @InterfaceC3999hg(m4884a = "url", m4885b = 6)
    public String f6059b = null;

    /* JADX INFO: renamed from: c */
    @InterfaceC3999hg(m4884a = "mAdcode", m4885b = 6)
    public String f6060c = null;

    /* JADX INFO: renamed from: d */
    @InterfaceC3999hg(m4884a = "fileName", m4885b = 6)
    public String f6061d = null;

    /* JADX INFO: renamed from: e */
    @InterfaceC3999hg(m4884a = "version", m4885b = 6)
    public String f6062e = "";

    /* JADX INFO: renamed from: f */
    @InterfaceC3999hg(m4884a = "lLocalLength", m4885b = 5)
    public long f6063f = 0;

    /* JADX INFO: renamed from: g */
    @InterfaceC3999hg(m4884a = "lRemoteLength", m4885b = 5)
    public long f6064g = 0;

    /* JADX INFO: renamed from: i */
    @InterfaceC3999hg(m4884a = "isProvince", m4885b = 2)
    public int f6066i = 0;

    /* JADX INFO: renamed from: k */
    @InterfaceC3999hg(m4884a = "mCityCode", m4885b = 6)
    public String f6068k = "";

    /* JADX INFO: renamed from: m */
    @InterfaceC3999hg(m4884a = "mPinyin", m4885b = 6)
    public String f6070m = "";

    /* JADX INFO: renamed from: c */
    public final String m3548c() {
        return this.f6058a;
    }

    /* JADX INFO: renamed from: d */
    public final String m3550d() {
        return this.f6062e;
    }

    /* JADX INFO: renamed from: e */
    public final String m3552e() {
        return this.f6060c;
    }

    /* JADX INFO: renamed from: c */
    public final void m3549c(String str) {
        this.f6060c = str;
    }

    /* JADX INFO: renamed from: f */
    public final String m3553f() {
        return this.f6059b;
    }

    /* JADX INFO: renamed from: g */
    public final int m3554g() {
        return this.f6067j;
    }

    /* JADX INFO: renamed from: d */
    public final void m3551d(String str) {
        this.f6068k = str;
    }

    /* JADX INFO: renamed from: h */
    public final String m3555h() {
        return this.f6070m;
    }

    /* JADX INFO: renamed from: e */
    public static String m3546e(String str) {
        return "mAdcode='" + str + DXBindingXConstant.SINGLE_QUOTE;
    }

    /* JADX INFO: renamed from: f */
    public static String m3547f(String str) {
        return "mPinyin='" + str + DXBindingXConstant.SINGLE_QUOTE;
    }
}
