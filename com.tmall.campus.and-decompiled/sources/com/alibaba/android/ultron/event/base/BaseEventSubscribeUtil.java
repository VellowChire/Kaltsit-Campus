package com.alibaba.android.ultron.event.base;

import com.alibaba.android.ultron.event.AsyncRefreshSubscriber;
import com.alibaba.android.ultron.event.CommonDismissPopSubscriber;
import com.alibaba.android.ultron.event.CommonHideLoadingSubscriber;
import com.alibaba.android.ultron.event.CommonPopSelectSubscriber;
import com.alibaba.android.ultron.event.CommonPostMessageSubscriber;
import com.alibaba.android.ultron.event.CommonRequestSubscriber;
import com.alibaba.android.ultron.event.CommonRouterEventSubscriber;
import com.alibaba.android.ultron.event.CommonServerEventSubscriber;
import com.alibaba.android.ultron.event.CommonShowLoadingSubscriber;
import com.alibaba.android.ultron.event.CommonToastSubscriber;
import com.alibaba.android.ultron.event.OpenUrlResultSubscriber;
import com.alibaba.android.ultron.event.OpenUrlSubscriber;
import com.alibaba.android.ultron.event.UserTrackSubscriber;
import com.taobao.android.dinamicx.widget.XQRichTextView;
import com.taobao.android.weex_ability.WXUserTrackModule;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class BaseEventSubscribeUtil {
    public static Map<String, Class<? extends ISubscriber>> sSubscriberMap;

    static {
        HashMap map = new HashMap();
        sSubscriberMap = map;
        map.put(XQRichTextView.E_OPEN_URL, OpenUrlSubscriber.class);
        sSubscriberMap.put("openUrlResult", OpenUrlResultSubscriber.class);
        sSubscriberMap.put(WXUserTrackModule.NAME, UserTrackSubscriber.class);
        sSubscriberMap.put("asyncRefresh", AsyncRefreshSubscriber.class);
        sSubscriberMap.put("request", CommonRequestSubscriber.class);
        sSubscriberMap.put("toast", CommonToastSubscriber.class);
        sSubscriberMap.put("popupSelect", CommonPopSelectSubscriber.class);
        sSubscriberMap.put("show_loading", CommonShowLoadingSubscriber.class);
        sSubscriberMap.put("hide_loading", CommonHideLoadingSubscriber.class);
        sSubscriberMap.put("dismissPop", CommonDismissPopSubscriber.class);
        sSubscriberMap.put("serverEvent", CommonServerEventSubscriber.class);
        sSubscriberMap.put("routerEvent", CommonRouterEventSubscriber.class);
        sSubscriberMap.put("postMessage", CommonPostMessageSubscriber.class);
    }

    public static Map<String, Class<? extends ISubscriber>> getEventsToSubscribe() {
        return sSubscriberMap;
    }
}
