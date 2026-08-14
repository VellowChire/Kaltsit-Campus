package com.byazt.p520mg;

import android.text.TextUtils;
import com.byazt.p634rp.InterfaceC9823s;
import com.byazt.p675tg.InterfaceC10114vf;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: renamed from: com.byazt.mg.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1719, 15})
public class C8931t implements InterfaceC9823s {

    /* JADX INFO: renamed from: a */
    public C8930a f39618a = new C8930a();

    /* JADX INFO: renamed from: t */
    public C8932vf f39619t = new C8932vf();

    /* JADX INFO: renamed from: vf */
    public boolean f39620vf = !this.f39618a.m41758vf();

    @Override // com.byazt.p634rp.InterfaceC9823s
    public String get(String str) {
        String str2;
        if (!this.f39618a.m41758vf()) {
            str2 = "";
        } else {
            str2 = this.f39618a.get(str);
        }
        return (this.f39620vf && TextUtils.isEmpty(str2)) ? this.f39619t.get(str) : str2;
    }

    @Override // com.byazt.p634rp.InterfaceC9823s
    public int getInt(String str) {
        int i = this.f39618a.m41758vf() ? this.f39618a.getInt(str) : Integer.MAX_VALUE;
        return (this.f39620vf && i == Integer.MAX_VALUE) ? this.f39619t.getInt(str) : i;
    }

    @Override // com.byazt.p634rp.InterfaceC9823s
    public long getLong(String str) {
        long j = this.f39618a.m41758vf() ? this.f39618a.getLong(str) : LongCompanionObject.MAX_VALUE;
        return (this.f39620vf && j == 2147483647L) ? this.f39619t.getLong(str) : j;
    }

    @Override // com.byazt.p634rp.InterfaceC9823s
    public boolean getBoolean(String str) {
        boolean z = this.f39618a.m41758vf() ? this.f39618a.getBoolean(str) : false;
        return (!this.f39620vf || z) ? z : this.f39619t.getBoolean(str);
    }

    @Override // com.byazt.p634rp.InterfaceC9823s
    public void set(String str, String str2) {
        if (this.f39618a.m41758vf()) {
            this.f39618a.set(str, str2);
        }
    }
}
