package com.taobao.phenix.intf.event;

import com.taobao.phenix.intf.event.PhenixEvent;

/* JADX INFO: loaded from: classes6.dex */
public interface IPhenixListener<T extends PhenixEvent> {
    boolean onHappen(T t);
}
