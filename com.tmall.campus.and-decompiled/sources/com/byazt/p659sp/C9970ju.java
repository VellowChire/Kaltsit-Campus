package com.byazt.p659sp;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.byazt.p286bp.InterfaceC7265t;
import com.byazt.p659sp.C9976pw;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.sp.ju */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 4, 3})
public final class C9970ju extends AbstractC9978t<InterfaceC7265t> {
    public C9970ju() {
        super("com.zui.deviceidservice");
    }

    @Override // com.byazt.p659sp.AbstractC9978t
    /* JADX INFO: renamed from: vf */
    public C9976pw.a<InterfaceC7265t, String> mo48109vf() {
        return new C9976pw.a<InterfaceC7265t, String>() { // from class: com.byazt.sp.ju.1
            @Override // com.byazt.p659sp.C9976pw.a
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public InterfaceC7265t mo48103a(IBinder iBinder) {
                return InterfaceC7265t.vf.m30087vf(iBinder);
            }

            @Override // com.byazt.p659sp.C9976pw.a
            /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public String mo48105vf(InterfaceC7265t interfaceC7265t) throws Exception {
                if (interfaceC7265t == null) {
                    return null;
                }
                return interfaceC7265t.mo30085vf();
            }
        };
    }

    @Override // com.byazt.p659sp.AbstractC9978t
    /* JADX INFO: renamed from: vf */
    public Intent mo48108vf(Context context) {
        Intent intent = new Intent();
        intent.setClassName("com.zui.deviceidservice", "com.zui.deviceidservice.DeviceidService");
        return intent;
    }
}
