package com.amap.api.col.p0933l;

import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;

/* JADX INFO: renamed from: com.amap.api.col.3l.bj */
/* JADX INFO: compiled from: DTDownloadInfo.java */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC3998hf(m4882a = "update_item_download_info")
public class C3842bj {

    /* JADX INFO: renamed from: a */
    @InterfaceC3999hg(m4884a = "mAdcode", m4885b = 6)
    public String f6051a;

    /* JADX INFO: renamed from: b */
    @InterfaceC3999hg(m4884a = "fileLength", m4885b = 5)
    public long f6052b;

    /* JADX INFO: renamed from: c */
    @InterfaceC3999hg(m4884a = "splitter", m4885b = 2)
    public int f6053c;

    /* JADX INFO: renamed from: d */
    @InterfaceC3999hg(m4884a = "startPos", m4885b = 5)
    public long f6054d;

    /* JADX INFO: renamed from: e */
    @InterfaceC3999hg(m4884a = "endPos", m4885b = 5)
    public long f6055e;

    public C3842bj() {
        this.f6051a = "";
        this.f6052b = 0L;
        this.f6053c = 0;
        this.f6054d = 0L;
        this.f6055e = 0L;
    }

    public C3842bj(String str, long j, int i, long j2, long j3) {
        this.f6051a = str;
        this.f6052b = j;
        this.f6053c = i;
        this.f6054d = j2;
        this.f6055e = j3;
    }

    /* JADX INFO: renamed from: a */
    public static String m3543a(String str) {
        return "mAdcode='" + str + DXBindingXConstant.SINGLE_QUOTE;
    }
}
