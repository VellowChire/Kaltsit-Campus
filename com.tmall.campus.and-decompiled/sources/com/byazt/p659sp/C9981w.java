package com.byazt.p659sp;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.provider.Settings;
import android.text.TextUtils;
import com.byazt.p286bp.InterfaceC7266vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p659sp.C9976pw;
import com.byazt.p659sp.InterfaceC9962cz;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.sp.w */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 4, 80})
public class C9981w extends AbstractC9978t<InterfaceC7266vf> {

    /* JADX INFO: renamed from: vf */
    public final Context f44899vf;

    @Override // com.byazt.p659sp.AbstractC9978t, com.byazt.p659sp.InterfaceC9962cz
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ boolean mo48100a(Context context) {
        return super.mo48100a(context);
    }

    public C9981w(Context context) {
        super("com.coolpad.deviceidsupport");
        this.f44899vf = context;
    }

    @Override // com.byazt.p659sp.AbstractC9978t
    /* JADX INFO: renamed from: vf */
    public C9976pw.a<InterfaceC7266vf, String> mo48109vf() {
        return new C9976pw.a<InterfaceC7266vf, String>() { // from class: com.byazt.sp.w.1
            @Override // com.byazt.p659sp.C9976pw.a
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public InterfaceC7266vf mo48103a(IBinder iBinder) {
                return InterfaceC7266vf.vf.m30096vf(iBinder);
            }

            @Override // com.byazt.p659sp.C9976pw.a
            /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public String mo48105vf(InterfaceC7266vf interfaceC7266vf) throws Exception {
                if (interfaceC7266vf == null) {
                    return null;
                }
                return interfaceC7266vf.mo30089a(C9981w.this.f44899vf.getPackageName());
            }
        };
    }

    @Override // com.byazt.p659sp.AbstractC9978t
    /* JADX INFO: renamed from: vf */
    public Intent mo48108vf(Context context) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.coolpad.deviceidsupport", "com.coolpad.deviceidsupport.DeviceIdService"));
        return intent;
    }

    @Override // com.byazt.p659sp.AbstractC9978t, com.byazt.p659sp.InterfaceC9962cz
    /* JADX INFO: renamed from: t */
    public InterfaceC9962cz.vf mo48101t(Context context) {
        try {
            String string = Settings.Global.getString(context.getContentResolver(), "coolos.oaid");
            if (!TextUtils.isEmpty(string)) {
                InterfaceC9962cz.vf vfVar = new InterfaceC9962cz.vf();
                vfVar.f44846a = string;
                return vfVar;
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
        return super.mo48101t(context);
    }
}
