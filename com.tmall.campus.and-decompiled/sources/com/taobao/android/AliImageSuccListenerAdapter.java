package com.taobao.android;

import com.taobao.phenix.intf.event.IPhenixListener;
import com.taobao.phenix.intf.event.SuccPhenixEvent;

/* JADX INFO: loaded from: classes6.dex */
class AliImageSuccListenerAdapter implements IPhenixListener<SuccPhenixEvent> {
    private final AliImageListener<AliImageSuccEvent> mAliImageListener;

    public AliImageSuccListenerAdapter(AliImageListener<AliImageSuccEvent> aliImageListener) {
        if (aliImageListener == null) {
            throw new IllegalArgumentException("aliImageListener must not be null.");
        }
        this.mAliImageListener = aliImageListener;
    }

    @Override // com.taobao.phenix.intf.event.IPhenixListener
    public boolean onHappen(SuccPhenixEvent paramT) {
        return this.mAliImageListener.onHappen(new SuccPhenixEventAdapter(paramT));
    }
}
