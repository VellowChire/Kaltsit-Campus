package com.byazt.p750wq;

import android.util.SparseArray;
import com.anythink.core.common.p183r.C5084g;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.wbk.C10407i;
import com.byazt.wbk.InterfaceC10408t;
import com.kuaishou.weapon.p887p0.C13009t;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.wq.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 989, 15})
public class C10502t implements InterfaceC10408t {

    /* JADX INFO: renamed from: a */
    public Function<SparseArray<Object>, Object> f47970a;

    /* JADX INFO: renamed from: t */
    public String f47971t;

    /* JADX INFO: renamed from: vf */
    public String f47972vf;

    public C10502t(String str) {
        this.f47972vf = str;
    }

    @Override // com.byazt.wbk.InterfaceC10408t
    public Function<SparseArray<Object>, Object> getInitBridge() {
        return C10501i.m51411a(this.f47972vf);
    }

    @Override // com.byazt.wbk.InterfaceC10408t
    public String getClassName() {
        return m51426vf() + "_class_name";
    }

    @Override // com.byazt.wbk.InterfaceC10408t
    public String getAdnVersionListKey() {
        return m51426vf() + "_adn_version";
    }

    @Override // com.byazt.wbk.InterfaceC10408t
    public String getAdnVersion() {
        String str = this.f47972vf;
        str.hashCode();
        switch (str) {
            case "xiaomi":
                return C10407i.m50870y();
            case "ks":
                return C10407i.m50869w();
            case "gdt":
                return C10407i.m50862mj();
            default:
                return null;
        }
    }

    @Override // com.byazt.wbk.InterfaceC10408t
    public void saveManager(Function<SparseArray<Object>, Object> function) {
        this.f47970a = function;
    }

    @Override // com.byazt.wbk.InterfaceC10408t
    public Function<SparseArray<Object>, Object> getManager() {
        return this.f47970a;
    }

    @Override // com.byazt.wbk.InterfaceC10408t
    public void saveUnSupportVersion(String str) {
        this.f47971t = str;
    }

    @Override // com.byazt.wbk.InterfaceC10408t
    public String getUnSupportVersion() {
        return this.f47971t;
    }

    @Override // com.byazt.wbk.InterfaceC10408t
    public String getAdnName() {
        return this.f47972vf;
    }

    /* JADX INFO: renamed from: vf */
    private String m51426vf() {
        String str = this.f47972vf;
        str.hashCode();
        switch (str) {
            case "sigmob":
                return "s";
            case "xiaomi":
                return "x";
            case "ks":
                return C13009t.f54740a;
            case "gdt":
                return C5084g.f16817a;
            case "baidu":
                return "b";
            case "unity":
                return C13009t.f54748i;
            default:
                return null;
        }
    }
}
