package com.byazt.p547nn;

import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p772xn.InterfaceC10794mj;
import com.byazt.p772xn.InterfaceC10810y;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.nn.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1129, 71})
public class C9188dt<T> implements InterfaceC10794mj {

    /* JADX INFO: renamed from: a */
    public int f40863a;

    /* JADX INFO: renamed from: dt */
    public String f40864dt;

    /* JADX INFO: renamed from: i */
    public InterfaceC10810y f40865i;

    /* JADX INFO: renamed from: t */
    public T f40866t;

    /* JADX INFO: renamed from: vf */
    public Map<String, String> f40867vf;

    public C9188dt(int i, T t, String str) {
        this.f40863a = i;
        this.f40866t = t;
        this.f40864dt = str;
    }

    public C9188dt(int i, T t, String str, Map<String, String> map) {
        this(i, t, str);
        this.f40867vf = map;
    }

    @Override // com.byazt.p772xn.InterfaceC10794mj
    /* JADX INFO: renamed from: vf */
    public InterfaceC10810y mo43257vf() {
        return this.f40865i;
    }

    /* JADX INFO: renamed from: vf */
    public void m43258vf(InterfaceC10810y interfaceC10810y) {
        this.f40865i = interfaceC10810y;
    }

    @Override // com.byazt.p772xn.InterfaceC10794mj
    /* JADX INFO: renamed from: a */
    public int mo43253a() {
        return this.f40863a;
    }

    @Override // com.byazt.p772xn.InterfaceC10794mj
    /* JADX INFO: renamed from: t */
    public T mo43256t() {
        return this.f40866t;
    }

    @Override // com.byazt.p772xn.InterfaceC10794mj
    /* JADX INFO: renamed from: dt */
    public String mo43254dt() {
        return this.f40864dt;
    }

    @Override // com.byazt.p772xn.InterfaceC10794mj
    /* JADX INFO: renamed from: i */
    public Map<String, String> mo43255i() {
        return this.f40867vf;
    }
}
