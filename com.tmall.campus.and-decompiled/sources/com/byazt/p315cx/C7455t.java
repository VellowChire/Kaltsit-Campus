package com.byazt.p315cx;

import android.content.Context;
import android.os.SystemClock;
import com.byazt.p291bw.C7299a;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p680tm.C10127a;
import com.byazt.p822zs.C11182dt;
import com.byazt.p822zs.InterfaceC11181a;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.byazt.cx.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 217, 15})
public class C7455t extends AbstractC7447a implements InterfaceC11181a {
    public C7455t(Context context) {
        super(context);
    }

    @Override // com.byazt.p822zs.InterfaceC11181a
    /* JADX INFO: renamed from: vf */
    public void mo31551vf(Context context, C10105a c10105a, C11182dt.t tVar) {
        m31407vf(c10105a);
        this.f31353t.m49388t(true);
        long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        this.f31353t.m49396vf(jCurrentThreadTimeMillis);
        this.f31353t.m49402vf(tVar);
        C11182dt.m54866vf().m54891vf(this.f31348i, jCurrentThreadTimeMillis);
        mo31396g();
    }

    @Override // com.byazt.p822zs.InterfaceC11181a
    /* JADX INFO: renamed from: vf */
    public int mo31550vf() {
        C10127a c10127a = this.f31353t;
        if (c10127a != null) {
            return c10127a.m49373mg();
        }
        return 0;
    }

    @Override // com.byazt.p822zs.InterfaceC11181a
    /* JADX INFO: renamed from: e_ */
    public ConcurrentHashMap<String, C7299a> mo31549e_() {
        C10127a c10127a = this.f31353t;
        if (c10127a != null) {
            return c10127a.m49389td();
        }
        return null;
    }

    @Override // com.byazt.p822zs.InterfaceC11181a
    /* JADX INFO: renamed from: dt */
    public C10127a mo31548dt() {
        return this.f31353t;
    }
}
