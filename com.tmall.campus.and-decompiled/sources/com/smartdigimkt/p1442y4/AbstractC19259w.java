package com.smartdigimkt.p1442y4;

import android.text.TextUtils;
import android.util.Log;
import com.smartdigimkt.p1357l.AbstractC18152a;
import com.smartdigimkt.p1367m3.C18238a;
import com.smartdigimkt.p1435x3.C19199b;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1435x3.ThreadFactoryC19203f;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.sdk.api.SDMSDK;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.y4.w */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC19259w {

    /* JADX INFO: renamed from: a */
    public static final ThreadPoolExecutor f71040a;

    static {
        ThreadPoolExecutor threadPoolExecutor;
        C19199b c19199b = C19202e.m78157a().f70787a;
        if (c19199b != null) {
            if (c19199b.f70782i == null) {
                synchronized (C19199b.class) {
                    try {
                        if (c19199b.f70782i == null) {
                            c19199b.f70782i = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC19203f());
                        }
                    } finally {
                    }
                }
            }
            threadPoolExecutor = c19199b.f70782i;
        } else {
            threadPoolExecutor = null;
        }
        f71040a = threadPoolExecutor;
    }

    /* JADX INFO: renamed from: a */
    public static void m78358a(int i, String str, String str2) {
        String property = System.getProperty("line.separator");
        try {
            if (str2.startsWith("{")) {
                str2 = new JSONObject(str2).toString(4);
            } else if (str2.startsWith("[")) {
                str2 = new JSONArray(str2).toString(4);
            }
        } catch (JSONException unused) {
        }
        int i2 = 0;
        String str3 = "╔═══════════════════════════════════════════════════════════════════════════════════════";
        for (String str4 : str2.split(property)) {
            str3 = AbstractC18152a.m77238a(str3, "\n") + "║ " + str4;
        }
        String strM77238a = AbstractC18152a.m77238a(str3, "\n╚═══════════════════════════════════════════════════════════════════════════════════════");
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(C19229g.m78213f().m78230j() ? "(DebuggerMode)" : "");
        String string = sb.toString();
        String str5 = " \n" + strM77238a;
        if (TextUtils.isEmpty(str5)) {
            return;
        }
        int length = str5.length();
        if (length <= 3970) {
            if (i == 1) {
                Log.e(string, str5);
                return;
            } else if (i != 2) {
                Log.i(string, str5);
                return;
            } else {
                Log.w(string, str5);
                return;
            }
        }
        int i3 = (length + 3969) / 3970;
        int i4 = 1;
        while (i4 <= i3) {
            int iMin = Math.min(i2 + 3970, length);
            String str6 = "(" + i4 + "/" + i3 + ") " + str5.substring(i2, iMin);
            if (i == 1) {
                Log.e(string, str6);
            } else if (i != 2) {
                Log.i(string, str6);
            } else {
                Log.w(string, str6);
            }
            i4++;
            i2 = iMin;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m78360a(String str, String str2, String str3, String str4, String str5) {
        ThreadPoolExecutor threadPoolExecutor;
        if (!SDMSDK.getInstance().isNetworkLogDebug() || (threadPoolExecutor = f71040a) == null) {
            return;
        }
        threadPoolExecutor.execute(new RunnableC19257u(str, str2, str3, str4, str5));
    }

    /* JADX INFO: renamed from: a */
    public static void m78359a(C18238a c18238a, String str, String str2, String str3) {
        ThreadPoolExecutor threadPoolExecutor;
        if (!SDMSDK.getInstance().isNetworkLogDebug() || (threadPoolExecutor = f71040a) == null) {
            return;
        }
        threadPoolExecutor.execute(new RunnableC19258v(c18238a, str, str2, str3));
    }
}
