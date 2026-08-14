package com.taobao.application.common.impl;

import com.taobao.application.common.IBlockListener;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class BlockListenerGroup extends BaseListenerGroup<IBlockListener> implements IBlockListener {
    @Override // com.taobao.application.common.IBlockListener
    public void onBlock(final Map<String, Object> map) {
        innerRunnable(new Runnable() { // from class: com.taobao.application.common.impl.BlockListenerGroup.1
            @Override // java.lang.Runnable
            public void run() {
                Iterator it = BlockListenerGroup.this.listeners.iterator();
                while (it.hasNext()) {
                    ((IBlockListener) it.next()).onBlock(map);
                }
            }
        });
    }

    @Override // com.taobao.application.common.impl.BaseListenerGroup
    public void innerRunnable(Runnable runnable) {
        ApmImpl.instance().secHandler(runnable);
    }
}
