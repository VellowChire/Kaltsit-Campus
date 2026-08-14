package com.amap.api.col.p0933l;

import android.content.Context;
import com.kwad.sdk.collector.AppStatusRules;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.amap.api.col.3l.if */
/* JADX INFO: compiled from: MarkInfoManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class C4025if {

    /* JADX INFO: renamed from: a */
    public static WeakReference<C4023id> f7396a;

    /* JADX INFO: renamed from: a */
    public static void m5077a(final String str, final Context context) {
        C3987gv.m4791d().submit(new Runnable() { // from class: com.amap.api.col.3l.if.1
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (C4025if.class) {
                    try {
                        String strM4465a = C3952fn.m4465a(C3957fs.m4537a(str));
                        C4023id c4023idM5099a = C4030ik.m5099a(C4025if.f7396a);
                        C4030ik.m5104a(context, c4023idM5099a, C3985gt.f7104j, 50, AppStatusRules.UploadConfig.DEFAULT_FILE_MAX_SIZE, "10");
                        if (c4023idM5099a.f7391e == null) {
                            c4023idM5099a.f7391e = new C4004hl(new C4007ho(new C4006hn()));
                        }
                        C4024ie.m5074a(strM4465a, C3957fs.m4537a(" \"timestamp\":\"" + C3957fs.m4524a(System.currentTimeMillis(), "yyyyMMdd HH:mm:ss") + "\",\"details\":" + str), c4023idM5099a);
                    } finally {
                    }
                }
            }
        });
    }
}
