package com.byazt.p354eq;

import com.byazt.fim.C7778w;
import com.byazt.p627rh.AbstractC9756a;
import com.byazt.p627rh.AbstractC9758i;
import com.byazt.p627rh.AbstractC9761vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.eq.fo */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 27, 88})
public class C7677fo extends AbstractC9758i {

    /* JADX INFO: renamed from: vf */
    public InterfaceC7679h f32722vf;

    public C7677fo(InterfaceC7679h interfaceC7679h) {
        this.f32722vf = interfaceC7679h;
    }

    @Override // com.byazt.p627rh.AbstractC9758i
    public boolean hasDislike() {
        InterfaceC7679h interfaceC7679h = this.f32722vf;
        if (interfaceC7679h != null) {
            return interfaceC7679h.mo33309mj();
        }
        return false;
    }

    @Override // com.byazt.p627rh.AbstractC9758i
    public void setUseCustomVideo(boolean z) {
        InterfaceC7679h interfaceC7679h = this.f32722vf;
        if (interfaceC7679h != null) {
            interfaceC7679h.mo33311vf(z);
        }
    }

    @Override // com.byazt.p627rh.AbstractC9758i
    public void setShakeViewListener(final C7778w c7778w) {
        InterfaceC7679h interfaceC7679h = this.f32722vf;
        if (interfaceC7679h != null) {
            interfaceC7679h.mo33310vf(new InterfaceC7683lg() { // from class: com.byazt.eq.fo.1
                @Override // com.byazt.p354eq.InterfaceC7683lg
                /* JADX INFO: renamed from: vf */
                public void mo33305vf() {
                    C7778w c7778w2 = c7778w;
                    if (c7778w2 != null) {
                        c7778w2.m34287vf();
                    }
                }
            });
        }
    }

    @Override // com.byazt.p627rh.AbstractC9758i
    public void onResume() {
        InterfaceC7679h interfaceC7679h = this.f32722vf;
        if (interfaceC7679h != null) {
            interfaceC7679h.mo33308g();
        }
    }

    @Override // com.byazt.p627rh.AbstractC9758i
    public void onPause() {
        InterfaceC7679h interfaceC7679h = this.f32722vf;
        if (interfaceC7679h != null) {
            interfaceC7679h.mo33307fo();
        }
    }

    @Override // com.byazt.p627rh.AbstractC9758i
    public boolean isExpress() {
        InterfaceC7679h interfaceC7679h = this.f32722vf;
        if (interfaceC7679h != null) {
            return interfaceC7679h.mo33312y();
        }
        return false;
    }

    @Override // com.byazt.p627rh.AbstractC9760t
    public boolean isReady() {
        InterfaceC7679h interfaceC7679h = this.f32722vf;
        if (interfaceC7679h != null) {
            return interfaceC7679h.mo27497vf();
        }
        return true;
    }

    @Override // com.byazt.p627rh.AbstractC9760t
    public List<AbstractC9756a> getAdLoadInfo() {
        if (this.f32722vf != null) {
            LinkedList linkedList = new LinkedList();
            for (int i = 0; i < this.f32722vf.mo27492a().size(); i++) {
                linkedList.add(new C7688y(this.f32722vf.mo27492a().get(i)));
            }
            return linkedList;
        }
        return new LinkedList();
    }

    @Override // com.byazt.p627rh.AbstractC9760t
    public List<AbstractC9761vf> getMultiBiddingEcpm() {
        if (this.f32722vf != null) {
            LinkedList linkedList = new LinkedList();
            for (int i = 0; i < this.f32722vf.mo27496t().size(); i++) {
                linkedList.add(new C7684mj(this.f32722vf.mo27496t().get(i)));
            }
            return linkedList;
        }
        return new LinkedList();
    }

    @Override // com.byazt.p627rh.AbstractC9760t
    public AbstractC9761vf getBestEcpm() {
        InterfaceC7679h interfaceC7679h = this.f32722vf;
        if (interfaceC7679h != null) {
            return new C7684mj(interfaceC7679h.mo27493dt());
        }
        return new C7684mj(null);
    }

    @Override // com.byazt.p627rh.AbstractC9760t
    public List<AbstractC9761vf> getCacheList() {
        if (this.f32722vf != null) {
            LinkedList linkedList = new LinkedList();
            for (int i = 0; i < this.f32722vf.mo27494i().size(); i++) {
                linkedList.add(new C7684mj(this.f32722vf.mo27494i().get(i)));
            }
            return linkedList;
        }
        return new LinkedList();
    }

    @Override // com.byazt.p627rh.AbstractC9760t
    public AbstractC9761vf getShowEcpm() {
        InterfaceC7679h interfaceC7679h = this.f32722vf;
        if (interfaceC7679h != null) {
            return new C7684mj(interfaceC7679h.mo27498w());
        }
        return new C7684mj(null);
    }
}
