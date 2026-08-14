package com.p1574uc.webview.internal.setup.component;

import android.content.Context;
import com.p1574uc.webview.base.EnvInfo;
import com.p1574uc.webview.base.KeyIdMap;
import com.p1574uc.webview.base.p1576io.PathUtils;
import java.io.File;

/* JADX INFO: renamed from: com.uc.webview.internal.setup.component.p */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
final class C23786p {

    /* JADX INFO: renamed from: a */
    final String f74527a;

    /* JADX INFO: renamed from: b */
    final int f74528b;

    /* JADX INFO: renamed from: c */
    final boolean f74529c;

    /* JADX INFO: renamed from: d */
    final int f74530d;

    /* JADX INFO: renamed from: e */
    final int f74531e;

    /* JADX INFO: renamed from: f */
    final String f74532f;

    /* JADX INFO: renamed from: g */
    final String f74533g;

    /* JADX INFO: renamed from: h */
    final int f74534h;

    /* JADX INFO: renamed from: i */
    final File f74535i;

    /* JADX INFO: renamed from: j */
    final String[] f74536j;

    public C23786p(String str, int i) {
        this(str, i, true, 0, str, "", null);
    }

    public C23786p(String str, int i, int i2, String str2, String str3) {
        this(str, i, true, i2, str2, str3, null);
    }

    public C23786p(String str, int i, boolean z, int i2, String str2, String str3, String[] strArr) {
        this.f74527a = str;
        this.f74528b = i;
        this.f74529c = z;
        this.f74530d = 0;
        this.f74531e = i2;
        Context context = EnvInfo.getContext();
        this.f74534h = KeyIdMap.getId(str + "Dir");
        this.f74535i = new File(PathUtils.m81614g(context), str);
        this.f74536j = strArr;
        if (i2 == 1) {
            String strM82058a = C23795y.m82058a(str2, str);
            this.f74532f = strM82058a;
            this.f74533g = (str3 + "/" + strM82058a).toLowerCase();
            return;
        }
        this.f74532f = "";
        this.f74533g = "";
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f74527a);
        sb.append("/");
        sb.append(this.f74528b);
        if (this.f74531e == 1) {
            str = "/" + this.f74532f;
        } else {
            str = "";
        }
        sb.append(str);
        return sb.toString();
    }
}
