package com.taobao.monitor.impl.trace;

import com.taobao.monitor.impl.trace.AbsDispatcher;

/* JADX INFO: loaded from: classes6.dex */
public class ImageStageDispatcher extends AbsDispatcher<IImageStageListener> {

    public interface IImageStageListener {
        void onImageStage(int i);
    }

    public void dispatchImageStage(final int i) {
        foreach(new AbsDispatcher.ListenerCaller<IImageStageListener>() { // from class: com.taobao.monitor.impl.trace.ImageStageDispatcher.1
            @Override // com.taobao.monitor.impl.trace.AbsDispatcher.ListenerCaller
            public void callListener(IImageStageListener iImageStageListener) {
                iImageStageListener.onImageStage(i);
            }
        });
    }
}
