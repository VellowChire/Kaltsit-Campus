package com.smartdigimkt.p1319e4;

import android.content.Context;
import android.content.res.XmlResourceParser;
import android.text.TextUtils;
import com.taobao.android.dinamic.DinamicConstant;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.smartdigimkt.e4.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C17798b {

    /* JADX INFO: renamed from: a */
    public final String f65902a = C17798b.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    public final Object f65903b = new Object();

    /* JADX INFO: renamed from: c */
    public volatile String f65904c = null;

    /* JADX INFO: renamed from: a */
    public static String m76783a(Context context, ArrayList arrayList, String str) {
        String str2;
        if (arrayList.size() == 0) {
            return "";
        }
        boolean z = false;
        try {
            int size = arrayList.size();
            int i = 0;
            str2 = "";
            boolean z2 = true;
            while (true) {
                if (i >= size) {
                    z = z2;
                    break;
                }
                try {
                    String str3 = (String) arrayList.get(i);
                    try {
                        if (TextUtils.isEmpty(str2)) {
                            str2 = str3.split("_")[0] + "_*";
                        }
                        int identifier = !TextUtils.isEmpty(str) ? context.getResources().getIdentifier(str3, DinamicConstant.DEFAULT_TEMPLATE_TYPE, str) : -1;
                        if (identifier <= 0) {
                            identifier = context.getResources().getIdentifier(str3, DinamicConstant.DEFAULT_TEMPLATE_TYPE, context.getPackageName());
                        }
                        if (identifier <= 0) {
                            break;
                        }
                        XmlResourceParser layout = null;
                        try {
                            layout = context.getResources().getLayout(identifier);
                        } finally {
                            try {
                                if (layout != null) {
                                    break;
                                }
                                i++;
                            } finally {
                            }
                        }
                        while (true) {
                            int next = layout.next();
                            if (next == 1) {
                                break;
                            }
                            if (next == 2) {
                                if ("x".equalsIgnoreCase(layout.getName())) {
                                    if (layout.getAttributeCount() == 0) {
                                        z2 = false;
                                        break;
                                    }
                                } else if (layout.getAttributeCount() >= 0) {
                                    break;
                                }
                                i++;
                            }
                        }
                        layout.close();
                        i++;
                    } catch (Throwable unused) {
                    }
                } catch (Throwable th) {
                    th = th;
                    th.printStackTrace();
                }
            }
        } catch (Throwable th2) {
            th = th2;
            str2 = "";
        }
        return z ? "" : str2;
    }
}
