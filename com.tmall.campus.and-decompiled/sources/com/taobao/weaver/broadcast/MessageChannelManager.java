package com.taobao.weaver.broadcast;

import android.content.Context;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public class MessageChannelManager {
    public static MessageChannelManager mInstance;
    public static final Object mLock = new Object();
    public Context context;
    public final HashMap<String, ArrayList<WeakReference<MessageChannel>>> mReceivers = new HashMap<>();

    public MessageChannelManager(Context context) {
        this.context = context;
    }

    public static MessageChannelManager getInstance(Context context) {
        if (mInstance == null) {
            synchronized (mLock) {
                try {
                    if (mInstance == null) {
                        mInstance = new MessageChannelManager(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return mInstance;
    }

    public void register(MessageChannel messageChannel) {
        synchronized (this.mReceivers) {
            try {
                if (messageChannel == null) {
                    return;
                }
                ArrayList<WeakReference<MessageChannel>> arrayList = this.mReceivers.get(messageChannel.getChannel());
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.mReceivers.put(messageChannel.getChannel(), arrayList);
                }
                arrayList.add(new WeakReference<>(messageChannel));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void unregister(MessageChannel messageChannel) {
        synchronized (this.mReceivers) {
            try {
                if (messageChannel == null) {
                    return;
                }
                ArrayList<WeakReference<MessageChannel>> arrayList = this.mReceivers.get(messageChannel.getChannel());
                if (arrayList == null) {
                    return;
                }
                Iterator<WeakReference<MessageChannel>> it = arrayList.iterator();
                while (it.hasNext()) {
                    MessageChannel messageChannel2 = it.next().get();
                    if (messageChannel2 == null || messageChannel2 == messageChannel) {
                        it.remove();
                    }
                }
                if (arrayList.size() == 0) {
                    this.mReceivers.remove(messageChannel.getChannel());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void postMessage(MessageChannel messageChannel, Object obj) {
        synchronized (this.mReceivers) {
            try {
                if (messageChannel == null) {
                    return;
                }
                ArrayList<WeakReference<MessageChannel>> arrayList = this.mReceivers.get(messageChannel.getChannel());
                if (arrayList == null) {
                    return;
                }
                try {
                    Iterator<WeakReference<MessageChannel>> it = arrayList.iterator();
                    while (it.hasNext()) {
                        MessageChannel messageChannel2 = it.next().get();
                        if (messageChannel2 != null && messageChannel2 != messageChannel) {
                            messageChannel2.onMessage(obj);
                        }
                    }
                } catch (Exception e) {
                    Log.e("MessageChannelManager", e.getMessage());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
