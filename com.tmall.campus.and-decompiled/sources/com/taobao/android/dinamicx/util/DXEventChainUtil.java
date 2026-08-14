package com.taobao.android.dinamicx.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.eventchain.DXEventChainExpressionSourceContext;
import com.taobao.android.dinamicx.eventchain.DXEventChainManager;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.widget.DXWidgetNode;

/* JADX INFO: loaded from: classes6.dex */
public class DXEventChainUtil {
    public static void cancelOldWidgetEventChain(@NonNull DXWidgetNode dXWidgetNode, @Nullable DXWidgetNode dXWidgetNode2) {
        if (dXWidgetNode2 == null || dXWidgetNode == dXWidgetNode2 || dXWidgetNode2.getAutoId() != dXWidgetNode.getAutoId()) {
            return;
        }
        cancelEventChainByWidgetNode(dXWidgetNode);
    }

    public static void cancelEventChainByWidgetNode(@Nullable DXWidgetNode dXWidgetNode) {
        DinamicXEngine engine;
        DXEventChainManager eventChainManager;
        if (dXWidgetNode == null || (engine = dXWidgetNode.getEngine()) == null || (eventChainManager = engine.getEventChainManager()) == null) {
            return;
        }
        eventChainManager.cancelEventChainByWidgetNode(dXWidgetNode);
    }

    public static boolean isEventCanceled(@NonNull DXWidgetNode dXWidgetNode, @NonNull DXEvent dXEvent) {
        DXEventChainExpressionSourceContext eventChainExpressionSourceContext;
        DXRuntimeContext dXRuntimeContext = dXWidgetNode.getDXRuntimeContext();
        if (dXRuntimeContext == null || (eventChainExpressionSourceContext = dXRuntimeContext.getEventChainExpressionSourceContext()) == null) {
            return false;
        }
        boolean zIsCancel = eventChainExpressionSourceContext.isCancel();
        if (zIsCancel && DinamicXEngine.isDebug()) {
            DXLog.m78477e("EventChainCancel", "RL onEvent cancel by eventChain: " + dXEvent.getEventId());
        }
        return zIsCancel;
    }
}
