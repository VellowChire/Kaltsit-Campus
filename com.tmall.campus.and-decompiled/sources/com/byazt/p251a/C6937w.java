package com.byazt.p251a;

import android.content.Context;
import android.content.Intent;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.a.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 63, 80})
public class C6937w extends AbstractC6936vf {
    public C6937w(Context context) {
        super(context, null, null);
    }

    @Override // com.byazt.p251a.InterfaceC6931i
    /* JADX INFO: renamed from: a */
    public Intent mo26484a() {
        Intent intent = new Intent("android.settings.SECURITY_SETTINGS");
        intent.addFlags(268435456);
        intent.addFlags(1073741824);
        intent.addFlags(8388608);
        return intent;
    }
}
