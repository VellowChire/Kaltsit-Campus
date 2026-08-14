package com.taobao.android.riverlogger.inspector;

import android.os.AsyncTask;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import com.taobao.android.riverlogger.RVLRemoteConnectCallback;
import com.taobao.android.riverlogger.inspector.Downloader;
import com.taobao.android.riverlogger.internal.RVLUtils;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.Random;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.text.Typography;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
abstract class Channel {
    public static final String DEV_VERIFY = "Dev.verify";
    private static final String[] validResultNames = {"result", "error"};
    private String _filteredSessionId;
    private final AtomicInteger _msgId = new AtomicInteger(1);
    private final ConcurrentHashMap<String, ArrayList<InspectorPlugin>> _plugins = new ConcurrentHashMap<>();
    protected final Set<String> _enabled = new CopyOnWriteArraySet();
    protected boolean _isAdded = false;
    private ConcurrentHashMap<Integer, CommandCallback> _callbacks = new ConcurrentHashMap<>();
    private final String _traceId = RVLLog.generateID("RVL_Channel");

    public abstract void sendMessage(@NonNull String str, @NonNull MessagePriority messagePriority);

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean verifySign(byte[] bArr, String str, String str2, Date date) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.UK);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        String str3 = TextNode.PADDING_TEXT + str + "-" + str2;
        String str4 = simpleDateFormat.format(date);
        if (RSAUtil.verifySign((str4 + str3).getBytes(), bArr)) {
            return true;
        }
        String str5 = simpleDateFormat.format(new Date());
        if (str4.contentEquals(str5)) {
            return false;
        }
        return RSAUtil.verifySign((str5 + str3).getBytes(), bArr);
    }

    public String traceId() {
        return this._traceId;
    }

    public boolean verified() {
        return this._filteredSessionId == null;
    }

    public void setFilteredSessionId(String str) {
        this._filteredSessionId = str;
    }

    public ArrayList<InspectorPlugin> getPlugins(@NonNull String str) {
        return this._plugins.get(str);
    }

    public Set<String> getEnabled() {
        return this._enabled;
    }

    public void verify(@NonNull final String str, @NonNull final RVLRemoteConnectCallback rVLRemoteConnectCallback) {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 32; i++) {
            sb.append((char) (random.nextInt(95) + 32));
        }
        final String string = sb.toString();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("clientToken", string);
        } catch (JSONException unused) {
        }
        final Date date = new Date();
        sendMessage(DEV_VERIFY, (String) null, jSONObject, MessagePriority.Normal, new CommandCallback() { // from class: com.taobao.android.riverlogger.inspector.Channel.1
            @Override // com.taobao.android.riverlogger.inspector.CommandCallback
            public void invoke(JSONObject jSONObject2) {
                int iOptInt;
                String strOptString;
                JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("error");
                if (jSONObjectOptJSONObject == null) {
                    JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("result");
                    strOptString = "Server connect failed, try again";
                    iOptInt = 1001;
                    if (jSONObjectOptJSONObject2 != null && Channel.verifySign(Base64.decode(jSONObjectOptJSONObject2.optString("token").getBytes(), 0), string, str, date)) {
                        strOptString = null;
                        iOptInt = 0;
                    }
                } else {
                    iOptInt = jSONObjectOptJSONObject.optInt("code", 0);
                    strOptString = jSONObjectOptJSONObject.optString("message");
                }
                RVLLog.build(RVLLevel.Info, RVLUtils.RVLModuleName).event("verify", Channel.this._traceId).error(iOptInt, strOptString).done();
                rVLRemoteConnectCallback.finish(iOptInt == 0, strOptString);
            }
        });
    }

    public void added() {
        this._isAdded = true;
        sendClientInfo();
        notifyConfigChanged();
    }

    public void removed() {
        this._isAdded = false;
        notifyConfigChanged();
    }

    public void enableChanged() {
        ChannelManager.enableChanged();
    }

    private void notifyConfigChanged() {
        if (this._enabled.size() > 0) {
            ChannelManager.enableChanged();
        }
        Iterator<String> it = this._plugins.keySet().iterator();
        while (it.hasNext()) {
            ChannelManager.pluginsChanged(it.next());
        }
    }

    public void sendMessage(@NonNull String str, @Nullable String str2, @Nullable JSONObject jSONObject, @NonNull MessagePriority messagePriority, @Nullable CommandCallback commandCallback) {
        sendMessage(str, str2, jSONObject == null ? null : jSONObject.toString(), messagePriority, commandCallback);
    }

    public void sendMessage(@NonNull String str, @Nullable String str2, @Nullable String str3, @NonNull MessagePriority messagePriority, @Nullable CommandCallback commandCallback) {
        if (str == null) {
            return;
        }
        String str4 = this._filteredSessionId;
        if (str4 == null || (str2 != null && str4.contentEquals(str2))) {
            if (str3 == null) {
                str3 = "{}";
            }
            StringBuilder sb = new StringBuilder(str3.length() + 64);
            sb.append("{\"");
            sb.append("method");
            sb.append("\":\"");
            sb.append(str);
            sb.append(Typography.quote);
            if (commandCallback != null) {
                int iNextMsgId = nextMsgId();
                sb.append(",\"");
                sb.append("id");
                sb.append("\":");
                sb.append(iNextMsgId);
                this._callbacks.put(Integer.valueOf(iNextMsgId), commandCallback);
            }
            if (str2 != null) {
                sb.append(",\"");
                sb.append(ChannelProtocol.SessionId);
                sb.append("\":\"");
                sb.append(str2);
                sb.append(Typography.quote);
            }
            sb.append(",\"");
            sb.append("params");
            sb.append("\":");
            sb.append(str3);
            sb.append(DinamicTokenizer.TokenRBR);
            sendMessage(sb.toString(), messagePriority);
        }
    }

    public void callbackMethod(int i, @Nullable String str, @Nullable JSONObject jSONObject, @NonNull MessagePriority messagePriority) {
        JSONObject jSONObject2;
        try {
            if (jSONObject == null) {
                jSONObject2 = new JSONObject();
                jSONObject2.put("result", new JSONObject());
            } else {
                jSONObject2 = new JSONObject(jSONObject, validResultNames);
            }
            jSONObject2.put("id", i);
            if (str != null) {
                jSONObject2.put(ChannelProtocol.SessionId, str);
            }
            sendMessage(jSONObject2.toString(), messagePriority);
        } catch (JSONException unused) {
        }
    }

    public void sendClientInfo() {
        Inspector.sendClientInfo(this);
    }

    public void close(String str) {
        RVLLog.build(RVLLevel.Info, RVLUtils.RVLModuleName).event("close", this._traceId).append("reason", str).done();
        ChannelManager.removeChannel(this);
    }

    public int nextMsgId() {
        return this._msgId.getAndIncrement();
    }

    public void receiveError(int i, String str) {
        ConcurrentHashMap<Integer, CommandCallback> concurrentHashMap = this._callbacks;
        this._callbacks = new ConcurrentHashMap<>();
        JSONObject error = ChannelProtocol.getError(i, str);
        Iterator<CommandCallback> it = concurrentHashMap.values().iterator();
        while (it.hasNext()) {
            it.next().invoke(error);
        }
    }

    public void receiveMessage(String str) {
        try {
            receiveMessage(new JSONObject(str));
        } catch (JSONException unused) {
        }
    }

    public void receiveMessage(final JSONObject jSONObject) {
        final int iOptInt = jSONObject.optInt("id", -1);
        final String strOptString = jSONObject.optString("method");
        if (iOptInt >= 0) {
            if (strOptString.length() > 0) {
                AsyncTask.THREAD_POOL_EXECUTOR.execute(new Runnable() { // from class: com.taobao.android.riverlogger.inspector.Channel.2
                    @Override // java.lang.Runnable
                    public void run() {
                        final String strOptString2 = jSONObject.optString(ChannelProtocol.SessionId, null);
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("params");
                        if (jSONObjectOptJSONObject == null) {
                            jSONObjectOptJSONObject = new JSONObject();
                        }
                        JSONObject jSONObject2 = jSONObjectOptJSONObject;
                        if (Channel.this._filteredSessionId == null || (strOptString2 != null && Channel.this._filteredSessionId.contentEquals(strOptString2))) {
                            if (strOptString.startsWith("Dev.")) {
                                if (strOptString.contentEquals("Dev.configPlugins")) {
                                    Channel.this.configPlugins(jSONObject2, new CommandCallback() { // from class: com.taobao.android.riverlogger.inspector.Channel.2.1
                                        @Override // com.taobao.android.riverlogger.inspector.CommandCallback
                                        public void invoke(JSONObject jSONObject3) {
                                            RunnableC201152 runnableC201152 = RunnableC201152.this;
                                            Channel.this.callbackMethod(iOptInt, strOptString2, jSONObject3, MessagePriority.Normal);
                                        }
                                    });
                                    return;
                                }
                                if (strOptString.contentEquals("Dev.enable")) {
                                    Channel.this.setEnabled(true, jSONObject2);
                                    Channel.this.callbackMethod(iOptInt, strOptString2, null, MessagePriority.Normal);
                                    return;
                                } else if (strOptString.contentEquals("Dev.disable")) {
                                    Channel.this.setEnabled(false, jSONObject2);
                                    Channel.this.callbackMethod(iOptInt, strOptString2, null, MessagePriority.Normal);
                                    return;
                                }
                            }
                            Channel channelCurrent = ChannelManager.current();
                            if (channelCurrent != null) {
                                channelCurrent.handleCommand(strOptString, iOptInt, strOptString2, jSONObject2, Channel.this);
                            }
                        }
                    }
                });
                return;
            }
            final CommandCallback commandCallback = this._callbacks.get(Integer.valueOf(iOptInt));
            if (commandCallback != null) {
                this._callbacks.remove(Integer.valueOf(iOptInt));
                AsyncTask.THREAD_POOL_EXECUTOR.execute(new Runnable() { // from class: com.taobao.android.riverlogger.inspector.Channel.3
                    @Override // java.lang.Runnable
                    public void run() {
                        commandCallback.invoke(jSONObject);
                    }
                });
                return;
            }
            return;
        }
        if (strOptString.contentEquals("Dev.closeDebug")) {
            close("server close");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void configPlugins(@NonNull JSONObject jSONObject, @NonNull final CommandCallback commandCallback) {
        final String strOptString = jSONObject.optString("scene");
        if (strOptString.isEmpty()) {
            commandCallback.invoke(ChannelProtocol.getError(1001, "scene is not a valid string"));
            return;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("plugins");
        if (jSONArrayOptJSONArray == null) {
            commandCallback.invoke(null);
            return;
        }
        final ArrayList<InspectorPlugin> arrayList = new ArrayList(jSONArrayOptJSONArray.length());
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject == null) {
                commandCallback.invoke(ChannelProtocol.getError(1002, "invalid plugin"));
                return;
            }
            String strOptString2 = jSONObjectOptJSONObject.optString("id");
            String strOptString3 = jSONObjectOptJSONObject.optString("url");
            if (strOptString2.isEmpty() || strOptString3.isEmpty()) {
                commandCallback.invoke(ChannelProtocol.getError(1002, "invalid plugin"));
                return;
            }
            arrayList.add(new InspectorPlugin(strOptString2, strOptString3));
        }
        if (arrayList.size() == 0) {
            if (this._plugins.remove(strOptString) != null) {
                ChannelManager.pluginsChanged(strOptString);
            }
            commandCallback.invoke(null);
        } else {
            final AtomicInteger atomicInteger = new AtomicInteger(arrayList.size());
            for (final InspectorPlugin inspectorPlugin : arrayList) {
                Downloader.sendRequest(inspectorPlugin.url, new Downloader.FinishedCallback() { // from class: com.taobao.android.riverlogger.inspector.Channel.4
                    @Override // com.taobao.android.riverlogger.inspector.Downloader.FinishedCallback
                    public void finished(int i2, Downloader downloader) {
                        if (i2 == 0) {
                            inspectorPlugin.content = downloader.contentString();
                            if (atomicInteger.decrementAndGet() == 0) {
                                Channel.this._plugins.put(strOptString, arrayList);
                                ChannelManager.pluginsChanged(strOptString);
                                commandCallback.invoke(null);
                                return;
                            }
                            return;
                        }
                        int iIntValue = atomicInteger.intValue();
                        if (iIntValue < 0) {
                            return;
                        }
                        while (!atomicInteger.compareAndSet(iIntValue, -1)) {
                            iIntValue = atomicInteger.intValue();
                            if (iIntValue < 0) {
                                return;
                            }
                        }
                        commandCallback.invoke(ChannelProtocol.getError(1003, String.format("download \"%s\" failed: %s", inspectorPlugin.url, downloader.errorMsg)));
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEnabled(boolean z, @NonNull JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("targets");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            return;
        }
        int length = jSONArrayOptJSONArray.length();
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            arrayList.add(jSONArrayOptJSONArray.optString(i));
        }
        int size = this._enabled.size();
        if (z) {
            this._enabled.addAll(arrayList);
        } else {
            this._enabled.removeAll(arrayList);
        }
        if (size == this._enabled.size()) {
            return;
        }
        enableChanged();
    }

    public void handleCommand(@NonNull String str, int i, @Nullable String str2, @NonNull JSONObject jSONObject, @NonNull Channel channel) {
        Inspector.handleCommand(str, i, str2, jSONObject);
    }
}
