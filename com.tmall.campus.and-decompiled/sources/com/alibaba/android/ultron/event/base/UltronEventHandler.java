package com.alibaba.android.ultron.event.base;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.android.ultron.vfw.event.OnDynamicEventListener;
import com.alibaba.android.ultron.vfw.instance.IUltronInstance;
import com.alibaba.android.ultron.vfw.util.UMLLUtil;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.common.model.IDMEvent;
import com.taobao.android.ultron.common.utils.UnifyLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class UltronEventHandler implements OnDynamicEventListener {
    public Context mContext;
    public UltronEvent mCurrentEvent;
    public boolean mDestroyed = false;
    public Map<String, List<ISubscriber>> mEventSubscribers = new HashMap();
    public IUltronInstance mInstance;

    public UltronEventHandler(IUltronInstance iUltronInstance) {
        if (iUltronInstance == null) {
            throw new IllegalArgumentException("instance can not be null");
        }
        this.mInstance = iUltronInstance;
        this.mContext = iUltronInstance.getContext();
    }

    public final List<ISubscriber> getSubscriberList(String str) {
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

    public UltronEvent buildUltronEvent() {
        return new UltronEvent().setContext(this.mContext).setUltronInstance(this.mInstance);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0025  */
    @Override // com.alibaba.android.ultron.vfw.event.OnDynamicEventListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onReceiveEvent(View view, String str, Object obj, Object obj2, Object obj3, ArrayList arrayList) {
        Object obj4;
        List<IDMEvent> list;
        int i;
        UltronEventHandler ultronEventHandler;
        UltronEventHandler ultronEventHandler2 = this;
        UMLLUtil.logUIEventAliUmbrellaUIEventTouch(ultronEventHandler2.mInstance.getBizName(), null, obj);
        int i2 = 0;
        if (obj instanceof List) {
            List list2 = (List) obj;
            if (!list2.isEmpty()) {
                obj4 = list2.get(0);
            } else if (obj instanceof String) {
                obj4 = obj;
            } else if (obj instanceof Object[]) {
                Object[] objArr = (Object[]) obj;
                obj4 = objArr.length > 0 ? objArr[0] : null;
            }
        }
        if ((obj4 instanceof String) && (obj3 instanceof Map) && view != null) {
            Map map = (Map) obj3;
            Object obj5 = map.get("DinamicXComponent");
            Object obj6 = map.get("triggerViewHolder");
            if (!(obj5 instanceof IDMComponent)) {
                UnifyLog.m78505e("UltronEventHandler", "oComponent is null");
                return;
            }
            IDMComponent iDMComponent = (IDMComponent) obj5;
            int status = iDMComponent.getStatus();
            UnifyLog.m78505e("UltronEventHandler", "onReceiveEvent", "component", iDMComponent.getType(), iDMComponent.getTag(), "status:", String.valueOf(status));
            List<IDMEvent> list3 = iDMComponent.getEventMap() != null ? iDMComponent.getEventMap().get((String) obj4) : null;
            if (status == 1) {
                return;
            }
            if (list3 == null) {
                UnifyLog.m78505e("UltronEventHandler", "send event directly: ", String.valueOf(obj4));
                UltronEvent eventType = buildUltronEvent().setEventType(String.valueOf(obj4));
                eventType.setExtraData("viewParams", arrayList);
                eventType.setExtraData("extraParams", obj);
                eventType.setExtraData("bizParams", map.get("bizParams"));
                eventType.setExtraData("DXEvent", map.get("DXEvent"));
                eventType.setExtraData("triggerViewHolder", obj6);
                eventType.setComponent(iDMComponent);
                eventType.setTriggerArea((String) obj4);
                eventType.setEventParams(null);
                ultronEventHandler2.dispatchEvent(eventType);
                return;
            }
            while (i2 < list3.size()) {
                IDMEvent iDMEvent = list3.get(i2);
                if (iDMEvent == null) {
                    ultronEventHandler = ultronEventHandler2;
                    i = i2;
                    list = list3;
                } else {
                    list = list3;
                    String type = iDMEvent.getType();
                    i = i2;
                    UnifyLog.m78505e("UltronEventHandler", "onReceiveEvent", "eventType", type);
                    if (TextUtils.isEmpty(type)) {
                        ultronEventHandler = this;
                    } else {
                        UltronEvent eventType2 = buildUltronEvent().setEventType(type);
                        eventType2.setExtraData("viewParams", arrayList);
                        eventType2.setExtraData("extraParams", obj);
                        eventType2.setExtraData("bizParams", map.get("bizParams"));
                        eventType2.setExtraData("DXEvent", map.get("DXEvent"));
                        eventType2.setExtraData("triggerViewHolder", obj6);
                        eventType2.setComponent(iDMComponent);
                        eventType2.setTriggerArea((String) obj4);
                        eventType2.setEventParams(iDMEvent);
                        ultronEventHandler = this;
                        ultronEventHandler.dispatchEvent(eventType2);
                    }
                }
                i2 = i + 1;
                list3 = list;
                ultronEventHandler2 = ultronEventHandler;
            }
        }
    }

    public void dispatchEvent(UltronEvent ultronEvent) {
        UMLLUtil.logInfoUltronPostEvent(ultronEvent);
        String eventType = ultronEvent.getEventType();
        if (eventType == null || this.mDestroyed) {
            return;
        }
        List<ISubscriber> list = this.mEventSubscribers.get(eventType);
        if (list == null) {
            UnifyLog.m78505e("UltronEventHandler", "事件未找到", eventType);
            UMLLUtil.logErrorUltronEvent(ultronEvent);
            return;
        }
        for (ISubscriber iSubscriber : list) {
            if (iSubscriber != null) {
                iSubscriber.handleEvent(ultronEvent);
            }
        }
    }

    public void setCurrentEvent(UltronEvent ultronEvent) {
        this.mCurrentEvent = ultronEvent;
    }
}
