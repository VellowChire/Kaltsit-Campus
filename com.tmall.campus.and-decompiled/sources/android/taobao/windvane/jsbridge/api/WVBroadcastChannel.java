package android.taobao.windvane.jsbridge.api;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import com.taobao.weaver.broadcast.MessageCallback;
import com.taobao.weaver.broadcast.MessageChannel;
import java.util.HashMap;
import java.util.Map;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: loaded from: classes.dex */
public class WVBroadcastChannel extends WVApiPlugin {
    public Map<String, MessageChannel> messageTokenChannels = new HashMap();

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        try {
            JSONObject object = JSON.parseObject(str2);
            if ("createChannel".equals(str)) {
                createChannel(object, wVCallBackContext);
            } else if ("closeChannel".equals(str)) {
                closeChannel(object);
            } else {
                if (!"postMessage".equals(str)) {
                    return false;
                }
                postMessage(object, wVCallBackContext);
            }
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            return true;
        }
    }

    public void createChannel(JSONObject jSONObject, WVCallBackContext wVCallBackContext) {
        if (wVCallBackContext == null || wVCallBackContext.getWebview().getContext() == null || jSONObject == null || TextUtils.isEmpty(jSONObject.getString("name")) || TextUtils.isEmpty(jSONObject.getString("instanceId"))) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("result", (Object) BiddingConst.ADN_ID.OTHER);
            jSONObject2.put("message", (Object) "channel args error");
            wVCallBackContext.error(new WVResult(jSONObject2.toJSONString()));
            return;
        }
        synchronized (this) {
            try {
                if (this.messageTokenChannels == null) {
                    this.messageTokenChannels = new HashMap();
                }
                String string = jSONObject.getString("name");
                String string2 = jSONObject.getString("instanceId");
                if (this.messageTokenChannels.get(string2) != null) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("result", (Object) BiddingConst.ADN_ID.OTHER);
                    jSONObject3.put("message", (Object) "channel error token has been used");
                    wVCallBackContext.error(jSONObject3.toJSONString());
                    return;
                }
                this.messageTokenChannels.put(string2, new MessageChannel(wVCallBackContext.getWebview().getContext(), string, null));
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("result", (Object) "0");
                jSONObject4.put("message", (Object) "channel create success");
                wVCallBackContext.success(jSONObject4.toJSONString());
                onMessage(jSONObject, wVCallBackContext);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void onMessage(JSONObject jSONObject, final WVCallBackContext wVCallBackContext) {
        if (this.messageTokenChannels == null) {
            return;
        }
        final String string = jSONObject.getString("instanceId");
        if (TextUtils.isEmpty(string)) {
            if (wVCallBackContext != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("result", (Object) BiddingConst.ADN_ID.OTHER);
                jSONObject2.put("message", (Object) "channel token empty error");
                wVCallBackContext.error(jSONObject2.toJSONString());
                return;
            }
            return;
        }
        MessageChannel messageChannel = this.messageTokenChannels.get(string);
        if (messageChannel != null) {
            messageChannel.setCallback(new MessageCallback() { // from class: android.taobao.windvane.jsbridge.api.WVBroadcastChannel.1
                @Override // com.taobao.weaver.broadcast.MessageCallback
                public void onMessage(Object obj) {
                    if (wVCallBackContext != null) {
                        String str = "Broadcast.Message." + string;
                        String jSONString = JSON.toJSONString(obj);
                        RVLLog.build(RVLLevel.Error, "WVBroadcast").event(str).append("params", jSONString).done();
                        wVCallBackContext.fireEvent(str, jSONString);
                    }
                }
            });
        } else if (wVCallBackContext != null) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("result", (Object) BiddingConst.ADN_ID.OTHER);
            jSONObject3.put("message", (Object) "channel token not exist");
            wVCallBackContext.error(jSONObject3.toJSONString());
        }
    }

    public void postMessage(JSONObject jSONObject, WVCallBackContext wVCallBackContext) {
        if (this.messageTokenChannels == null) {
            return;
        }
        if (TextUtils.isEmpty(jSONObject.getString("instanceId")) || !jSONObject.containsKey("message")) {
            if (wVCallBackContext != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("result", (Object) BiddingConst.ADN_ID.OTHER);
                jSONObject2.put("message", (Object) "post message args error");
                wVCallBackContext.error(jSONObject2.toJSONString());
                return;
            }
            return;
        }
        String string = jSONObject.getString("instanceId");
        Object obj = jSONObject.get("message");
        MessageChannel messageChannel = this.messageTokenChannels.get(string);
        if (messageChannel == null) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("result", (Object) BiddingConst.ADN_ID.OTHER);
            jSONObject3.put("message", (Object) "channel token not exist");
            wVCallBackContext.error(jSONObject3.toJSONString());
            return;
        }
        messageChannel.postMessage(obj);
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("result", (Object) "0");
        jSONObject4.put("message", (Object) "post message success");
        wVCallBackContext.success(jSONObject4.toJSONString());
    }

    public void closeChannel(JSONObject jSONObject) {
        if (jSONObject == null || this.messageTokenChannels == null) {
            return;
        }
        MessageChannel messageChannelRemove = this.messageTokenChannels.remove(jSONObject.getString("instanceId"));
        if (messageChannelRemove != null) {
            messageChannelRemove.close();
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin, com.uc.webview.export.extension.IEmbedViewContainer.OnStateChangedListener
    public void onDestroy() {
        Map<String, MessageChannel> map = this.messageTokenChannels;
        if (map != null) {
            for (Map.Entry<String, MessageChannel> entry : map.entrySet()) {
                if (entry.getValue() != null) {
                    entry.getValue().close();
                }
            }
            this.messageTokenChannels.clear();
        }
        super.onDestroy();
    }
}
