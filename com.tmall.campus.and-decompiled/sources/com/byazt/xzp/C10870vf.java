package com.byazt.xzp;

import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.p354eq.C7684mj;
import com.byazt.p354eq.C7688y;
import com.byazt.p627rh.AbstractC9756a;
import com.byazt.p627rh.AbstractC9761vf;
import com.byazt.p627rh.AbstractC9762w;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.xzp.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_SIGNATURE_NONSUPPORTED_SIGN_TYPE, 16})
public class C10870vf extends AbstractC9762w {

    /* JADX INFO: renamed from: vf */
    public InterfaceC10869t f49448vf;

    public C10870vf(InterfaceC10869t interfaceC10869t) {
        this.f49448vf = interfaceC10869t;
    }

    @Override // com.byazt.p627rh.AbstractC9762w
    public void destroy() {
        InterfaceC10869t interfaceC10869t = this.f49448vf;
        if (interfaceC10869t != null) {
            interfaceC10869t.mo27495mj();
        }
    }

    @Override // com.byazt.p627rh.AbstractC9760t
    public boolean isReady() {
        InterfaceC10869t interfaceC10869t = this.f49448vf;
        if (interfaceC10869t != null) {
            return interfaceC10869t.mo27497vf();
        }
        return false;
    }

    @Override // com.byazt.p627rh.AbstractC9760t
    public List<AbstractC9756a> getAdLoadInfo() {
        if (this.f49448vf != null) {
            LinkedList linkedList = new LinkedList();
            for (int i = 0; i < this.f49448vf.mo27492a().size(); i++) {
                linkedList.add(new C7688y(this.f49448vf.mo27492a().get(i)));
            }
            return linkedList;
        }
        return new LinkedList();
    }

    @Override // com.byazt.p627rh.AbstractC9760t
    public List<AbstractC9761vf> getMultiBiddingEcpm() {
        if (this.f49448vf != null) {
            LinkedList linkedList = new LinkedList();
            for (int i = 0; i < this.f49448vf.mo27496t().size(); i++) {
                linkedList.add(new C7684mj(this.f49448vf.mo27496t().get(i)));
            }
            return linkedList;
        }
        return new LinkedList();
    }

    @Override // com.byazt.p627rh.AbstractC9760t
    public AbstractC9761vf getBestEcpm() {
        InterfaceC10869t interfaceC10869t = this.f49448vf;
        if (interfaceC10869t != null) {
            return new C7684mj(interfaceC10869t.mo27493dt());
        }
        return new C7684mj(null);
    }

    @Override // com.byazt.p627rh.AbstractC9760t
    public List<AbstractC9761vf> getCacheList() {
        if (this.f49448vf != null) {
            LinkedList linkedList = new LinkedList();
            for (int i = 0; i < this.f49448vf.mo27494i().size(); i++) {
                linkedList.add(new C7684mj(this.f49448vf.mo27494i().get(i)));
            }
            return linkedList;
        }
        return new LinkedList();
    }

    @Override // com.byazt.p627rh.AbstractC9760t
    public AbstractC9761vf getShowEcpm() {
        InterfaceC10869t interfaceC10869t = this.f49448vf;
        if (interfaceC10869t != null) {
            return new C7684mj(interfaceC10869t.mo27498w());
        }
        return new C7684mj(null);
    }
}
