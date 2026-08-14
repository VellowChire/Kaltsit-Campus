package com.alibaba.android.ultron.trade.utils;

import com.alibaba.android.ultron.trade.event.base.TradeEvent;
import com.alibaba.android.umbrella.export.UmbrellaServiceFetcher;
import com.alibaba.android.umbrella.link.UMLinkLogInterface;
import com.alibaba.android.umbrella.link.export.UMUserData;
import com.taobao.android.ultron.common.utils.UnifyLog;
import com.taobao.android.ultron.utils.UMLLUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class UMLLUtil {
    public static final UMLinkLogInterface sUmbrella = UmbrellaServiceFetcher.getUmbrella();

    public static void logInfoUltronPostEvent(TradeEvent tradeEvent) {
        if (tradeEvent == null) {
            return;
        }
        try {
            HashMap map = new HashMap(2);
            map.put("eventId", tradeEvent.getEventType());
            map.put("params", tradeEvent.getEventParams());
            sUmbrella.logInfo("defaultTrade", "", "ultron_postEvent", null, UMLLUtils.CONTAINER_DIM_MAP, UMUserData.fromMap(map));
        } catch (Throwable th) {
            UnifyLog.m78505e("UMLLUtil", "logMtopReq", th.getMessage());
        }
    }

    public static void logUIEventAliUmbrellaUIEventTouch(String str, String str2, Object obj) {
        if (str2 == null) {
            str2 = "";
        }
        try {
            sUmbrella.logUIAction(str, str2, null, 0, "", "", "", UMLLUtils.CONTAINER_TAG_MAP, UMUserData.fromArg("data", obj));
        } catch (Throwable th) {
            UnifyLog.m78505e("UMLLUtil", "logMtopReq", th.getMessage());
        }
    }

    public static void logErrorUltronEvent(TradeEvent tradeEvent) {
        if (tradeEvent == null) {
            return;
        }
        try {
            HashMap map = new HashMap(2);
            map.put("eventId", tradeEvent.getEventType());
            map.put("params", tradeEvent.getEventParams());
            sUmbrella.logError("defaultTrade", "", "ultron_event", null, "F_ULTRON_EVENT_10001", "找不到事件处理器", UMLLUtils.CONTAINER_DIM_MAP, UMUserData.fromMap(map));
        } catch (Throwable th) {
            UnifyLog.m78505e("UMLLUtil", "logMtopReq", th.getMessage());
        }
    }
}
