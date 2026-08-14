package com.taobao.android.riverlogger;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class RVLRemoteInfo {
    private final String _connectId;
    private final String _server;

    public interface CommandFilter {
        boolean filter(@NonNull String str, @Nullable String str2);
    }

    public CommandFilter getFilter() {
        return null;
    }

    public boolean getPersisted() {
        return false;
    }

    public boolean getTrustServer() {
        return false;
    }

    public void setPersisted(boolean z) {
    }

    public RVLRemoteInfo(@NonNull String str, @NonNull String str2) {
        this._server = str;
        this._connectId = str2;
    }

    @Deprecated
    public RVLRemoteInfo(@NonNull String str, @Nullable CommandFilter commandFilter) {
        this._server = str;
        this._connectId = "";
    }

    @Deprecated
    public static RVLRemoteInfo parse(String str) {
        return new RVLRemoteInfo("", "");
    }

    public static RVLRemoteInfo parse(JSONObject jSONObject) {
        return new RVLRemoteInfo("", "");
    }

    public static RVLRemoteInfo CreateTrustServer(@NonNull String str, @Nullable CommandFilter commandFilter) {
        return new RVLRemoteInfo("", "");
    }

    public String getServer() {
        return this._server;
    }

    public String getConnectId() {
        return this._connectId;
    }
}
