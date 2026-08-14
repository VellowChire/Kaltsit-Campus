package com.taobao.android;

import android.graphics.drawable.BitmapDrawable;
import com.taobao.phenix.intf.event.SuccPhenixEvent;

/* JADX INFO: loaded from: classes6.dex */
public class SuccPhenixEventAdapter implements AliImageSuccEvent {
    private final SuccPhenixEvent mSuccPhenixEvent;

    public SuccPhenixEventAdapter(SuccPhenixEvent succPhenixEvent) {
        this.mSuccPhenixEvent = succPhenixEvent;
    }

    @Override // com.taobao.android.AliImageSuccEvent
    public BitmapDrawable getDrawable() {
        return this.mSuccPhenixEvent.getDrawable();
    }
}
