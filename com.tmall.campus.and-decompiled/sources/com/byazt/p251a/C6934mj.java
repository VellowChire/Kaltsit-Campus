package com.byazt.p251a;

import android.content.Context;
import android.content.Intent;
import com.byazt.p425hx.C8187vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p803z.C11042i;

/* JADX INFO: renamed from: com.byazt.a.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 63, 120})
public class C6934mj extends AbstractC6936vf {
    public C6934mj(Context context, C8187vf c8187vf, String str) {
        super(context, c8187vf, str);
    }

    @Override // com.byazt.p251a.InterfaceC6931i
    /* JADX INFO: renamed from: a */
    public Intent mo26484a() {
        Intent intent = new Intent(C11042i.f50595t + ".filemanager.intent.action.BROWSER_FILE");
        intent.putExtra("CurrentDir", this.f28120t);
        intent.putExtra("CurrentMode", 1);
        intent.addFlags(268435456);
        intent.addFlags(32768);
        intent.addFlags(1073741824);
        return intent;
    }
}
