package com.byazt.p354eq;

import android.text.TextUtils;
import com.byazt.p291bw.C7299a;
import com.byazt.p299cf.InterfaceC7337dt;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.eq.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 27, 16})
public class C7686vf implements InterfaceC7337dt {

    /* JADX INFO: renamed from: vf */
    public C7299a f32735vf;

    public C7686vf(C7299a c7299a) {
        this.f32735vf = c7299a;
    }

    @Override // com.byazt.p299cf.InterfaceC7337dt
    /* JADX INFO: renamed from: vf */
    public String mo31003vf() {
        C7299a c7299a = this.f32735vf;
        if (c7299a != null) {
            return c7299a.m30545a();
        }
        return null;
    }

    @Override // com.byazt.p299cf.InterfaceC7337dt
    /* JADX INFO: renamed from: a */
    public String mo30999a() {
        C7299a c7299a = this.f32735vf;
        if (c7299a == null) {
            return null;
        }
        if (TextUtils.isEmpty(c7299a.m30551t())) {
            return this.f32735vf.m30547dt();
        }
        return this.f32735vf.m30551t();
    }

    @Override // com.byazt.p299cf.InterfaceC7337dt
    /* JADX INFO: renamed from: t */
    public String mo31002t() {
        C7299a c7299a = this.f32735vf;
        if (c7299a != null) {
            return c7299a.m30554vf();
        }
        return null;
    }

    @Override // com.byazt.p299cf.InterfaceC7337dt
    /* JADX INFO: renamed from: dt */
    public int mo31000dt() {
        C7299a c7299a = this.f32735vf;
        if (c7299a != null) {
            return c7299a.m30548i();
        }
        return 0;
    }

    @Override // com.byazt.p299cf.InterfaceC7337dt
    /* JADX INFO: renamed from: i */
    public String mo31001i() {
        C7299a c7299a = this.f32735vf;
        if (c7299a != null) {
            return c7299a.m30555w();
        }
        return null;
    }
}
