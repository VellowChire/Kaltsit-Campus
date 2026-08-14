package com.amap.api.col.p0933l;

import android.content.Context;
import android.util.Log;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;

/* JADX INFO: renamed from: com.amap.api.col.3l.dd */
/* JADX INFO: compiled from: AuthLogUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3889dd {

    /* JADX INFO: renamed from: a */
    public static String f6259a;

    static {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 80; i++) {
            sb.append("=");
        }
        f6259a = sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static void m3826a() {
        m3830c(f6259a);
        m3830c("当前使用的自定义地图样式文件和目前版本不匹配，请到官网(lbs.amap.com)更新新版样式文件");
        m3830c(f6259a);
    }

    /* JADX INFO: renamed from: a */
    public static void m3828a(String str) {
        m3830c(f6259a);
        m3830c(str);
        m3830c(f6259a);
    }

    /* JADX INFO: renamed from: a */
    public static void m3827a(Context context, String str) {
        m3830c(f6259a);
        if (context != null) {
            m3829b("key:" + C3945fg.m4293f(context));
        }
        m3830c(str);
        m3830c(f6259a);
    }

    /* JADX INFO: renamed from: b */
    public static void m3829b(String str) {
        if (str.length() < 78) {
            StringBuilder sb = new StringBuilder();
            sb.append("|");
            sb.append(str);
            for (int i = 0; i < 78 - str.length(); i++) {
                sb.append(TextNode.PADDING_TEXT);
            }
            sb.append("|");
            m3830c(sb.toString());
            return;
        }
        m3830c("|" + str.substring(0, 78) + "|");
        m3829b(str.substring(78));
    }

    /* JADX INFO: renamed from: c */
    public static void m3830c(String str) {
        Log.i("authErrLog", str);
    }
}
