package com.byazt.p396gr;

import com.byazt.fim.C7778w;
import com.byazt.p627rh.AbstractC9756a;
import com.byazt.p627rh.AbstractC9758i;
import com.byazt.p627rh.AbstractC9761vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.gr.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 753, 15})
public class C8052t extends AbstractC9758i {
    @Override // com.byazt.p627rh.AbstractC9758i
    public boolean hasDislike() {
        return false;
    }

    @Override // com.byazt.p627rh.AbstractC9758i
    public boolean isExpress() {
        return false;
    }

    @Override // com.byazt.p627rh.AbstractC9760t
    public boolean isReady() {
        return true;
    }

    @Override // com.byazt.p627rh.AbstractC9758i
    public void onPause() {
    }

    @Override // com.byazt.p627rh.AbstractC9758i
    public void onResume() {
    }

    @Override // com.byazt.p627rh.AbstractC9758i
    public void setShakeViewListener(C7778w c7778w) {
    }

    @Override // com.byazt.p627rh.AbstractC9758i
    public void setUseCustomVideo(boolean z) {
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
