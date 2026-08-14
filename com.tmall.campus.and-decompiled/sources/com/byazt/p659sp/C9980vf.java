package com.byazt.p659sp;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.byazt.p286bp.InterfaceC7263dt;
import com.byazt.p659sp.C9976pw;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.sp.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 4, 16})
public final class C9980vf extends AbstractC9978t<InterfaceC7263dt> {
    public C9980vf() {
        super("com.asus.msa.SupplementaryDID");
    }

    @Override // com.byazt.p659sp.AbstractC9978t
    /* JADX INFO: renamed from: vf */
    public C9976pw.a<InterfaceC7263dt, String> mo48109vf() {
        return new C9976pw.a<InterfaceC7263dt, String>() { // from class: com.byazt.sp.vf.1
            @Override // com.byazt.p659sp.C9976pw.a
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public InterfaceC7263dt mo48103a(IBinder iBinder) {
                return InterfaceC7263dt.vf.m30079vf(iBinder);
            }

            @Override // com.byazt.p659sp.C9976pw.a
            /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public String mo48105vf(InterfaceC7263dt interfaceC7263dt) throws Exception {
                if (interfaceC7263dt == null) {
                    return null;
                }
                return interfaceC7263dt.mo30077t();
            }
        };
    }

    @Override // com.byazt.p659sp.AbstractC9978t
    /* JADX INFO: renamed from: vf */
    public Intent mo48108vf(Context context) {
        Intent intent = new Intent();
        intent.setAction("com.asus.msa.action.ACCESS_DID");
        intent.setComponent(new ComponentName("com.asus.msa.SupplementaryDID", "com.asus.msa.SupplementaryDID.SupplementaryDIDService"));
        return intent;
    }
}
