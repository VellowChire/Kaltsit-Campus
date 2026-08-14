package com.ubix.ssp.p1504ad.p1509e.p1510n.p1511g;

import android.text.TextUtils;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.n.g.b */
/* JADX INFO: loaded from: classes7.dex */
public class C23189b implements Serializable {

    /* JADX INFO: renamed from: a */
    private String f72235a;

    /* JADX INFO: renamed from: b */
    private String f72236b;

    /* JADX INFO: renamed from: c */
    private String f72237c;

    /* JADX INFO: renamed from: d */
    private long f72238d;

    /* JADX INFO: renamed from: e */
    private long f72239e;

    /* JADX INFO: renamed from: f */
    private int f72240f = 42;

    /* JADX INFO: renamed from: g */
    private String f72241g = "";

    /* JADX INFO: renamed from: a */
    private static String m79306a(int i) {
        switch (i) {
            case 42:
                return " wait ";
            case 43:
                return " prepare ";
            case 44:
                return " loading ";
            case 45:
                return " pause ";
            case 46:
                return " complete ";
            case 47:
                return " fail ";
            default:
                return "  错误的未知状态 ";
        }
    }

    /* JADX INFO: renamed from: a */
    public long m79307a() {
        return this.f72239e;
    }

    /* JADX INFO: renamed from: a */
    public void m79308a(long j) {
        this.f72239e = j;
    }

    /* JADX INFO: renamed from: a */
    public void m79309a(String str) {
        this.f72236b = str;
    }

    /* JADX INFO: renamed from: b */
    public int m79310b() {
        return this.f72240f;
    }

    /* JADX INFO: renamed from: b */
    public void m79311b(int i) {
        this.f72240f = i;
    }

    /* JADX INFO: renamed from: b */
    public void m79312b(long j) {
        this.f72238d = j;
    }

    /* JADX INFO: renamed from: b */
    public void m79313b(String str) {
        this.f72241g = str;
    }

    /* JADX INFO: renamed from: c */
    public String m79314c() {
        return this.f72236b;
    }

    /* JADX INFO: renamed from: c */
    public void m79315c(String str) {
        this.f72237c = str;
    }

    /* JADX INFO: renamed from: d */
    public String m79316d() {
        if (!TextUtils.isEmpty(this.f72241g)) {
            return this.f72241g;
        }
        Matcher matcher = Pattern.compile("([^/]+)\\.apk").matcher(this.f72236b);
        if (matcher.find()) {
            this.f72241g = matcher.group();
        }
        return TextUtils.isEmpty(this.f72241g) ? "" : this.f72241g;
    }

    /* JADX INFO: renamed from: d */
    public void m79317d(String str) {
        this.f72235a = str;
    }

    /* JADX INFO: renamed from: e */
    public String m79318e() {
        return this.f72237c;
    }

    /* JADX INFO: renamed from: f */
    public String m79319f() {
        return this.f72235a;
    }

    /* JADX INFO: renamed from: g */
    public long m79320g() {
        return this.f72238d;
    }

    public String toString() {
        return "FileInfo{id='" + this.f72235a + DinamicTokenizer.TokenSQ + ", downloadUrl='" + this.f72236b + DinamicTokenizer.TokenSQ + ", filePath='" + this.f72237c + DinamicTokenizer.TokenSQ + ", size=" + this.f72238d + ", downloadLocation=" + this.f72239e + ", downloadStatus=" + m79306a(this.f72240f) + DinamicTokenizer.TokenRBR;
    }
}
