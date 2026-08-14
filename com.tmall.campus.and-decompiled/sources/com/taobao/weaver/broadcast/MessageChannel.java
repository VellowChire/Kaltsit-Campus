package com.taobao.weaver.broadcast;

import android.content.Context;

/* JADX INFO: loaded from: classes7.dex */
public class MessageChannel {
    public MessageCallback callback;
    public final String channel;
    public final Context context;
    public boolean openState = true;

    public MessageChannel(Context context, String str, MessageCallback messageCallback) {
        this.context = context;
        this.channel = str;
        this.callback = messageCallback;
        MessageChannelManager.getInstance(context).register(this);
    }

    public void postMessage(Object obj) {
        MessageChannelManager.getInstance(this.context).postMessage(this, obj);
    }

    public final void onMessage(Object obj) {
        MessageCallback messageCallback = this.callback;
        if (messageCallback != null) {
            messageCallback.onMessage(obj);
        }
    }

    public String getChannel() {
        return this.channel;
    }

    public void setCallback(MessageCallback messageCallback) {
        this.callback = messageCallback;
    }

    public void finalize() throws Throwable {
        close();
        super.finalize();
    }

    public void close() {
        if (this.openState) {
            MessageChannelManager.getInstance(this.context).unregister(this);
            this.openState = false;
        }
    }
}
