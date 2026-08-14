package com.taobao.aranger.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.Keep;
import com.taobao.aranger.ARanger;
import com.taobao.aranger.constant.Constants;
import com.taobao.aranger.intf.ProcessStateListener;
import com.taobao.aranger.logs.IPCLog;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class CallbackManager {
    public static final String TAG = "CallbackManager";
    public static volatile CallbackManager sInstance;
    public final IntentFilter intentFilter;
    public final ConcurrentHashMap<String, CallbackWrapper> mCallbackWrapperMap;
    public final CopyOnWriteArrayList<ProcessStateListener> mProcessStateListeners;
    public final ProcessStateReceiver processStateReceiver = new ProcessStateReceiver();

    public CallbackManager() {
        IntentFilter intentFilter = new IntentFilter();
        this.intentFilter = intentFilter;
        this.mCallbackWrapperMap = new ConcurrentHashMap<>();
        this.mProcessStateListeners = new CopyOnWriteArrayList<>();
        intentFilter.addAction(Constants.ACTION_CONNECT);
        intentFilter.addAction(Constants.ACTION_DISCONNECT);
    }

    public static CallbackManager getInstance() {
        if (sInstance == null) {
            synchronized (CallbackManager.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new CallbackManager();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public void addCallback(String str, Object obj, boolean z) {
        this.mCallbackWrapperMap.putIfAbsent(str, new CallbackWrapper(z, obj));
    }

    public Object getCallback(String str) {
        CallbackWrapper callbackWrapper = this.mCallbackWrapperMap.get(str);
        if (callbackWrapper == null) {
            return null;
        }
        Object obj = callbackWrapper.get();
        if (obj == null) {
            this.mCallbackWrapperMap.remove(str);
        }
        return obj;
    }

    public void removeCallback(String str) {
        this.mCallbackWrapperMap.remove(str);
    }

    public void registerProcessStateListener(ProcessStateListener processStateListener) {
        synchronized (this.mProcessStateListeners) {
            try {
                if (this.mProcessStateListeners.isEmpty()) {
                    ARanger.getContext().registerReceiver(this.processStateReceiver, this.intentFilter);
                }
                this.mProcessStateListeners.add(processStateListener);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void unRegisterProcessStateListener(ProcessStateListener processStateListener) {
        synchronized (this.mProcessStateListeners) {
            try {
                this.mProcessStateListeners.remove(processStateListener);
                if (this.mProcessStateListeners.isEmpty()) {
                    ARanger.getContext().unregisterReceiver(this.processStateReceiver);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static class CallbackWrapper {
        public final Object mCallback;

        public CallbackWrapper(boolean z, Object obj) {
            if (z) {
                this.mCallback = new WeakReference(obj);
            } else {
                this.mCallback = obj;
            }
        }

        public Object get() {
            Object obj = this.mCallback;
            return obj instanceof WeakReference ? ((WeakReference) obj).get() : obj;
        }
    }

    @Keep
    public class ProcessStateReceiver extends BroadcastReceiver {
        private ProcessStateReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        @Keep
        public void onReceive(Context context, Intent intent) {
            String stringExtra = intent.getStringExtra(Constants.PARAM_PROCESS_NAME);
            if (Constants.ACTION_DISCONNECT.equals(intent.getAction())) {
                Iterator it = CallbackManager.this.mProcessStateListeners.iterator();
                while (it.hasNext()) {
                    try {
                        ((ProcessStateListener) it.next()).onProcessStop(stringExtra);
                    } catch (Throwable th) {
                        IPCLog.m78545e(CallbackManager.TAG, "[onReceive][onProcessStop]", th, new Object[0]);
                    }
                }
                return;
            }
            Iterator it2 = CallbackManager.this.mProcessStateListeners.iterator();
            while (it2.hasNext()) {
                try {
                    ((ProcessStateListener) it2.next()).onProcessStart(stringExtra);
                } catch (Throwable th2) {
                    IPCLog.m78545e(CallbackManager.TAG, "[onReceive][onProcessStart]", th2, new Object[0]);
                }
            }
        }
    }
}
