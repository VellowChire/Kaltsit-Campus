package com.byazt.p569op;

import com.byazt.p354eq.C7684mj;
import com.byazt.p354eq.C7688y;
import com.byazt.p627rh.AbstractC9756a;
import com.byazt.p627rh.AbstractC9757dt;
import com.byazt.p627rh.AbstractC9761vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.xzp.InterfaceC10869t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.op.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 232, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C9331y extends AbstractC9757dt {

    /* JADX INFO: renamed from: vf */
    public InterfaceC10869t f41333vf;

    public C9331y(InterfaceC10869t interfaceC10869t) {
        this.f41333vf = interfaceC10869t;
    }

    @Override // com.byazt.p627rh.AbstractC9757dt
    public void destroy() {
        InterfaceC10869t interfaceC10869t = this.f41333vf;
        if (interfaceC10869t != null) {
            interfaceC10869t.mo27495mj();
        }
    }

    @Override // com.byazt.p627rh.AbstractC9760t
    public boolean isReady() {
        InterfaceC10869t interfaceC10869t = this.f41333vf;
        if (interfaceC10869t != null) {
            return interfaceC10869t.mo27497vf();
        }
        return false;
    }

    @Override // com.byazt.p627rh.AbstractC9760t
    public List<AbstractC9756a> getAdLoadInfo() {
        if (this.f41333vf != null) {
            LinkedList linkedList = new LinkedList();
            for (int i = 0; i < this.f41333vf.mo27492a().size(); i++) {
                linkedList.add(new C7688y(this.f41333vf.mo27492a().get(i)));
            }
            return linkedList;
        }
        return new LinkedList();
    }

    @Override // com.byazt.p627rh.AbstractC9760t
    public List<AbstractC9761vf> getMultiBiddingEcpm() {
        if (this.f41333vf != null) {
            LinkedList linkedList = new LinkedList();
            for (int i = 0; i < this.f41333vf.mo27496t().size(); i++) {
                linkedList.add(new C7684mj(this.f41333vf.mo27496t().get(i)));
            }
            return linkedList;
        }
        return new LinkedList();
    }

    @Override // com.byazt.p627rh.AbstractC9760t
    public AbstractC9761vf getBestEcpm() {
        InterfaceC10869t interfaceC10869t = this.f41333vf;
        if (interfaceC10869t != null) {
            return new C7684mj(interfaceC10869t.mo27493dt());
        }
        return new C7684mj(null);
    }

    @Override // com.byazt.p627rh.AbstractC9760t
    public List<AbstractC9761vf> getCacheList() {
        if (this.f41333vf != null) {
            LinkedList linkedList = new LinkedList();
            for (int i = 0; i < this.f41333vf.mo27494i().size(); i++) {
                linkedList.add(new C7684mj(this.f41333vf.mo27494i().get(i)));
            }
            return linkedList;
        }
        return new LinkedList();
    }

    @Override // com.byazt.p627rh.AbstractC9760t
    public AbstractC9761vf getShowEcpm() {
        InterfaceC10869t interfaceC10869t = this.f41333vf;
        if (interfaceC10869t != null) {
            return new C7684mj(interfaceC10869t.mo27498w());
        }
        return new C7684mj(null);
    }
}
