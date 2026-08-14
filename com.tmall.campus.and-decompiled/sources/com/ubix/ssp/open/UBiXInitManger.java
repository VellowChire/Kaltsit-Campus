package com.ubix.ssp.open;

import android.content.Context;
import com.ubix.ssp.open.manager.InitManager;
import com.ubix.ssp.p1504ad.p1509e.p1517p.C23201a;

/* JADX INFO: loaded from: classes7.dex */
public class UBiXInitManger {

    /* JADX INFO: renamed from: a */
    private static InitManager f73741a;

    /* JADX INFO: renamed from: b */
    public static EnumC23451a f73742b = EnumC23451a.ONLINE;

    /* JADX INFO: renamed from: com.ubix.ssp.open.UBiXInitManger$a */
    public enum EnumC23451a {
        TEST,
        ONLINE
    }

    public static InitManager getInstance(Context context) {
        if (f73741a == null) {
            synchronized (UBiXInitManger.class) {
                try {
                    if (f73741a == null) {
                        f73741a = new C23201a(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f73741a;
    }
}
