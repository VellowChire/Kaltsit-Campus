package com.taobao.android.riverlogger.inspector;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import com.taobao.android.riverlogger.RVLRemoteConnectCallback;
import com.taobao.android.riverlogger.internal.RVLUtils;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URI;
import java.util.Collection;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
class RemoteChannel extends Channel {
    private static final String InfoEnabledKey = "enabled";
    private static final String InfoServerKey = "server";
    private static File _configFile;
    private RVLRemoteConnectCallback _connectCallback;
    private int _failCount = 0;
    private boolean _persisted;
    private final String _server;
    private RVLWebSocketClient _socket;

    public static /* synthetic */ int access$108(RemoteChannel remoteChannel) {
        int i = remoteChannel._failCount;
        remoteChannel._failCount = i + 1;
        return i;
    }

    public RemoteChannel(@NonNull String str) {
        this._server = str;
        getSocket();
    }

    public static RemoteChannel createPersistServer(String str) {
        if (str == null) {
            return null;
        }
        File file = new File(str, "rc_config");
        _configFile = file;
        try {
            JSONObject json = RVLUtils.parseJSON(RVLUtils.readFile(file));
            if (json == null) {
                return null;
            }
            String strOptString = json.optString(InfoServerKey);
            if (TextUtils.isEmpty(strOptString)) {
                return null;
            }
            RemoteChannel remoteChannel = new RemoteChannel(strOptString);
            remoteChannel.setPersisted(true);
            JSONArray jSONArrayOptJSONArray = json.optJSONArray(InfoEnabledKey);
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                HashSet hashSet = new HashSet();
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    String strOptString2 = jSONArrayOptJSONArray.optString(i);
                    if (!TextUtils.isEmpty(strOptString2)) {
                        hashSet.add(strOptString2);
                    }
                }
                remoteChannel._enabled.addAll(hashSet);
            }
            return remoteChannel;
        } catch (IOException e) {
            RVLLog.build(RVLLevel.Error, RVLUtils.RVLModuleName).event("openRemote").error(101, "read config failed: " + e.getMessage()).done();
            return null;
        }
    }

    public String getServer() {
        return this._server;
    }

    public void setPersisted(boolean z) {
        this._persisted = z;
    }

    public void setConnectCallback(RVLRemoteConnectCallback rVLRemoteConnectCallback) {
        this._connectCallback = rVLRemoteConnectCallback;
    }

    @Override // com.taobao.android.riverlogger.inspector.Channel
    public void added() throws Throwable {
        super.added();
        persistServer();
    }

    @Override // com.taobao.android.riverlogger.inspector.Channel
    public void removed() {
        File file;
        super.removed();
        if (!this._persisted || (file = _configFile) == null) {
            return;
        }
        file.delete();
    }

    @Override // com.taobao.android.riverlogger.inspector.Channel
    public void enableChanged() throws Throwable {
        super.enableChanged();
        persistServer();
    }

    private void persistServer() throws Throwable {
        FileWriter fileWriter;
        if (!this._persisted || _configFile == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(InfoServerKey, this._server);
            jSONObject.put(InfoEnabledKey, new JSONArray((Collection<?>) this._enabled));
            String string = jSONObject.toString();
            _configFile.getParentFile().mkdirs();
            FileWriter fileWriter2 = null;
            try {
                try {
                    try {
                        _configFile.createNewFile();
                        fileWriter = new FileWriter(_configFile);
                    } catch (IOException e) {
                        e = e;
                    }
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    fileWriter.write(string);
                    fileWriter.flush();
                    fileWriter.close();
                } catch (IOException e2) {
                    e = e2;
                    fileWriter2 = fileWriter;
                    RVLLog.build(RVLLevel.Warn, RVLUtils.RVLModuleName).event("persistServer", traceId()).error(102, "write config failed: ", e.getMessage()).done();
                    if (fileWriter2 == null) {
                    } else {
                        fileWriter2.close();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileWriter2 = fileWriter;
                    if (fileWriter2 != null) {
                        try {
                            fileWriter2.close();
                        } catch (IOException unused) {
                        }
                    }
                    throw th;
                }
            } catch (IOException unused2) {
            }
        } catch (JSONException e3) {
            RVLLog.build(RVLLevel.Warn, RVLUtils.RVLModuleName).event("persistServer", traceId()).error(101, "write config failed: ", e3.getMessage()).done();
        }
    }

    @Override // com.taobao.android.riverlogger.inspector.Channel
    public void close(String str) {
        super.close(str);
        RVLWebSocketClient rVLWebSocketClient = this._socket;
        if (rVLWebSocketClient != null) {
            rVLWebSocketClient.close();
        }
    }

    private RVLWebSocketClient getSocket() {
        if (this._socket == null) {
            synchronized (this) {
                try {
                    if (this._socket == null) {
                        createSocket();
                    }
                } finally {
                }
            }
        }
        return this._socket;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void socketConnected() {
        RVLRemoteConnectCallback rVLRemoteConnectCallback = this._connectCallback;
        if (rVLRemoteConnectCallback != null) {
            this._connectCallback = null;
            rVLRemoteConnectCallback.finish(true, null);
        }
    }

    @Override // com.taobao.android.riverlogger.inspector.Channel
    public void receiveError(int i, String str) {
        super.receiveError(i, str);
        RVLRemoteConnectCallback rVLRemoteConnectCallback = this._connectCallback;
        if (rVLRemoteConnectCallback != null) {
            this._connectCallback = null;
            rVLRemoteConnectCallback.finish(false, str);
        }
    }

    private void createSocket() {
        this._socket = new RVLWebSocketClient(URI.create(this._server), new WebSocketCallback() { // from class: com.taobao.android.riverlogger.inspector.RemoteChannel.1
            @Override // com.taobao.android.riverlogger.inspector.WebSocketCallback
            public void onSocketOpen() {
                RemoteChannel.this.socketConnected();
            }

            @Override // com.taobao.android.riverlogger.inspector.WebSocketCallback
            public void onSocketMessage(String str) {
                RemoteChannel.this._failCount = 0;
                RemoteChannel.this.receiveMessage(str);
            }

            @Override // com.taobao.android.riverlogger.inspector.WebSocketCallback
            public void onSocketError(String str) {
                if (TextUtils.isEmpty(str)) {
                    str = "WebSocket error";
                }
                RemoteChannel.this.receiveError(-1, str);
                RemoteChannel.this._socket = null;
            }

            @Override // com.taobao.android.riverlogger.inspector.WebSocketCallback
            public void onSocketClose(int i, String str) {
                RemoteChannel.access$108(RemoteChannel.this);
                if (i == 4040) {
                    str = "Debug page is closed";
                } else if (TextUtils.isEmpty(str)) {
                    str = "WebSocket closed";
                }
                RemoteChannel.this.receiveError(i, str);
                if (i != 4040) {
                    if (RemoteChannel.this._failCount >= 3) {
                        RemoteChannel.this.close("connect failed");
                    }
                } else {
                    RemoteChannel.this.close(str);
                }
                RemoteChannel.this._socket = null;
            }
        });
        if (this._isAdded) {
            sendClientInfo();
        }
    }

    @Override // com.taobao.android.riverlogger.inspector.Channel
    public void sendMessage(@NonNull String str, @NonNull MessagePriority messagePriority) {
        RVLWebSocketClient socket = getSocket();
        if (socket != null) {
            socket.send(str, messagePriority);
        }
    }
}
