package com.beizi.fusion.asnp.adn.p237ad.model.impl.trace;

import com.beizi.fusion.AbstractC6530qn;
import com.beizi.fusion.InterfaceC6657vb;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class InitTraceModel implements InterfaceC6657vb {
    private long mInitEndTs;
    private long mInitStartTs;
    private final String mStartID;

    public InitTraceModel() {
        this.mInitStartTs = -1L;
        this.mInitEndTs = -1L;
        this.mStartID = AbstractC6530qn.m24027d();
    }

    public long getInitEndTs() {
        return this.mInitEndTs;
    }

    public long getInitStartTs() {
        return this.mInitStartTs;
    }

    public long getRoundTripTime() {
        long j = this.mInitStartTs;
        if (j == -1) {
            return 0L;
        }
        long j2 = this.mInitEndTs;
        if (j2 != -1) {
            return j2 - j;
        }
        return 0L;
    }

    public String getStartID() {
        return this.mStartID;
    }

    public void setInitEndTs(long j) {
        this.mInitEndTs = j;
    }

    public void setInitStartTs(long j) {
        this.mInitStartTs = j;
        this.mInitEndTs = -1L;
    }

    /* JADX INFO: renamed from: deepCopy, reason: merged with bridge method [inline-methods] */
    public InitTraceModel m86979deepCopy() {
        return new InitTraceModel(this);
    }

    private InitTraceModel(InitTraceModel initTraceModel) {
        this.mInitStartTs = -1L;
        this.mInitEndTs = -1L;
        this.mStartID = initTraceModel.mStartID;
        this.mInitStartTs = initTraceModel.getInitStartTs();
        this.mInitEndTs = initTraceModel.getInitEndTs();
    }
}
