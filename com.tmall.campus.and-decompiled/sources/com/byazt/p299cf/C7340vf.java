package com.byazt.p299cf;

import com.byazt.p649se.AbstractC9906vf;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.cf.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2270, 16})
public class C7340vf extends AbstractC9906vf {

    /* JADX INFO: renamed from: a */
    public String f31026a;

    /* JADX INFO: renamed from: vf */
    public int f31027vf;

    public C7340vf(int i, String str) {
        this.f31027vf = i;
        this.f31026a = str;
    }

    @Override // com.byazt.p649se.AbstractC9906vf
    public int getCode() {
        return this.f31027vf;
    }

    @Override // com.byazt.p649se.AbstractC9906vf
    public String getMsg() {
        return this.f31026a;
    }
}
