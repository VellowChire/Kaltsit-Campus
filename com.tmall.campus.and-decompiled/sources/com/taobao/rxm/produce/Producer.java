package com.taobao.rxm.produce;

import com.taobao.rxm.consume.Consumer;

/* JADX INFO: loaded from: classes6.dex */
public interface Producer<OUT, CONTEXT> {
    void produceResults(Consumer<OUT, CONTEXT> consumer);
}
