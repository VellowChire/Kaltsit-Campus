package com.taobao.android.riverlogger.inspector;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.amap.api.services.cloud.CloudSearch;
import com.taobao.android.riverlogger.RVLRemoteConnectCallback;
import com.taobao.android.riverlogger.internal.RVLUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
class LocalChannel extends Channel {
    private boolean _filterAllEvent;
    private boolean _filterAllMethod;
    private final ConcurrentHashMap<String, Boolean> _filters;
    private CommandCallback _messageCallback;
    private String _verifyErrorMsg;
    private ChannelVerifyStatus _verifyStatus;
    private final ArrayList<PendingMessage> _pendingMessages = new ArrayList<>();
    private final ConcurrentHashMap<Integer, CommandCallback> _callbackMap = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, CommandCallback> _responseMap = new ConcurrentHashMap<>();

    @Override // com.taobao.android.riverlogger.inspector.Channel
    public void sendMessage(@NonNull String str, @NonNull MessagePriority messagePriority) {
    }

    public LocalChannel() {
        this._verifyStatus = RVLUtils.isDebuggable() ? ChannelVerifyStatus.VerifySuccess : ChannelVerifyStatus.NotVerified;
        this._verifyErrorMsg = null;
        this._filterAllEvent = false;
        this._filterAllMethod = false;
        this._filters = new ConcurrentHashMap<>();
    }

    @Override // com.taobao.android.riverlogger.inspector.Channel
    public boolean verified() {
        return this._verifyStatus == ChannelVerifyStatus.VerifySuccess;
    }

    public void postLocalMessage(@Nullable JSONObject jSONObject, @NonNull CommandCallback commandCallback) {
        if (jSONObject == null) {
            commandCallback.invoke(ChannelProtocol.getError(-2, "invalid message"));
            return;
        }
        String strOptString = jSONObject.optString(ChannelProtocol.ResponseId);
        if (!strOptString.isEmpty()) {
            CommandCallback commandCallbackRemove = this._responseMap.remove(strOptString);
            if (commandCallbackRemove == null) {
                commandCallback.invoke(ChannelProtocol.getError(-4, "responseId not found"));
                return;
            } else {
                commandCallbackRemove.invoke(jSONObject);
                commandCallback.invoke(new JSONObject());
                return;
            }
        }
        int i = C201222.f71254x6c18abd1[this._verifyStatus.ordinal()];
        if (i == 1) {
            verify();
        } else if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    return;
                }
                commandCallback.invoke(ChannelProtocol.getError(-10, this._verifyErrorMsg));
                return;
            } else {
                if (!this._isAdded) {
                    ChannelManager.addChannel(this);
                }
                postMessage(jSONObject, commandCallback);
                return;
            }
        }
        synchronized (this._pendingMessages) {
            this._pendingMessages.add(new PendingMessage(jSONObject, commandCallback));
        }
    }

    /* JADX INFO: renamed from: com.taobao.android.riverlogger.inspector.LocalChannel$2 */
    public static /* synthetic */ class C201222 {

        /* JADX INFO: renamed from: $SwitchMap$com$taobao$android$riverlogger$inspector$ChannelVerifyStatus */
        static final /* synthetic */ int[] f71254x6c18abd1;

        static {
            int[] iArr = new int[ChannelVerifyStatus.values().length];
            f71254x6c18abd1 = iArr;
            try {
                iArr[ChannelVerifyStatus.NotVerified.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f71254x6c18abd1[ChannelVerifyStatus.Verifying.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f71254x6c18abd1[ChannelVerifyStatus.VerifySuccess.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f71254x6c18abd1[ChannelVerifyStatus.VerifyFailed.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public void subscribeLocalMessage(JSONObject jSONObject, @NonNull CommandCallback commandCallback) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("filters");
        if (jSONArrayOptJSONArray == null) {
            this._filterAllEvent = true;
            this._filterAllMethod = true;
        } else {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                String strOptString = jSONArrayOptJSONArray.optString(i);
                if (!strOptString.isEmpty()) {
                    if ("event".contentEquals(strOptString)) {
                        this._filterAllEvent = true;
                    } else if ("method".contentEquals(strOptString)) {
                        this._filterAllMethod = true;
                    } else {
                        this._filters.put(strOptString, Boolean.TRUE);
                    }
                }
            }
        }
        this._messageCallback = commandCallback;
        ChannelVerifyStatus channelVerifyStatus = this._verifyStatus;
        if (channelVerifyStatus == ChannelVerifyStatus.NotVerified) {
            verify();
        } else {
            if (this._isAdded || channelVerifyStatus != ChannelVerifyStatus.VerifySuccess) {
                return;
            }
            ChannelManager.addChannel(this);
        }
    }

    private void verify() {
        if (this._verifyStatus != ChannelVerifyStatus.NotVerified) {
            return;
        }
        this._verifyStatus = ChannelVerifyStatus.Verifying;
        final WeakReference weakReference = new WeakReference(this);
        verify(CloudSearch.SearchBound.LOCAL_SHAPE, new RVLRemoteConnectCallback() { // from class: com.taobao.android.riverlogger.inspector.LocalChannel.1
            @Override // com.taobao.android.riverlogger.RVLRemoteConnectCallback
            public void finish(boolean z, @Nullable String str) {
                LocalChannel localChannel = (LocalChannel) weakReference.get();
                if (localChannel != null) {
                    localChannel.verifyFinished(z, str);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void verifyFinished(boolean z, @Nullable String str) {
        if (z) {
            this._verifyStatus = ChannelVerifyStatus.VerifySuccess;
            ChannelManager.addChannel(this);
            synchronized (this._pendingMessages) {
                try {
                    for (PendingMessage pendingMessage : this._pendingMessages) {
                        postMessage(pendingMessage.params, pendingMessage.callback);
                    }
                    this._pendingMessages.clear();
                } finally {
                }
            }
            return;
        }
        this._verifyErrorMsg = str;
        this._verifyStatus = ChannelVerifyStatus.VerifyFailed;
        JSONObject error = ChannelProtocol.getError(101, str);
        synchronized (this._pendingMessages) {
            try {
                Iterator<PendingMessage> it = this._pendingMessages.iterator();
                while (it.hasNext()) {
                    it.next().callback.invoke(error);
                }
                this._pendingMessages.clear();
            } finally {
            }
        }
    }

    private void postMessage(@Nullable JSONObject jSONObject, @NonNull CommandCallback commandCallback) {
        if (jSONObject == null) {
            commandCallback.invoke(ChannelProtocol.getError(-2, "invalid message"));
            return;
        }
        int iNextMsgId = nextMsgId();
        try {
            jSONObject.put("id", iNextMsgId);
        } catch (JSONException unused) {
        }
        this._callbackMap.put(Integer.valueOf(iNextMsgId), commandCallback);
        receiveMessage(jSONObject);
    }

    @Override // com.taobao.android.riverlogger.inspector.Channel
    public void sendMessage(@NonNull String str, @Nullable String str2, @Nullable JSONObject jSONObject, @NonNull MessagePriority messagePriority, @Nullable CommandCallback commandCallback) {
        if (str == null || this._messageCallback == null) {
            return;
        }
        if (this._verifyStatus == ChannelVerifyStatus.VerifySuccess || Channel.DEV_VERIFY.contentEquals(str)) {
            if (commandCallback == null) {
                if (!this._filterAllEvent && !this._filters.containsKey(str)) {
                    return;
                }
            } else if (!this._filterAllMethod && !this._filters.containsKey(str)) {
                return;
            }
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            if (isIgnorable(str, jSONObject)) {
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("method", str);
                jSONObject2.put("params", jSONObject);
                jSONObject2.putOpt(ChannelProtocol.SessionId, str2);
                if (commandCallback != null) {
                    String string = Integer.toString(nextMsgId());
                    jSONObject2.put(ChannelProtocol.ResponseId, string);
                    this._responseMap.put(string, commandCallback);
                }
            } catch (JSONException unused) {
            }
            this._messageCallback.invoke(jSONObject2);
        }
    }

    @Override // com.taobao.android.riverlogger.inspector.Channel
    public void sendMessage(@NonNull String str, @Nullable String str2, @Nullable String str3, @NonNull MessagePriority messagePriority, @Nullable CommandCallback commandCallback) {
        JSONObject jSONObject;
        if (str == null || this._messageCallback == null) {
            return;
        }
        if (this._verifyStatus == ChannelVerifyStatus.VerifySuccess || Channel.DEV_VERIFY.contentEquals(str)) {
            if (str3 != null) {
                try {
                    jSONObject = new JSONObject(str3);
                } catch (JSONException unused) {
                    jSONObject = null;
                }
            } else {
                jSONObject = null;
            }
            sendMessage(str, str2, jSONObject, messagePriority, commandCallback);
        }
    }

    private boolean isIgnorable(String str, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if ("Dev.log".equals(str) && "Bridge".equals(jSONObject.optString("module")) && (jSONObjectOptJSONObject = jSONObject.optJSONObject("ext")) != null) {
            return jSONObjectOptJSONObject.optString("name").startsWith("RiverLogger.");
        }
        return false;
    }

    @Override // com.taobao.android.riverlogger.inspector.Channel
    public void callbackMethod(int i, @Nullable String str, @Nullable JSONObject jSONObject, @NonNull MessagePriority messagePriority) {
        CommandCallback commandCallbackRemove = this._callbackMap.remove(Integer.valueOf(i));
        if (commandCallbackRemove != null) {
            commandCallbackRemove.invoke(jSONObject);
        }
    }

    public static class PendingMessage {
        public CommandCallback callback;
        public JSONObject params;

        public PendingMessage(JSONObject jSONObject, CommandCallback commandCallback) {
            this.params = jSONObject;
            this.callback = commandCallback;
        }
    }
}
