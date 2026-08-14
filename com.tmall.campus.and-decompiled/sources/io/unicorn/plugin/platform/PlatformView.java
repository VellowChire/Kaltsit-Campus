package io.unicorn.plugin.platform;

import android.annotation.SuppressLint;
import android.view.View;
import androidx.annotation.NonNull;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public interface PlatformView {
    void dispose();

    View getView();

    void onActivityDestroy();

    void onActivityPause();

    void onActivityResume();

    void onActivityStart();

    void onActivityStop();

    @SuppressLint({"NewApi"})
    void onFlutterViewAttached(@NonNull View view);

    @SuppressLint({"NewApi"})
    void onFlutterViewDetached();

    @SuppressLint({"NewApi"})
    @Deprecated
    void onInputConnectionLocked();

    @SuppressLint({"NewApi"})
    @Deprecated
    void onInputConnectionUnlocked();

    @Deprecated
    void onPause();

    void onReceivedMessage(String str, JSONArray jSONArray, BridgeCallback bridgeCallback);

    @Deprecated
    void onReceivedMessage(String str, JSONObject jSONObject, BridgeCallback bridgeCallback);

    @Deprecated
    void onReceivedRender(JSONArray jSONArray, BridgeCallback bridgeCallback);

    @Deprecated
    void onReceivedRender(JSONObject jSONObject, BridgeCallback bridgeCallback);

    @Deprecated
    void onResume();

    void onUpdateAttrs(Map<String, String> map);
}
