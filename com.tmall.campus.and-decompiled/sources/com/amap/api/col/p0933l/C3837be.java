package com.amap.api.col.p0933l;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;
import java.io.IOException;

/* JADX INFO: renamed from: com.amap.api.col.3l.be */
/* JADX INFO: compiled from: OfflineMapRemoveTask.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3837be {

    /* JADX INFO: renamed from: a */
    public Context f6043a;

    public C3837be(Context context) {
        this.f6043a = context;
    }

    /* JADX INFO: renamed from: a */
    public final void m3525a(C3829ax c3829ax) {
        m3526b(c3829ax);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m3526b(C3829ax c3829ax) {
        if (c3829ax != null) {
            String pinyin = c3829ax.getPinyin();
            boolean zM3523a = m3523a(pinyin, this.f6043a, "vmap/");
            if (pinyin.equals("quanguogaiyaotu")) {
                pinyin = "quanguo";
            }
            boolean z = true;
            boolean z2 = m3523a(pinyin, this.f6043a, "map/") || zM3523a;
            if (!m3524b(C3854bv.m3620b(c3829ax.getUrl()), this.f6043a, "map/") && !z2) {
                z = false;
            }
            if (z) {
                c3829ax.m3407i();
                return z;
            }
            c3829ax.m3406h();
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m3523a(String str, Context context, String str2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String strM3972b = C3908dx.m3972b(context);
        try {
            File file = new File(strM3972b + str2 + str + ".dat");
            if (file.exists()) {
                if (!C3854bv.m3623b(file)) {
                    return false;
                }
            }
            try {
                C3854bv.m3619a(strM3972b + str2);
                C3854bv.m3622b(str, context);
                return true;
            } catch (IOException e) {
                e.printStackTrace();
                return false;
            } catch (Exception e2) {
                e2.printStackTrace();
                return false;
            }
        } catch (IOException e3) {
            e3.printStackTrace();
            return false;
        } catch (Exception e4) {
            e4.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m3524b(String str, Context context, String str2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String strM3944a = C3908dx.m3944a(context);
        try {
            File file = new File(strM3944a + str2 + str);
            if (file.exists()) {
                if (!C3854bv.m3623b(file)) {
                    return false;
                }
            }
            try {
                C3854bv.m3619a(strM3944a + str2);
                C3854bv.m3622b(str, context);
                return true;
            } catch (IOException e) {
                e.printStackTrace();
                return false;
            } catch (Exception e2) {
                e2.printStackTrace();
                return false;
            }
        } catch (IOException e3) {
            e3.printStackTrace();
            return false;
        } catch (Exception e4) {
            e4.printStackTrace();
            return false;
        }
    }
}
