package com.taobao.android.dinamicx;

import com.taobao.android.dinamicx.expression.event.DXEvent;

/* JADX INFO: loaded from: classes6.dex */
public interface IDXEventHandler {
    void handleEvent(DXEvent dXEvent, Object[] objArr, DXRuntimeContext dXRuntimeContext);

    void prepareBindEventWithArgs(Object[] objArr, DXRuntimeContext dXRuntimeContext);
}
