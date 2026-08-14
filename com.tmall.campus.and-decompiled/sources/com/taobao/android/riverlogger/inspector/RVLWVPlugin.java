package com.taobao.android.riverlogger.inspector;

import android.os.Handler;
import android.os.Looper;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.taobao.android.riverlogger.RVLLogAPI;
import com.taobao.android.riverlogger.RVLRemoteConnectCallback;
import com.taobao.android.riverlogger.internal.RVLUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class RVLWVPlugin extends WVApiPlugin {
    private LocalChannel _localChannel;
    private final Handler mainHandler = new Handler(Looper.getMainLooper());

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, final WVCallBackContext wVCallBackContext) {
        String strOptString;
        String strOptString2;
        if (TextUtils.equals(str, "openRemote")) {
            JSONObject json = RVLUtils.parseJSON(str2);
            if (json != null) {
                strOptString = json.optString("server");
                if (strOptString.isEmpty()) {
                    strOptString = json.optString("appWsUrl");
                    strOptString2 = json.optString("debugId");
                } else {
                    strOptString2 = json.optString("id");
                }
            } else {
                strOptString = null;
                strOptString2 = null;
            }
            RVLLogAPI.openRemote(strOptString, strOptString2, new RVLRemoteConnectCallback() { // from class: com.taobao.android.riverlogger.inspector.RVLWVPlugin.1
                @Override // com.taobao.android.riverlogger.RVLRemoteConnectCallback
                public void finish(final boolean z, @Nullable final String str3) {
                    RVLWVPlugin.this.mainHandler.post(new Runnable() { // from class: com.taobao.android.riverlogger.inspector.RVLWVPlugin.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            WVResult wVResult = new WVResult();
                            if (z) {
                                wVCallBackContext.success(wVResult);
                                return;
                            }
                            String str4 = str3;
                            if (str4 == null) {
                                str4 = "Unknown error";
                            }
                            wVResult.addData("msg", str4);
                            wVCallBackContext.error(wVResult);
                        }
                    });
                }
            });
            return true;
        }
        if (TextUtils.equals(str, "postLocalMessage")) {
            getLocalChannel().postLocalMessage(RVLUtils.parseJSON(str2), new CommandCallback() { // from class: com.taobao.android.riverlogger.inspector.RVLWVPlugin.2
                @Override // com.taobao.android.riverlogger.inspector.CommandCallback
                public void invoke(final JSONObject jSONObject) {
                    RVLWVPlugin.this.mainHandler.post(new Runnable() { // from class: com.taobao.android.riverlogger.inspector.RVLWVPlugin.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            WVResult wVResult = new WVResult();
                            wVResult.setData(jSONObject);
                            wVCallBackContext.success(wVResult);
                        }
                    });
                }
            });
            return true;
        }
        if (!TextUtils.equals(str, "subscribeLocalMessage")) {
            return false;
        }
        getLocalChannel().subscribeLocalMessage(RVLUtils.parseJSON(str2), new CommandCallback() { // from class: com.taobao.android.riverlogger.inspector.RVLWVPlugin.3
            @Override // com.taobao.android.riverlogger.inspector.CommandCallback
            public void invoke(final JSONObject jSONObject) {
                RVLWVPlugin.this.mainHandler.post(new Runnable() { // from class: com.taobao.android.riverlogger.inspector.RVLWVPlugin.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        WVResult wVResult = new WVResult();
                        wVResult.setData(jSONObject);
                        wVResult.setSuccess();
                        wVCallBackContext.successAndKeepAlive(wVResult.toJsonString());
                    }
                });
            }
        });
        return true;
    }

    private LocalChannel getLocalChannel() {
        if (this._localChannel == null) {
            this._localChannel = new LocalChannel();
        }
        return this._localChannel;
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin, com.uc.webview.export.extension.IEmbedViewContainer.OnStateChangedListener
    public void onDestroy() {
        super.onDestroy();
        LocalChannel localChannel = this._localChannel;
        if (localChannel != null) {
            localChannel.close("local page close");
        }
    }
}
