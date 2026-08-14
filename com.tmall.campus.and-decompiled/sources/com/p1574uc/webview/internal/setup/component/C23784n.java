package com.p1574uc.webview.internal.setup.component;

import android.text.TextUtils;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.p1574uc.webview.base.GlobalSettings;
import com.p1574uc.webview.internal.setup.C23813q;
import com.p1574uc.webview.internal.setup.component.C23774d;
import com.p1574uc.webview.internal.setup.component.C23781k;
import com.p1574uc.webview.internal.setup.component.InterfaceC23777g;
import java.io.File;
import java.util.List;

/* JADX INFO: renamed from: com.uc.webview.internal.setup.component.n */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
class C23784n {

    /* JADX INFO: renamed from: e */
    static final /* synthetic */ boolean f74508e = true;

    /* JADX INFO: renamed from: a */
    final C23786p f74509a;

    /* JADX INFO: renamed from: b */
    final boolean f74510b;

    /* JADX INFO: renamed from: c */
    final boolean f74511c;

    /* JADX INFO: renamed from: d */
    C23776f f74512d;

    /* JADX INFO: renamed from: a */
    public static int m81987a(int i) {
        return 110;
    }

    /* JADX INFO: renamed from: b */
    public static int m81990b(int i) {
        return i == 110 ? 101 : 102;
    }

    /* JADX INFO: renamed from: c */
    public static int m81992c(int i) {
        return i == 110 ? 109 : 108;
    }

    /* JADX INFO: renamed from: b */
    public static int[] m81991b() {
        return new int[]{1, 2};
    }

    /* JADX INFO: renamed from: c */
    public static int[] m81993c() {
        return new int[]{3, 4};
    }

    /* JADX INFO: renamed from: g */
    private static boolean m81997g(int i) {
        if (m81994d(i)) {
            return true;
        }
        int[] iArr = {3, 4};
        for (int i2 = 0; i2 < 2; i2++) {
            if (iArr[i2] == i) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static String m81995e(int i) {
        String str;
        if (m81997g(i)) {
            return C23787q.f74537a[i].f74532f;
        }
        if (i == 101) {
            str = "U4Patch${ARCH}1";
        } else if (i == 102) {
            str = "U4Patch${ARCH}3";
        } else if (i == 108) {
            str = "U4Patch${ARCH}2";
        } else if (i == 109) {
            str = "U4Patch${ARCH}0";
        } else {
            str = "Unknown";
        }
        return C23795y.m82058a(str, "");
    }

    private C23784n(C23786p c23786p, boolean z, boolean z2) {
        this.f74509a = c23786p;
        this.f74510b = z;
        this.f74511c = z2;
    }

    public C23784n(C23786p c23786p, C23776f c23776f, boolean z, boolean z2) {
        this(c23786p, z, z2);
        this.f74512d = c23776f;
    }

    public String toString() {
        if (C23774d.f74412a) {
            if (this.f74512d == null) {
                return this.f74509a.f74527a;
            }
            return this.f74509a.f74527a + ": {ver: " + this.f74512d.m81914c() + ", fname: " + this.f74512d.f74435d + ", fpath: " + this.f74512d.f74434c + C3781i.f5608d;
        }
        if (this.f74512d == null) {
            return this.f74509a.f74527a;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.f74509a.f74527a);
        sb.append("(");
        sb.append(this.f74512d.m81914c());
        sb.append(")");
        sb.append(this.f74512d.f74434c != null ? "↓" : "");
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public final int m81999a(String str, C23776f c23776f, InterfaceC23777g.a aVar) {
        int i;
        C23781k.f fVarM81958b;
        if (!f74508e && !this.f74509a.f74532f.equals(c23776f.f74436e)) {
            throw new AssertionError("want " + this.f74509a.f74532f + ", got: " + c23776f.f74436e);
        }
        C23776f c23776f2 = this.f74512d;
        if (c23776f2 == null || !c23776f2.equals(c23776f)) {
            C23776f c23776f3 = this.f74512d;
            if (c23776f3 == null) {
                this.f74512d = c23776f;
                i = 1;
            } else {
                C23778h.m81927b(str, "FileInfo changed: %s <- %s", c23776f, c23776f3);
                this.f74512d.m81912a(c23776f);
                i = 2;
            }
        } else {
            i = 0;
        }
        File file = this.f74512d.f74434c;
        if ((file != null && file.exists()) || (fVarM81958b = C23781k.m81958b(this.f74509a.f74533g)) == null || TextUtils.isEmpty(fVarM81958b.f74502a) || m81998a(fVarM81958b) == -9) {
            return i;
        }
        if (aVar != null) {
            aVar.mo81871a(-5, new C23774d.f(this.f74509a, c23776f));
        }
        return -1;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m82003e() {
        C23776f c23776f = this.f74512d;
        return (c23776f == null || c23776f.f74434c == null) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public final int m81998a(C23781k.f fVar) {
        if (!f74508e && this.f74512d.f74434c != null) {
            throw new AssertionError("fpath: " + this.f74512d.f74434c);
        }
        if (fVar == null || TextUtils.isEmpty(fVar.f74502a)) {
            return -6;
        }
        if (!new File(fVar.f74502a).exists()) {
            return -401;
        }
        C23776f c23776fM81907a = C23776f.m81907a(this.f74509a, fVar);
        if (!this.f74512d.m81915d().equals(c23776fM81907a.m81915d())) {
            return -251;
        }
        this.f74512d.m81912a(c23776fM81907a);
        if (this.f74509a.f74534h == -1) {
            return -9;
        }
        String absolutePath = this.f74512d.f74434c.getAbsolutePath();
        if (GlobalSettings.get(this.f74509a.f74534h, "").equals(absolutePath)) {
            return -9;
        }
        GlobalSettings.set(this.f74509a.f74534h, absolutePath);
        return -9;
    }

    /* JADX INFO: renamed from: a */
    private static void m81989a(C23784n c23784n) {
        File file;
        C23776f c23776f = c23784n.f74512d;
        if (c23776f == null || (file = c23776f.f74434c) == null) {
            return;
        }
        try {
            c23776f.f74434c = null;
            file.delete();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m82000a(String str) {
        if (this.f74509a.f74528b == 100) {
            return;
        }
        C23776f c23776f = this.f74512d;
        if (c23776f != null && c23776f.f74434c != null) {
            C23778h.m81927b(str, "删除文件 %s", this);
        }
        C23786p c23786p = this.f74509a;
        if (c23786p.f74528b == 99) {
            m81989a(this);
            return;
        }
        C23781k.m81955a(str, c23786p);
        C23776f c23776f2 = this.f74512d;
        if (c23776f2 != null) {
            c23776f2.f74434c = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m82001b(String str) {
        if (this.f74509a.f74528b == 100) {
            return;
        }
        if (this.f74512d != null) {
            C23778h.m81927b(str, "删除文件及信息 %s", this);
        }
        C23786p c23786p = this.f74509a;
        if (c23786p.f74528b == 99) {
            m81989a(this);
        } else {
            C23781k.m81959b(str, c23786p);
        }
        this.f74512d = null;
    }

    /* JADX INFO: renamed from: a */
    public static List<String> m81988a(List<String> list) {
        int[][] iArr = {new int[]{1, 2}, new int[]{3, 4}, new int[]{101, 109}, null};
        for (int i = 0; i < 4; i++) {
            int[] iArr2 = iArr[i];
            if (iArr2 != null) {
                for (int i2 : iArr2) {
                    list.add(m81995e(i2));
                }
            }
        }
        return list;
    }

    /* JADX INFO: renamed from: a */
    public static int m81986a() {
        return m81987a(C23813q.a.f74802a);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m81994d(int i) {
        int[] iArr = {1, 2};
        for (int i2 = 0; i2 < 2; i2++) {
            if (iArr[i2] == i) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public static C23784n m81996f(int i) {
        String str;
        C23786p c23786p;
        if (m81997g(i)) {
            c23786p = C23787q.f74537a[i];
        } else if (i == 100) {
            c23786p = new C23786p("U4Lite", i);
        } else {
            String str2 = C23787q.f74537a[1].f74533g;
            String strSubstring = str2.substring(0, str2.lastIndexOf(47));
            if (i == 101) {
                str = "U4PatchOnBase";
            } else if (i == 102) {
                str = "U4Patch1OnBase";
            } else if (i == 108) {
                str = "U4Patch1OnLite";
            } else if (i == 109) {
                str = "U4PatchOnLite";
            } else {
                str = "U4Unknown";
            }
            c23786p = new C23786p(str, i, 1, m81995e(i), strSubstring);
        }
        if (m81997g(i)) {
            return new C23784n(c23786p, null, false, true);
        }
        if (i == 100) {
            C23776f c23776f = new C23776f(c23786p, "U4Lite-" + C23773c.f74398b + "-" + C23773c.f74399c);
            File fileMo82029a = C23813q.c.f74804a.mo82029a();
            c23776f.f74434c = fileMo82029a;
            if (f74508e || fileMo82029a != null) {
                return new C23784n(c23786p, c23776f, true, true);
            }
            throw new AssertionError();
        }
        return new C23784n(c23786p, false, false);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m82002d() {
        int[] iArr = {1, 2};
        for (int i = 0; i < 2; i++) {
            if (this.f74509a.f74528b == iArr[i]) {
                return true;
            }
        }
        return false;
    }
}
