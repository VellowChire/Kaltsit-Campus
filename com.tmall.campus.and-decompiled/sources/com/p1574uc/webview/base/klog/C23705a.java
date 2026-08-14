package com.p1574uc.webview.base.klog;

import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.anythink.core.common.p115b.C4541e;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: renamed from: com.uc.webview.base.klog.a */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class C23705a {

    /* JADX INFO: renamed from: a */
    public static final int f74115a = Process.myPid();

    /* JADX INFO: renamed from: b */
    public static final String[] f74116b = {"d", "i", "w", C4541e.f11120a};

    /* JADX INFO: renamed from: c */
    public final int f74117c;

    /* JADX INFO: renamed from: d */
    public final int f74118d;

    /* JADX INFO: renamed from: e */
    public final long f74119e;

    /* JADX INFO: renamed from: f */
    public final int f74120f;

    /* JADX INFO: renamed from: g */
    public final String f74121g;

    /* JADX INFO: renamed from: h */
    public final String f74122h;

    /* JADX INFO: renamed from: i */
    public final Throwable f74123i;

    public C23705a(int i, String str, String str2, Throwable th) {
        this(System.currentTimeMillis(), f74115a, Process.myTid(), i, str, str2, th);
    }

    public C23705a(long j, int i, int i2, int i3, String str, String str2, Throwable th) {
        this.f74117c = i;
        this.f74118d = i2;
        this.f74119e = j;
        this.f74120f = i3;
        this.f74121g = TextUtils.isEmpty(str) ? "u4klog" : "u4klog.".concat(String.valueOf(str));
        this.f74122h = str2;
        this.f74123i = th;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(String.valueOf(this.f74119e));
        sb.append(TextNode.PADDING_TEXT);
        sb.append(this.f74117c);
        sb.append(TextNode.PADDING_TEXT);
        sb.append(this.f74118d);
        sb.append(TextNode.PADDING_TEXT);
        int i = this.f74120f;
        if (i >= 0) {
            String[] strArr = f74116b;
            if (i > strArr.length) {
                str = f74116b[0];
            } else {
                str = strArr[i];
            }
        }
        sb.append(str);
        sb.append(TextNode.PADDING_TEXT);
        sb.append(this.f74121g);
        sb.append(TextNode.PADDING_TEXT);
        sb.append(this.f74122h);
        if (this.f74123i != null) {
            sb.append("\n");
            sb.append(Log.getStackTraceString(this.f74123i));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static final String m81659a(long j) {
        return m81660a("yyyy-MM-dd kk:mm:ss.SSS", j);
    }

    /* JADX INFO: renamed from: b */
    public static final String m81662b(long j) {
        return m81660a("yyMMddkkmmssSSS", j);
    }

    /* JADX INFO: renamed from: a */
    private static String m81660a(String str, long j) {
        try {
            return new SimpleDateFormat(str).format(new Date(j));
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static final String m81661a(Throwable th) {
        return Log.getStackTraceString(th);
    }
}
