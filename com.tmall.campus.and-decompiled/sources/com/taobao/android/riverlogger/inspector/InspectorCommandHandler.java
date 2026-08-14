package com.taobao.android.riverlogger.inspector;

import androidx.annotation.NonNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public interface InspectorCommandHandler {
    void handle(@NonNull JSONObject jSONObject, @NonNull InspectorCommandContext inspectorCommandContext);
}
