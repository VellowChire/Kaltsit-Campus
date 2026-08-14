package com.byazt.ndv;

import android.content.Context;
import com.byazt.aze.C7131dt;
import com.byazt.bhj.C7238vf;
import com.byazt.ohi.C9297vf;
import com.byazt.p258ah.C6978i;
import com.byazt.p581pe.EnumC9451t;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.ndv.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 749, 15})
public class C9130t implements InterfaceC9129a {

    /* JADX INFO: renamed from: vf */
    public Context f40518vf;

    @Override // com.byazt.ndv.InterfaceC9129a
    /* JADX INFO: renamed from: vf */
    public boolean mo42888vf(Throwable th) {
        return true;
    }

    @Override // com.byazt.ndv.InterfaceC9129a
    /* JADX INFO: renamed from: vf */
    public void mo42887vf(long j, Thread thread, Throwable th) throws Throwable {
        C7238vf c7238vfM29893vf = C7238vf.m29893vf(j, this.f40518vf, thread, th);
        Context context = this.f40518vf;
        EnumC9451t enumC9451t = EnumC9451t.JAVA;
        C7131dt.m29139vf(context, enumC9451t.m45116vf(), Thread.currentThread().getName());
        C9297vf.m43929vf().m43932vf(C6978i.m26731vf().m26734vf(enumC9451t, c7238vfM29893vf).m29905vf());
    }

    public C9130t(Context context) {
        this.f40518vf = context;
    }
}
