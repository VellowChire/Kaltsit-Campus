package com.p1574uc.webview.internal.setup.component;

import android.text.TextUtils;
import com.p1574uc.webview.base.EnvInfo;
import com.p1574uc.webview.internal.setup.component.C23781k;
import java.io.File;
import java.net.URL;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.uc.webview.internal.setup.component.f */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public class C23776f {

    /* JADX INFO: renamed from: k */
    static final /* synthetic */ boolean f74431k = true;

    /* JADX INFO: renamed from: a */
    Object f74432a;

    /* JADX INFO: renamed from: b */
    File f74433b;

    /* JADX INFO: renamed from: c */
    File f74434c;

    /* JADX INFO: renamed from: d */
    String f74435d;

    /* JADX INFO: renamed from: e */
    String f74436e;

    /* JADX INFO: renamed from: f */
    String f74437f;

    /* JADX INFO: renamed from: g */
    String f74438g;

    /* JADX INFO: renamed from: h */
    String f74439h;

    /* JADX INFO: renamed from: i */
    public String f74440i;

    /* JADX INFO: renamed from: j */
    public String f74441j;

    /* JADX INFO: renamed from: l */
    private String f74442l;

    /* JADX INFO: renamed from: m */
    private String f74443m;

    /* JADX INFO: renamed from: a */
    public static C23776f m81907a(C23786p c23786p, C23781k.f fVar) {
        if (!f74431k && (fVar == null || TextUtils.isEmpty(fVar.f74502a))) {
            throw new AssertionError();
        }
        File file = new File(fVar.f74502a);
        C23776f c23776f = new C23776f(c23786p, !TextUtils.isEmpty(fVar.f74503b) ? fVar.f74503b : file.getName(), fVar.f74504c);
        c23776f.f74434c = file;
        return c23776f;
    }

    public C23776f(C23786p c23786p, String str) {
        this(c23786p, str, null);
    }

    private C23776f(C23786p c23786p, String str, String str2) {
        m81909a(c23786p, str, str2);
    }

    public C23776f(String str) {
        m81909a(null, str, null);
    }

    /* JADX INFO: renamed from: a */
    public final String m81911a() {
        return TextUtils.isEmpty(this.f74443m) ? this.f74441j : this.f74443m;
    }

    /* JADX INFO: renamed from: b */
    public final String m81913b() {
        return TextUtils.isEmpty(this.f74442l) ? this.f74438g : this.f74442l;
    }

    /* JADX INFO: renamed from: e */
    private void m81910e() {
        this.f74436e = "";
        this.f74440i = "";
        this.f74441j = "";
        this.f74437f = "";
        this.f74438g = "";
        this.f74439h = "";
        this.f74443m = "";
    }

    public boolean equals(Object obj) {
        File file;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C23776f)) {
            return false;
        }
        C23776f c23776f = (C23776f) obj;
        return this.f74436e.equals(c23776f.f74436e) && this.f74440i.equals(c23776f.f74440i) && this.f74441j.equals(c23776f.f74441j) && (TextUtils.isEmpty(c23776f.f74437f) || c23776f.f74437f.equals(this.f74437f)) && ((TextUtils.isEmpty(c23776f.f74438g) || c23776f.f74438g.equals(this.f74438g)) && ((TextUtils.isEmpty(c23776f.m81913b()) || c23776f.m81913b().equals(m81913b())) && ((file = c23776f.f74434c) == null || file.equals(this.f74434c))));
    }

    /* JADX INFO: renamed from: a */
    public final void m81912a(C23776f c23776f) {
        this.f74435d = c23776f.f74435d;
        this.f74440i = c23776f.f74440i;
        this.f74441j = c23776f.f74441j;
        if (!TextUtils.isEmpty(c23776f.f74437f)) {
            this.f74437f = c23776f.f74437f;
        }
        if (!TextUtils.isEmpty(c23776f.f74438g)) {
            this.f74438g = c23776f.f74438g;
        }
        if (!TextUtils.isEmpty(c23776f.f74442l)) {
            this.f74442l = c23776f.f74442l;
        }
        if (!TextUtils.isEmpty(c23776f.f74443m)) {
            this.f74443m = c23776f.f74443m;
        }
        File file = c23776f.f74434c;
        if (file != null) {
            this.f74434c = file;
        }
    }

    /* JADX INFO: renamed from: c */
    public final String m81914c() {
        return this.f74440i + "." + m81911a();
    }

    /* JADX INFO: renamed from: d */
    public final String m81915d() {
        return this.f74440i + "." + this.f74441j;
    }

    public String toString() {
        String str;
        String str2;
        if (!C23774d.f74412a) {
            String str3 = this.f74435d;
            if (!TextUtils.isEmpty(this.f74443m) && !this.f74443m.equals(this.f74441j)) {
                str3 = str3 + "(rseq: " + this.f74443m + ")";
            }
            if (this.f74434c == null) {
                return str3;
            }
            return str3 + "↓";
        }
        Object[] objArr = new Object[8];
        objArr[0] = this.f74436e;
        objArr[1] = this.f74440i;
        objArr[2] = this.f74441j;
        String string = "";
        if (TextUtils.isEmpty(this.f74443m)) {
            str = "";
        } else {
            str = "(" + this.f74443m + ")";
        }
        objArr[3] = str;
        objArr[4] = this.f74437f;
        objArr[5] = this.f74438g;
        if (TextUtils.isEmpty(this.f74442l) || this.f74442l.equals(this.f74438g)) {
            str2 = "";
        } else {
            str2 = SymbolExpUtil.SYMBOL_COMMA + this.f74442l;
        }
        objArr[6] = str2;
        if (this.f74434c != null) {
            StringBuilder sb = new StringBuilder(SymbolExpUtil.SYMBOL_COMMA);
            sb.append(this.f74434c);
            if (this.f74434c.isFile()) {
                string = "(" + this.f74434c.length() + ")";
            }
            sb.append(string);
            string = sb.toString();
        }
        objArr[7] = string;
        return String.format("%s[%s.%s%s-%s.%s%s%s]", objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x008a A[PHI: r11
  0x008a: PHI (r11v7 boolean) = (r11v5 boolean), (r11v24 boolean) binds: [B:11:0x003e, B:25:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00fb A[PHI: r11
  0x00fb: PHI (r11v6 boolean) = (r11v5 boolean), (r11v7 boolean), (r11v7 boolean), (r11v24 boolean) binds: [B:9:0x002d, B:27:0x0093, B:29:0x009d, B:25:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m81909a(C23786p c23786p, String str, String str2) {
        m81910e();
        this.f74443m = str2;
        if (str.contains("//")) {
            try {
                this.f74435d = new File(new URL(str).getPath()).getName();
            } catch (Throwable unused) {
                return;
            }
        } else {
            this.f74435d = str;
        }
        boolean z = !TextUtils.isEmpty(this.f74435d);
        if (z) {
            String[] strArrSplit = this.f74435d.split("-");
            if (strArrSplit.length >= 3) {
                this.f74436e = strArrSplit[0];
                if (strArrSplit.length == 3) {
                    this.f74440i = strArrSplit[1];
                    this.f74441j = strArrSplit[2];
                } else if (strArrSplit.length == 5) {
                    String str3 = strArrSplit[3];
                    this.f74439h = str3;
                    if (str3.length() != 8 || this.f74439h.contains(".")) {
                        this.f74437f = strArrSplit[1];
                        this.f74438g = strArrSplit[2];
                        this.f74440i = strArrSplit[3];
                        this.f74441j = strArrSplit[4];
                        this.f74439h = "";
                    } else {
                        this.f74440i = strArrSplit[1];
                        this.f74441j = strArrSplit[2];
                    }
                } else {
                    z = false;
                }
                if (!z) {
                    String[] strArrSplit2 = this.f74435d.split("_");
                    if (strArrSplit2.length == 5 && this.f74435d.endsWith(".pars")) {
                        this.f74436e = strArrSplit2[0];
                        String str4 = strArrSplit2[1];
                        this.f74440i = str4;
                        if (str4.startsWith("V")) {
                            this.f74440i = this.f74440i.substring(1);
                        }
                        this.f74441j = strArrSplit2[3];
                        String str5 = strArrSplit2[4];
                        this.f74438g = str5;
                        if (str5.startsWith("Build")) {
                            String str6 = this.f74438g;
                            String strSubstring = str6.substring(5, str6.length() - 5);
                            this.f74438g = strSubstring;
                            this.f74442l = strSubstring;
                            if (this.f74436e.equals(C23784n.m81995e(109)) || this.f74436e.equals(C23784n.m81995e(108))) {
                                this.f74438g = this.f74441j;
                            }
                        }
                        this.f74437f = "";
                        this.f74439h = "";
                    } else if (!z) {
                        return;
                    }
                }
            }
        }
        m81908a(c23786p);
    }

    /* JADX INFO: renamed from: a */
    private void m81908a(C23786p c23786p) {
        String str;
        if (c23786p == null) {
            return;
        }
        if (TextUtils.isEmpty(this.f74440i)) {
            if (TextUtils.isEmpty(this.f74435d)) {
                str = "unknown";
            } else {
                str = "c" + this.f74435d.hashCode();
            }
        } else {
            str = this.f74440i + "." + this.f74441j;
        }
        this.f74433b = new File(c23786p.f74535i, (EnvInfo.is64Bit() ? "arm64" : "arm32") + "/" + str);
    }
}
