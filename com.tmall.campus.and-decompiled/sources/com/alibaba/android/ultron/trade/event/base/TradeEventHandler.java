package com.alibaba.android.ultron.trade.event.base;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.android.ultron.trade.data.TradeDataSource;
import com.alibaba.android.ultron.trade.presenter.IPresenter;
import com.alibaba.android.ultron.trade.utils.UMLLUtil;
import com.alibaba.android.ultron.trade.utils.UmbrellaUtils;
import com.alibaba.android.ultron.vfw.event.OnDynamicEventListener;
import com.taobao.android.dinamicx.widget.XQRichTextView;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.common.model.IDMEvent;
import com.taobao.android.ultron.common.utils.UnifyLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class TradeEventHandler implements OnDynamicEventListener {
    public IDMComponent mAutoJumpComponent;
    public String mAutoJumpTriggerArea;
    public Context mContext;
    public TradeEvent mCurrentEvent;
    public boolean mDestroyed = false;
    public Map<String, List<ISubscriber>> mEventSubscribers = new HashMap();
    public IPresenter mPresenter;

    public TradeEventHandler(IPresenter iPresenter) {
        if (iPresenter == null) {
            throw new IllegalArgumentException("presenter can not be null");
        }
        this.mPresenter = iPresenter;
        this.mContext = iPresenter.getContext();
    }

    private List<ISubscriber> getSubscriberList(String str) {
        List<ISubscriber> list = this.mEventSubscribers.get(str);
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        this.mEventSubscribers.put(str, arrayList);
        return arrayList;
    }

    public void addSubscriber(String str, ISubscriber iSubscriber) {
        if (str == null || iSubscriber == null) {
            return;
        }
        List<ISubscriber> subscriberList = getSubscriberList(str);
        if (subscriberList.contains(iSubscriber)) {
            return;
        }
        subscriberList.add(iSubscriber);
    }

    public void replaceSubscriber(String str, ISubscriber iSubscriber) {
        if (str == null || iSubscriber == null) {
            return;
        }
        List<ISubscriber> subscriberList = getSubscriberList(str);
        subscriberList.clear();
        subscriberList.add(iSubscriber);
    }

    public TradeEvent buildTradeEvent() {
        return new TradeEvent().setContext(this.mContext).setPresenter(this.mPresenter);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    @Override // com.alibaba.android.ultron.vfw.event.OnDynamicEventListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onReceiveEvent(View view, String str, Object obj, Object obj2, Object obj3, ArrayList arrayList) {
        Object obj4;
        UMLLUtil.logUIEventAliUmbrellaUIEventTouch("defaultTrade", null, obj);
        if (obj instanceof List) {
            List list = (List) obj;
            if (!list.isEmpty()) {
                obj4 = list.get(0);
            } else if (obj instanceof String) {
                obj4 = obj;
            } else if (obj instanceof Object[]) {
                Object[] objArr = (Object[]) obj;
                obj4 = objArr.length > 0 ? objArr[0] : null;
            }
        }
        if ((obj4 instanceof String) && (obj3 instanceof Map) && view != null) {
            Object obj5 = ((Map) obj3).get("DinamicXComponent");
            if (!(obj5 instanceof IDMComponent)) {
                UnifyLog.m78505e("TradeEventHandler", "eventmap is null");
                return;
            }
            IDMComponent iDMComponent = (IDMComponent) obj5;
            int status = iDMComponent.getStatus();
            UnifyLog.m78505e("TradeEventHandler", "onReceiveEvent", "component", iDMComponent.getType(), iDMComponent.getTag(), "status:", String.valueOf(status));
            List<IDMEvent> list2 = iDMComponent.getEventMap() != null ? iDMComponent.getEventMap().get((String) obj4) : null;
            if (status == 1) {
                return;
            }
            UmbrellaUtils.logUIAction(str, obj, obj2, arrayList);
            if (list2 == null) {
                UnifyLog.m78505e("TradeEventHandler", "send event directly: ", String.valueOf(obj4));
                TradeEvent eventType = buildTradeEvent().setEventType(String.valueOf(obj4));
                eventType.setExtraData("viewParams", arrayList);
                eventType.setExtraData("extraParams", obj);
                eventType.setComponent(iDMComponent);
                eventType.setTriggerArea((String) obj4);
                eventType.setEventParams(null);
                dispatchEvent(eventType);
                return;
            }
            for (int i = 0; i < list2.size(); i++) {
                IDMEvent iDMEvent = list2.get(i);
                if (iDMEvent != null) {
                    String type = iDMEvent.getType();
                    UnifyLog.m78505e("TradeEventHandler", "onReceiveEvent", "eventType", type);
                    if (!TextUtils.isEmpty(type)) {
                        TradeEvent eventType2 = buildTradeEvent().setEventType(type);
                        eventType2.setExtraData("viewParams", arrayList);
                        eventType2.setExtraData("extraParams", obj);
                        eventType2.setComponent(iDMComponent);
                        eventType2.setTriggerArea((String) obj4);
                        eventType2.setEventParams(iDMEvent);
                        dispatchEvent(eventType2);
                    }
                }
            }
        }
    }

    public void dispatchEvent(TradeEvent tradeEvent) {
        String eventType = tradeEvent.getEventType();
        if (eventType == null || this.mDestroyed) {
            return;
        }
        UMLLUtil.logInfoUltronPostEvent(tradeEvent);
        List<ISubscriber> list = this.mEventSubscribers.get(eventType);
        if (list == null) {
            UnifyLog.m78505e("TradeEventHandler", "事件未找到", eventType);
            UMLLUtil.logErrorUltronEvent(tradeEvent);
            return;
        }
        for (ISubscriber iSubscriber : list) {
            if (iSubscriber != null) {
                iSubscriber.handleEvent(tradeEvent);
            }
        }
    }

    public void handleActivityResult(int i, int i2, Intent intent) {
        TradeEvent tradeEvent = this.mCurrentEvent;
        if (tradeEvent != null && XQRichTextView.E_OPEN_URL.equalsIgnoreCase(tradeEvent.getEventType())) {
            dispatchEvent(buildTradeEvent().setEventType("openUrlResult").setComponent(tradeEvent.getComponent()).setExtraData("activityRequestCode", Integer.valueOf(i)).setExtraData("activityResultCode", Integer.valueOf(i2)).setExtraData("activityResultData", intent).setExtraData("openUrlEvent", tradeEvent));
        } else if (tradeEvent != null && "autoJumpOpenUrl".equalsIgnoreCase(tradeEvent.getEventType())) {
            dispatchEvent(buildTradeEvent().setEventType("autoJumpOpenUrlResult").setComponent(tradeEvent.getComponent()).setExtraData("activityRequestCode", Integer.valueOf(i)).setExtraData("activityResultCode", Integer.valueOf(i2)).setExtraData("activityResultData", intent).setExtraData("openUrlEvent", tradeEvent));
        }
        destroyCurrentEvent();
    }

    public void setCurrentEvent(TradeEvent tradeEvent) {
        this.mCurrentEvent = tradeEvent;
    }

    public TradeEvent getCurrentEvent() {
        return this.mCurrentEvent;
    }

    public void destroyCurrentEvent() {
        this.mCurrentEvent = null;
    }

    public void setCurrentAutoJump(IDMComponent iDMComponent, String str) {
        this.mAutoJumpComponent = iDMComponent;
        this.mAutoJumpTriggerArea = str;
    }

    public void checkNeedAutoJump(TradeDataSource tradeDataSource) {
        if (this.mAutoJumpComponent == null || this.mAutoJumpTriggerArea == null || tradeDataSource == null || tradeDataSource.getBody() == null) {
            return;
        }
        for (IDMComponent iDMComponent : tradeDataSource.getBody()) {
            if (iDMComponent != null && iDMComponent.getKey() != null && iDMComponent.getKey().equals(this.mAutoJumpComponent.getKey())) {
                autoJump(iDMComponent);
                return;
            }
        }
    }

    public final void autoJump(IDMComponent iDMComponent) {
        Map<String, List<IDMEvent>> eventMap;
        if (iDMComponent == null || (eventMap = iDMComponent.getEventMap()) == null) {
            return;
        }
        IDMEvent iDMEvent = null;
        for (IDMEvent iDMEvent2 : eventMap.get(this.mAutoJumpTriggerArea)) {
            if (iDMEvent2 != null && "autoJumpOpenUrl".equals(iDMEvent2.getType())) {
                iDMEvent = iDMEvent2;
            }
        }
        if (iDMEvent == null) {
            return;
        }
        TradeEvent component = buildTradeEvent().setEventType("autoJumpOpenUrl").setExtraData("autoJump", "true").setEventParams(iDMEvent).setComponent(iDMComponent);
        component.setTriggerArea(this.mAutoJumpTriggerArea);
        dispatchEvent(component);
        this.mAutoJumpComponent = null;
        this.mAutoJumpTriggerArea = null;
    }
}
