package com.byazt.p659sp;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.byazt.p286bp.InterfaceC7267w;
import com.byazt.p600qa.C9549fo;
import com.byazt.p659sp.C9976pw;
import com.byazt.p659sp.InterfaceC9962cz;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.sp.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 4, 73})
public final class C9968i extends AbstractC9978t<InterfaceC7267w> {
    public C9968i() {
        super("com.mdid.msa");
    }

    @Override // com.byazt.p659sp.AbstractC9978t, com.byazt.p659sp.InterfaceC9962cz
    /* JADX INFO: renamed from: t */
    public InterfaceC9962cz.vf mo48101t(Context context) {
        m48121vf(context, context.getPackageName());
        return super.mo48101t(context);
    }

    @Override // com.byazt.p659sp.AbstractC9978t
    /* JADX INFO: renamed from: vf */
    public C9976pw.a<InterfaceC7267w, String> mo48109vf() {
        return new C9976pw.a<InterfaceC7267w, String>() { // from class: com.byazt.sp.i.1
            @Override // com.byazt.p659sp.C9976pw.a
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public InterfaceC7267w mo48103a(IBinder iBinder) {
                return InterfaceC7267w.vf.m30104vf(iBinder);
            }

            @Override // com.byazt.p659sp.C9976pw.a
            /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public String mo48105vf(InterfaceC7267w interfaceC7267w) throws Exception {
                if (interfaceC7267w == null) {
                    return null;
                }
                return interfaceC7267w.mo30101vf();
            }
        };
    }

    @Override // com.byazt.p659sp.AbstractC9978t
    /* JADX INFO: renamed from: vf */
    public Intent mo48108vf(Context context) {
        Intent intent = new Intent();
        intent.setClassName("com.mdid.msa", "com.mdid.msa.service.MsaIdService");
        intent.setAction("com.bun.msa.action.bindto.service");
        intent.putExtra("com.bun.msa.param.pkgname", context.getPackageName());
        return intent;
    }

    /* JADX INFO: renamed from: vf */
    private void m48121vf(Context context, String str) {
        Intent intent = new Intent();
        intent.setClassName("com.mdid.msa", "com.mdid.msa.service.MsaKlService");
        intent.setAction("com.bun.msa.action.start.service");
        intent.putExtra("com.bun.msa.param.pkgname", str);
        try {
            intent.putExtra("com.bun.msa.param.runinset", true);
            context.startService(intent);
        } catch (Exception e) {
            C9549fo.m45788vf(e);
        }
    }
}
