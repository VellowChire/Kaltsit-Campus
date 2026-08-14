package com.taobao.android.ultron.message;

import com.alibaba.fastjson.JSONObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class MessageChannel {
    private final String channelId;
    private JSONObject extParams;
    private final MessageManager messageManager;
    private final List<MessageChannel> observers = new ArrayList();

    public void onMessage(Object obj) {
    }

    public MessageChannel(String str, MessageManager messageManager) {
        this.messageManager = messageManager;
        this.channelId = str;
    }

    public MessageManager getMessageManager() {
        return this.messageManager;
    }

    public String getChannelId() {
        return this.channelId;
    }

    public JSONObject getExtParams() {
        return this.extParams;
    }

    public synchronized void addObserver(MessageChannel messageChannel) {
        if (messageChannel != null) {
            this.observers.add(messageChannel);
        }
    }

    public synchronized void removeObserver(MessageChannel messageChannel) {
        if (messageChannel != null) {
            this.observers.remove(messageChannel);
        }
    }

    public void postMessage(String str, Object obj) {
        this.messageManager.postMessage(str, obj);
    }

    public void postNotification(Object obj) {
        Iterator<MessageChannel> it = this.observers.iterator();
        while (it.hasNext()) {
            postMessage(it.next().channelId, obj);
        }
    }

    public void close() {
        this.messageManager.unregisterChannel(this);
    }
}
