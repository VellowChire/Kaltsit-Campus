package com.taobao.android.riverlogger.inspector;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
class AggregatedChannel extends Channel {
    private final Channel[] _channels;
    private final ConcurrentHashMap<Integer, CommandInfo> _commandInfo = new ConcurrentHashMap<>();

    public AggregatedChannel(Channel... channelArr) {
        this._channels = channelArr;
    }

    @Override // com.taobao.android.riverlogger.inspector.Channel
    public ArrayList<InspectorPlugin> getPlugins(@NonNull String str) {
        ArrayList<InspectorPlugin> arrayList = new ArrayList<>();
        HashSet hashSet = new HashSet();
        for (Channel channel : this._channels) {
            ArrayList<InspectorPlugin> plugins = channel.getPlugins(str);
            if (plugins != null) {
                for (InspectorPlugin inspectorPlugin : plugins) {
                    if (hashSet.add(inspectorPlugin.f71253id)) {
                        arrayList.add(inspectorPlugin);
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // com.taobao.android.riverlogger.inspector.Channel
    public Set<String> getEnabled() {
        HashSet hashSet = new HashSet();
        for (Channel channel : this._channels) {
            hashSet.addAll(channel.getEnabled());
        }
        return hashSet;
    }

    @Override // com.taobao.android.riverlogger.inspector.Channel
    public boolean verified() {
        for (Channel channel : this._channels) {
            if (channel.verified()) {
                return true;
            }
        }
        return false;
    }

    public AggregatedChannel addChannel(@NonNull Channel channel) {
        Channel[] channelArr = this._channels;
        int length = channelArr.length;
        Channel[] channelArr2 = (Channel[]) Arrays.copyOf(channelArr, length + 1);
        channelArr2[length] = channel;
        return new AggregatedChannel(channelArr2);
    }

    public Channel removeChannel(@NonNull Channel channel) {
        int i = 0;
        while (true) {
            Channel[] channelArr = this._channels;
            if (i >= channelArr.length) {
                return this;
            }
            if (channelArr[i] != channel) {
                i++;
            } else {
                if (channelArr.length == 2) {
                    return channelArr[1 - i];
                }
                Channel[] channelArr2 = (Channel[]) Arrays.copyOf(channelArr, channelArr.length - 1);
                int i2 = i + 1;
                while (true) {
                    Channel[] channelArr3 = this._channels;
                    if (i2 < channelArr3.length) {
                        channelArr2[i] = channelArr3[i2];
                        i++;
                        i2++;
                    } else {
                        return new AggregatedChannel(channelArr2);
                    }
                }
            }
        }
    }

    @Override // com.taobao.android.riverlogger.inspector.Channel
    public void sendMessage(@NonNull String str, @Nullable String str2, @Nullable String str3, @NonNull MessagePriority messagePriority, @Nullable CommandCallback commandCallback) {
        if (str == null) {
            return;
        }
        for (Channel channel : this._channels) {
            channel.sendMessage(str, str2, str3, messagePriority, commandCallback);
        }
    }

    @Override // com.taobao.android.riverlogger.inspector.Channel
    public void callbackMethod(int i, @Nullable String str, @Nullable JSONObject jSONObject, @NonNull MessagePriority messagePriority) {
        CommandInfo commandInfoRemove = this._commandInfo.remove(Integer.valueOf(i));
        if (commandInfoRemove != null) {
            commandInfoRemove.channel.callbackMethod(commandInfoRemove.msgId, str, jSONObject, messagePriority);
        }
    }

    @Override // com.taobao.android.riverlogger.inspector.Channel
    public void sendMessage(@NonNull String str, @NonNull MessagePriority messagePriority) {
        throw new RuntimeException("AggregatedChannel.sendMessage should unreachable");
    }

    @Override // com.taobao.android.riverlogger.inspector.Channel
    public void handleCommand(@NonNull String str, int i, @Nullable String str2, @NonNull JSONObject jSONObject, @NonNull Channel channel) {
        int iNextMsgId = nextMsgId();
        this._commandInfo.put(Integer.valueOf(iNextMsgId), new CommandInfo(i, channel));
        Inspector.handleCommand(str, iNextMsgId, str2, jSONObject);
    }

    public static class CommandInfo {
        final Channel channel;
        final int msgId;

        public CommandInfo(int i, @NonNull Channel channel) {
            this.msgId = i;
            this.channel = channel;
        }
    }
}
