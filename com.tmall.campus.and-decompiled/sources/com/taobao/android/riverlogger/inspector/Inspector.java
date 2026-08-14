package com.taobao.android.riverlogger.inspector;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.Set;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class Inspector {
    public static final LogInspectorAgent Log = new LogInspectorAgent();
    private static boolean _connected = false;
    private static boolean _verifiedConnected = false;

    public static void registerInfo(@NonNull String str, @NonNull String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        InspectorNativeAgent.registerInfo(str, str2);
    }

    public static void registerAgent(@NonNull InspectorAgent inspectorAgent) {
        if (inspectorAgent != null) {
            InspectorNativeAgent.registerAgent(inspectorAgent, null);
        }
    }

    public static void registerAgent(@NonNull InspectorAgent inspectorAgent, @Nullable String str) {
        if (inspectorAgent != null) {
            InspectorNativeAgent.registerAgent(inspectorAgent, str);
        }
    }

    public static boolean connected() {
        return _connected;
    }

    public static boolean verifiedConnected() {
        return _verifiedConnected;
    }

    public static void openSession(@NonNull InspectorSession inspectorSession, @NonNull String str) {
        if (_connected) {
            inspectorSession.openWithScenes(str);
        }
    }

    public static InspectorSession openSession(@NonNull String str, @Nullable String str2, @Nullable String str3, @NonNull String str4) {
        InspectorSession inspectorSession = new InspectorSession(str, str2, str3);
        if (_connected) {
            inspectorSession.openWithScenes(str4);
        }
        return inspectorSession;
    }

    public static void emitEvent(@NonNull String str, @Nullable JSONObject jSONObject) {
        Channel channelCurrent = ChannelManager.current();
        if (channelCurrent != null) {
            channelCurrent.sendMessage(str, (String) null, jSONObject, MessagePriority.Normal, (CommandCallback) null);
        }
    }

    public static void emitEvent(@NonNull String str, @Nullable JSONObject jSONObject, MessagePriority messagePriority) {
        Channel channelCurrent = ChannelManager.current();
        if (channelCurrent != null) {
            channelCurrent.sendMessage(str, (String) null, jSONObject, messagePriority, (CommandCallback) null);
        }
    }

    public static void emitEvent(@NonNull String str, @Nullable JSONObject jSONObject, @Nullable String str2) {
        Channel channelCurrent = ChannelManager.current();
        if (channelCurrent != null) {
            channelCurrent.sendMessage(str, str2, jSONObject, MessagePriority.Normal, (CommandCallback) null);
        }
    }

    public static void emitEvent(@NonNull String str, @Nullable JSONObject jSONObject, @Nullable String str2, @NonNull MessagePriority messagePriority) {
        Channel channelCurrent = ChannelManager.current();
        if (channelCurrent != null) {
            channelCurrent.sendMessage(str, str2, jSONObject, messagePriority, (CommandCallback) null);
        }
    }

    public static void setConnected(boolean z, boolean z2) {
        _connected = z;
        if (z) {
            _verifiedConnected = z2;
        } else {
            _verifiedConnected = false;
        }
        InspectorNativeAgent.setConnected(z, z2);
    }

    public static void updateEnabled(@Nullable Set<String> set) {
        InspectorNativeAgent.updateEnabled(set);
    }

    public static void updatePlugins(@NonNull String str, @Nullable String str2) {
        InspectorNativeAgent.updatePlugins(str, str2);
    }

    public static void handleCommand(@NonNull String str, int i, @Nullable String str2, @NonNull JSONObject jSONObject) {
        InspectorNativeAgent.handleCommand(str, i, str2, jSONObject);
    }

    public static void sendClientInfo(Channel channel) {
        channel.sendMessage("Dev.clientInfo", (String) null, InspectorNativeAgent.getClientInfo(), MessagePriority.Normal, (CommandCallback) null);
        JSONObject allSessionInfo = InspectorNativeAgent.getAllSessionInfo();
        if (allSessionInfo != null) {
            Iterator<String> itKeys = allSessionInfo.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObjectOptJSONObject = allSessionInfo.optJSONObject(next);
                if (jSONObjectOptJSONObject != null) {
                    channel.sendMessage("Dev.pageOpen", next, jSONObjectOptJSONObject, MessagePriority.Normal, (CommandCallback) null);
                }
            }
        }
    }

    @Deprecated
    public static void openSession(@NonNull InspectorSession inspectorSession, @NonNull Set<String> set) {
        openSession(inspectorSession, TextUtils.join(SymbolExpUtil.SYMBOL_COMMA, set));
    }

    @Deprecated
    public static InspectorSession openSession(@NonNull String str, @Nullable String str2, @Nullable String str3, @NonNull Set<String> set) {
        InspectorSession inspectorSession = new InspectorSession(str, str2, str3);
        openSession(inspectorSession, TextUtils.join(SymbolExpUtil.SYMBOL_COMMA, set));
        return inspectorSession;
    }

    @Deprecated
    public static void registerAgent(@NonNull String str, @NonNull InspectorAgent inspectorAgent) {
        if (inspectorAgent != null) {
            InspectorNativeAgent.registerAgent(inspectorAgent, str);
        }
    }
}
