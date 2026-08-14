package com.taobao.android.preview;

import com.taobao.android.dinamicx.DXAbsEventHandler;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.event.DXEvent;

/* JADX INFO: loaded from: classes6.dex */
public class DXShowDXPreviewUrlEventHandler extends DXAbsEventHandler {
    public static final long DX_EVENT_SHOWDXPREVIEWURL = -30371891499298942L;

    @Override // com.taobao.android.dinamicx.DXAbsEventHandler, com.taobao.android.dinamicx.IDXEventHandler
    public void prepareBindEventWithArgs(Object[] objArr, DXRuntimeContext dXRuntimeContext) {
    }

    @Override // com.taobao.android.dinamicx.DXAbsEventHandler, com.taobao.android.dinamicx.IDXEventHandler
    public void handleEvent(DXEvent dXEvent, Object[] objArr, DXRuntimeContext dXRuntimeContext) {
        if (objArr == null || objArr.length == 0) {
            return;
        }
        DXPreviewUtil.showPreview(dXRuntimeContext.getContext(), (String) objArr[0]);
    }
}
