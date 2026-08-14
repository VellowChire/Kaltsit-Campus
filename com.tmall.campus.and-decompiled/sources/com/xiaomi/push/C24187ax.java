package com.xiaomi.push;

import android.content.Context;

/* JADX INFO: renamed from: com.xiaomi.push.ax */
/* JADX INFO: loaded from: classes8.dex */
public class C24187ax {

    /* JADX INFO: renamed from: a */
    public static int f76111a;

    /* JADX INFO: renamed from: a */
    public static InterfaceC24182as m84090a(Context context) {
        if (C24186aw.m84088a(context)) {
            f76111a = 1;
            return new C24186aw(context);
        }
        if (C24180aq.m84063a(context)) {
            f76111a = 2;
            return new C24180aq(context);
        }
        if (C24189az.m84103a(context)) {
            f76111a = 4;
            return new C24189az(context);
        }
        if (C24194bd.m84134a(context)) {
            f76111a = 5;
            return new C24194bd(context);
        }
        if (C24185av.m84086a(context)) {
            f76111a = 3;
            return new C24183at(context);
        }
        f76111a = 0;
        return new C24193bc();
    }
}
