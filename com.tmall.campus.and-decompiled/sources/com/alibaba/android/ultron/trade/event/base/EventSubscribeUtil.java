package com.alibaba.android.ultron.trade.event.base;

import com.alibaba.android.ultron.trade.event.AutoJumpOpenUrlResultSubscriber;
import com.alibaba.android.ultron.trade.event.AutoJumpOpenUrlSubscriber;
import com.alibaba.android.ultron.trade.event.ClosePopupWindowSubscriber;
import com.alibaba.android.ultron.trade.event.ConfirmPopupWindowSubscriber;
import com.alibaba.android.ultron.trade.event.ConfirmSimplePopupSubscriber;
import com.alibaba.android.ultron.trade.event.InputSubscriber;
import com.alibaba.android.ultron.trade.event.OpenPopupWindowSubscriber;
import com.alibaba.android.ultron.trade.event.OpenSimpleGroupPopupSubscriber;
import com.alibaba.android.ultron.trade.event.OpenSimplePopupSubscriber;
import com.alibaba.android.ultron.trade.event.OpenUrlResultSubscriber;
import com.alibaba.android.ultron.trade.event.OpenUrlSubscriber;
import com.alibaba.android.ultron.trade.event.PopupSelectSubscriber;
import com.alibaba.android.ultron.trade.event.SelectSubscriber;
import com.alibaba.android.ultron.trade.event.UserTrackSubscriber;
import com.alibaba.android.ultron.trade.event.common.CommonPostMessageSubscriber;
import com.alibaba.android.ultron.trade.event.common.CommonRouterEventSubscriber;
import com.taobao.android.dinamicx.widget.XQRichTextView;
import com.taobao.android.weex_ability.WXUserTrackModule;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class EventSubscribeUtil {
    public static Map<String, Class<? extends ISubscriber>> sSubscriberMap;

    static {
        HashMap map = new HashMap();
        sSubscriberMap = map;
        map.put(XQRichTextView.E_OPEN_URL, OpenUrlSubscriber.class);
        sSubscriberMap.put("openUrlResult", OpenUrlResultSubscriber.class);
        sSubscriberMap.put("openPopupWindow", OpenPopupWindowSubscriber.class);
        sSubscriberMap.put("select", SelectSubscriber.class);
        sSubscriberMap.put("input", InputSubscriber.class);
        sSubscriberMap.put("closePopupWindow", ClosePopupWindowSubscriber.class);
        sSubscriberMap.put("confirmPopupWindow", ConfirmPopupWindowSubscriber.class);
        sSubscriberMap.put("autoJumpOpenUrl", AutoJumpOpenUrlSubscriber.class);
        sSubscriberMap.put("autoJumpOpenUrlResult", AutoJumpOpenUrlResultSubscriber.class);
        sSubscriberMap.put(WXUserTrackModule.NAME, UserTrackSubscriber.class);
        sSubscriberMap.put("openSimplePopup", OpenSimplePopupSubscriber.class);
        sSubscriberMap.put("openSimpleGroupPopup", OpenSimpleGroupPopupSubscriber.class);
        sSubscriberMap.put("popupSelect", PopupSelectSubscriber.class);
        sSubscriberMap.put("confirmSimplePopup", ConfirmSimplePopupSubscriber.class);
        sSubscriberMap.put("routerEvent", CommonRouterEventSubscriber.class);
        sSubscriberMap.put("postMessage", CommonPostMessageSubscriber.class);
    }

    public static Map<String, Class<? extends ISubscriber>> getEventsToSubscribe() {
        return sSubscriberMap;
    }
}
