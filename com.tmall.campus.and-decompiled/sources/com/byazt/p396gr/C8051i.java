package com.byazt.p396gr;

import com.byazt.p627rh.AbstractC9756a;
import com.byazt.p627rh.AbstractC9759mj;
import com.byazt.p627rh.AbstractC9761vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.gr.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 753, 73})
public class C8051i extends AbstractC9759mj {
    @Override // com.byazt.p627rh.AbstractC9759mj
    public void destroy() {
    }

    @Override // com.byazt.p627rh.AbstractC9760t
    public boolean isReady() {
        return true;
    }

    @Override // com.byazt.p627rh.AbstractC9760t
    public List<AbstractC9756a> getAdLoadInfo() {
        return new LinkedList();
    }

    @Override // com.byazt.p627rh.AbstractC9760t
    public List<AbstractC9761vf> getMultiBiddingEcpm() {
        return new LinkedList();
    }

    @Override // com.byazt.p627rh.AbstractC9760t
    public C8053vf getBestEcpm() {
        return new C8053vf();
    }

    @Override // com.byazt.p627rh.AbstractC9760t
    public List<AbstractC9761vf> getCacheList() {
        return new LinkedList();
    }

    @Override // com.byazt.p627rh.AbstractC9760t
    public C8053vf getShowEcpm() {
        return new C8053vf();
    }
}
