package p007cj.mobile;

import java.io.File;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class _d1 implements Serializable {

    /* JADX INFO: renamed from: _a */
    public String f679_a;

    /* JADX INFO: renamed from: _b */
    public String f680_b;

    /* JADX INFO: renamed from: _e */
    public long f683_e = -1;

    /* JADX INFO: renamed from: _c */
    public File f681_c = null;

    /* JADX INFO: renamed from: _d */
    public String f682_d = "";

    public _d1(String str, String str2) {
        this.f680_b = str;
        this.f679_a = str2;
    }

    /* JADX INFO: renamed from: _a */
    public final File m546_a() {
        return this.f681_c;
    }

    /* JADX INFO: renamed from: _b */
    public final String m547_b() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f680_b);
        File file = this.f681_c;
        sb.append(file == null ? "" : file.getAbsolutePath());
        return sb.toString();
    }

    /* JADX INFO: renamed from: _c */
    public final String m548_c() {
        return this.f680_b;
    }
}
