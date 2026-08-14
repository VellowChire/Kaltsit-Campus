package com.taobao.phenix.intf.event;

import com.taobao.phenix.intf.PhenixTicket;

/* JADX INFO: loaded from: classes6.dex */
public class ProgressPhenixEvent extends PhenixEvent {
    public final float mProgress;

    public ProgressPhenixEvent(PhenixTicket phenixTicket, float f) {
        super(phenixTicket);
        this.mProgress = f;
    }
}
