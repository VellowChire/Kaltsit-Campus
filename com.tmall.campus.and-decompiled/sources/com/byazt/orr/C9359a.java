package com.byazt.orr;

import android.app.Activity;
import android.content.Context;
import android.os.Process;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.orr.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1096, 63})
public class C9359a {
    public static void requestPermissions(Activity activity, String[] strArr, int i) {
        activity.requestPermissions(strArr, i);
    }

    /* JADX INFO: renamed from: vf */
    public static int m44236vf(Context context, String str) {
        if (str == null) {
            throw new IllegalArgumentException("permission is null");
        }
        try {
            return context.checkPermission(str, Process.myPid(), Process.myUid());
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            return -1;
        }
    }
}
