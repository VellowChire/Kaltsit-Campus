package com.byazt.p659sp;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.byazt.p659sp.C9976pw;
import com.byazt.p659sp.InterfaceC9962cz;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.sp.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 4, 15})
public abstract class AbstractC9978t<SERVICE> implements InterfaceC9962cz {

    /* JADX INFO: renamed from: a */
    public AbstractC9959a<Boolean> f44888a = new AbstractC9959a<Boolean>() { // from class: com.byazt.sp.t.1
        @Override // com.byazt.p659sp.AbstractC9959a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public Boolean mo48095vf(Object... objArr) {
            return Boolean.valueOf(C9983y.m48166vf((Context) objArr[0], AbstractC9978t.this.f44889vf));
        }
    };

    /* JADX INFO: renamed from: vf */
    public final String f44889vf;

    /* JADX INFO: renamed from: vf */
    public abstract Intent mo48108vf(Context context);

    /* JADX INFO: renamed from: vf */
    public abstract C9976pw.a<SERVICE, String> mo48109vf();

    public AbstractC9978t(String str) {
        this.f44889vf = str;
    }

    @Override // com.byazt.p659sp.InterfaceC9962cz
    /* JADX INFO: renamed from: a */
    public boolean mo48100a(Context context) {
        if (context == null) {
            return false;
        }
        return this.f44888a.m48094a(context).booleanValue();
    }

    @Override // com.byazt.p659sp.InterfaceC9962cz
    /* JADX INFO: renamed from: t */
    public InterfaceC9962cz.vf mo48101t(Context context) {
        return m48153vf((String) new C9976pw(context, mo48108vf(context), mo48109vf()).m48140vf());
    }

    /* JADX INFO: renamed from: vf */
    private InterfaceC9962cz.vf m48153vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        InterfaceC9962cz.vf vfVar = new InterfaceC9962cz.vf();
        vfVar.f44846a = str;
        return vfVar;
    }
}
