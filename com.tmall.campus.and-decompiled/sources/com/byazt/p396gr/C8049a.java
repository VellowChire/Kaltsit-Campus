package com.byazt.p396gr;

import com.byazt.p627rh.AbstractC9756a;
import com.byazt.p627rh.AbstractC9757dt;
import com.byazt.p627rh.AbstractC9761vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.gr.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 753, 63})
public class C8049a extends AbstractC9757dt {
    @Override // com.byazt.p627rh.AbstractC9757dt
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
    public AbstractC9761vf getBestEcpm() {
        return new C8053vf();
    }

    @Override // com.byazt.p627rh.AbstractC9760t
    public List<AbstractC9761vf> getCacheList() {
        return new LinkedList();
    }

    @Override // com.byazt.p627rh.AbstractC9760t
    public AbstractC9761vf getShowEcpm() {
        return new C8053vf();
    }
}
