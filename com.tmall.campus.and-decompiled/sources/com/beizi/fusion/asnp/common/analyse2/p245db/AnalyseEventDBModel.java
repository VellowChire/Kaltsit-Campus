package com.beizi.fusion.asnp.common.analyse2.p245db;

import android.text.TextUtils;
import com.beizi.fusion.AbstractC6389ma;
import com.beizi.fusion.C6215g3;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class AnalyseEventDBModel extends AbstractC6389ma {

    /* JADX INFO: renamed from: e */
    private byte[] f23150e;

    /* JADX INFO: renamed from: a */
    private String f23146a = "";

    /* JADX INFO: renamed from: b */
    private String f23147b = "";

    /* JADX INFO: renamed from: c */
    private String f23148c = "";

    /* JADX INFO: renamed from: d */
    private String f23149d = "";

    /* JADX INFO: renamed from: f */
    private boolean f23151f = false;

    /* JADX INFO: renamed from: a */
    public void m20051a(byte[] bArr) {
        this.f23150e = bArr;
    }

    /* JADX INFO: renamed from: b */
    public void m20053b(String str) {
        this.f23146a = str;
    }

    /* JADX INFO: renamed from: c */
    public String m20054c() {
        return this.f23148c;
    }

    /* JADX INFO: renamed from: d */
    public byte[] m20055d() {
        byte[] bArr = this.f23150e;
        if (bArr != null) {
            return bArr;
        }
        if (TextUtils.isEmpty(this.f23149d)) {
            return null;
        }
        return C6215g3.m21306a(this.f23149d);
    }

    /* JADX INFO: renamed from: e */
    public String m20056e() {
        return this.f23146a;
    }

    /* JADX INFO: renamed from: f */
    public boolean m20057f() {
        return this.f23151f;
    }

    public void setEventTime(String str) {
        this.f23147b = str;
    }

    /* JADX INFO: renamed from: a */
    public void m20049a(String str) {
        this.f23148c = str;
    }

    /* JADX INFO: renamed from: b */
    public void m20052b() {
        byte[] bArr = this.f23150e;
        if (bArr != null) {
            this.f23149d = C6215g3.m21310d(bArr);
            this.f23150e = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m20050a(boolean z) {
        this.f23151f = z;
    }
}
