package com.taobao.android.riverlogger.inspector;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import com.taobao.android.riverlogger.RVLRemoteConnectCallback;
import com.taobao.android.riverlogger.internal.RVLUtils;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class ChannelManager {
    static Channel _current;
    private static RemoteChannel _currentRemote;
    private static final Object _currentSync = new Object();
    private static final AtomicBoolean _logEnabled = new AtomicBoolean(false);

    public static Channel current() {
        return _current;
    }

    public static void addChannel(@NonNull Channel channel) {
        boolean zVerified;
        if (channel._isAdded) {
            return;
        }
        synchronized (_currentSync) {
            try {
                if (channel instanceof RemoteChannel) {
                    RemoteChannel remoteChannel = _currentRemote;
                    if (remoteChannel != null) {
                        remoteChannel.close("connect new");
                    }
                    _currentRemote = (RemoteChannel) channel;
                }
                Channel channel2 = _current;
                if (channel2 == null) {
                    _current = channel;
                } else if (channel2 instanceof AggregatedChannel) {
                    _current = ((AggregatedChannel) channel2).addChannel(channel);
                } else {
                    _current = new AggregatedChannel(channel, _current);
                }
                zVerified = _current.verified();
            } catch (Throwable th) {
                throw th;
            }
        }
        channel.added();
        Inspector.setConnected(true, zVerified);
    }

    public static void removeChannel(@NonNull Channel channel) {
        if (_current == null) {
            return;
        }
        synchronized (_currentSync) {
            try {
                Channel channel2 = _current;
                if (channel2 instanceof AggregatedChannel) {
                    _current = ((AggregatedChannel) channel2).removeChannel(channel);
                } else if (channel2 != channel) {
                    return;
                } else {
                    _current = null;
                }
                if (channel == _currentRemote) {
                    _currentRemote = null;
                }
                channel.removed();
                Channel channel3 = _current;
                if (channel3 == null) {
                    Inspector.setConnected(false, false);
                } else {
                    Inspector.setConnected(true, channel3.verified());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void openRemote(String str, @NonNull String str2, boolean z, @Nullable final RVLRemoteConnectCallback rVLRemoteConnectCallback) {
        if (str == null) {
            if (rVLRemoteConnectCallback != null) {
                rVLRemoteConnectCallback.finish(false, "Invalid server");
                return;
            }
            return;
        }
        if (!str.startsWith("ws://") && !str.startsWith("wss://")) {
            if (rVLRemoteConnectCallback != null) {
                rVLRemoteConnectCallback.finish(false, "WebSocket can only be created with ws or wss schemes");
                return;
            }
            return;
        }
        final RemoteChannel remoteChannel = new RemoteChannel(str);
        if (z) {
            remoteChannel.setConnectCallback(rVLRemoteConnectCallback);
            remoteChannel.setFilteredSessionId(str2);
            RVLLog.build(RVLLevel.Info, RVLUtils.RVLModuleName).event("openRemote", remoteChannel.traceId()).append("server", str).append(ChannelProtocol.SessionId, str2).done();
            addChannel(remoteChannel);
            return;
        }
        remoteChannel.setPersisted(true);
        RVLLog.build(RVLLevel.Info, RVLUtils.RVLModuleName).event("openRemote", remoteChannel.traceId()).append("server", str).append("connectId", str2).done();
        remoteChannel.verify(str2, new RVLRemoteConnectCallback() { // from class: com.taobao.android.riverlogger.inspector.ChannelManager.1
            @Override // com.taobao.android.riverlogger.RVLRemoteConnectCallback
            public void finish(boolean z2, @Nullable String str3) {
                if (z2) {
                    ChannelManager.addChannel(remoteChannel);
                }
                RVLRemoteConnectCallback rVLRemoteConnectCallback2 = rVLRemoteConnectCallback;
                if (rVLRemoteConnectCallback2 != null) {
                    rVLRemoteConnectCallback2.finish(z2, str3);
                }
            }
        });
    }

    public static void closeRemote(String str) {
        RemoteChannel remoteChannel = _currentRemote;
        if (remoteChannel != null) {
            remoteChannel.close(str);
        }
    }

    public static void setContext(@NonNull Context context) {
        RemoteChannel remoteChannelCreatePersistServer;
        if (_current == null && (remoteChannelCreatePersistServer = RemoteChannel.createPersistServer(context.getDir("riverlogger", 0).getAbsolutePath())) != null) {
            addChannel(remoteChannelCreatePersistServer);
            RVLLog.build(RVLLevel.Info, RVLUtils.RVLModuleName).event("openRemote", remoteChannelCreatePersistServer.traceId()).append("server", remoteChannelCreatePersistServer.getServer()).append("persisted", Boolean.TRUE).done();
        }
    }

    public static void pluginsChanged(@NonNull String str) {
        Channel channel = _current;
        if (channel == null) {
            Inspector.updatePlugins(str, null);
            return;
        }
        if (channel.getPlugins(str) == null) {
            Inspector.updatePlugins(str, null);
            return;
        }
        StringBuilder sb = new StringBuilder();
        Iterator<InspectorPlugin> it = channel.getPlugins(str).iterator();
        while (it.hasNext()) {
            sb.append(it.next().content);
            sb.append('\n');
        }
        Inspector.updatePlugins(str, sb.toString());
    }

    public static void enableChanged() {
        boolean zContains;
        Channel channel = _current;
        if (channel == null) {
            Inspector.updateEnabled(null);
            zContains = false;
        } else {
            Set<String> enabled = channel.getEnabled();
            Inspector.updateEnabled(enabled);
            zContains = enabled.contains("log");
        }
        if (_logEnabled.compareAndSet(!zContains, zContains)) {
            if (zContains) {
                RVLLog.registerExternalLog(ChannelLog.instance);
            } else {
                RVLLog.unregisterExternalLog(ChannelLog.instance);
            }
        }
    }
}
