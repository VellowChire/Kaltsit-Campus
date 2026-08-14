package com.taobao.android.weex_ability;

import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex.WeexCallback;
import com.taobao.android.weex.WeexInstanceImpl;
import com.taobao.android.weex.WeexValue;
import com.taobao.android.weex.module.WeexInnerModule;
import com.taobao.weaver.broadcast.MessageCallback;
import com.taobao.weaver.broadcast.MessageChannel;
import java.util.HashMap;
import java.util.Map;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: loaded from: classes6.dex */
public final class WXBroadcastModule extends WeexInnerModule {
    private static final String CHANNEL_INSTANCE_ID = "instanceId";
    private static final String CHANNEL_KEY = "name";
    private static final String CHANNEL_MESSAGE = "message";
    private static final String MESSAGE = "message";
    public static final String[] METHODS = {"createChannel", "onMessage", "postMessage", "closeChannel", "close"};
    public static final String NAME = "broadcast";
    private static final String RESULT = "result";
    private Map<String, MessageChannel> messageTokenChannels = new HashMap();

    @Override // com.taobao.android.weex.module.WeexInnerModule
    public WeexValue callModuleMethod(WeexInstanceImpl weexInstanceImpl, String str, String str2, WeexValue[] weexValueArr) throws Exception {
        str2.hashCode();
        switch (str2) {
            case "onMessage":
                argCount(weexValueArr, 3);
                onMessage(getArg(weexValueArr, 0).toJSONObjectOrNull(), getCallback(weexValueArr, 1), getCallback(weexValueArr, 2));
                break;
            case "createChannel":
                argCount(weexValueArr, 3);
                createChannel(getArg(weexValueArr, 0).toJSONObjectOrNull(), getCallback(weexValueArr, 1), getCallback(weexValueArr, 2));
                break;
            case "closeChannel":
                argCount(weexValueArr, 1);
                closeChannel(getArg(weexValueArr, 0).toJSONObjectOrNull());
                break;
            case "close":
                argCount(weexValueArr, 1);
                close(getArg(weexValueArr, 0).toJSONObjectOrNull());
                break;
            case "postMessage":
                argCount(weexValueArr, 3);
                postMessage(getArg(weexValueArr, 0).toJSONObjectOrNull(), getCallback(weexValueArr, 1), getCallback(weexValueArr, 2));
                break;
        }
        return null;
    }

    private void createChannel(JSONObject jSONObject, WeexCallback weexCallback, WeexCallback weexCallback2) {
        if (getWeexInstance().getContext() == null || jSONObject == null || TextUtils.isEmpty(jSONObject.getString("name")) || TextUtils.isEmpty(jSONObject.getString("instanceId"))) {
            if (weexCallback2 != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("result", (Object) BiddingConst.ADN_ID.OTHER);
                jSONObject2.put("message", (Object) "channel args error");
                weexCallback2.invoke(jSONObject2);
            }
            if (weexCallback != null) {
                weexCallback.release();
                return;
            }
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
                    if (weexCallback2 != null) {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("result", (Object) BiddingConst.ADN_ID.OTHER);
                        jSONObject3.put("message", (Object) "channel error token has been used");
                        weexCallback2.invoke(jSONObject3);
                    }
                    if (weexCallback != null) {
                        weexCallback.release();
                    }
                    return;
                }
                this.messageTokenChannels.put(string2, new MessageChannel(getWeexInstance().getContext(), string, null));
                if (weexCallback != null) {
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("result", (Object) "0");
                    jSONObject4.put("message", (Object) "channel create success");
                    weexCallback.invoke(jSONObject4);
                }
                if (weexCallback2 != null) {
                    weexCallback2.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void onMessage(JSONObject jSONObject, final WeexCallback weexCallback, WeexCallback weexCallback2) {
        if (this.messageTokenChannels == null) {
            return;
        }
        String string = jSONObject.getString("instanceId");
        if (TextUtils.isEmpty(string)) {
            if (weexCallback2 != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("result", (Object) BiddingConst.ADN_ID.OTHER);
                jSONObject2.put("message", (Object) "channel token empty error");
                weexCallback2.invoke(jSONObject2);
            }
            if (weexCallback != null) {
                weexCallback.release();
                return;
            }
            return;
        }
        MessageChannel messageChannel = this.messageTokenChannels.get(string);
        if (messageChannel != null) {
            if (weexCallback2 != null) {
                weexCallback2.release();
            }
            messageChannel.setCallback(new MessageCallback() { // from class: com.taobao.android.weex_ability.WXBroadcastModule.1
                @Override // com.taobao.weaver.broadcast.MessageCallback
                public void onMessage(Object obj) {
                    if (weexCallback != null) {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("result", (Object) "0");
                        jSONObject3.put("message", obj);
                        weexCallback.invokeAndKeepAlive(obj);
                    }
                }
            });
            return;
        }
        if (weexCallback2 != null) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("result", (Object) BiddingConst.ADN_ID.OTHER);
            jSONObject3.put("message", (Object) "channel token not exist");
            weexCallback2.invoke(jSONObject3);
        }
        if (weexCallback != null) {
            weexCallback.release();
        }
    }

    private void postMessage(JSONObject jSONObject, WeexCallback weexCallback, WeexCallback weexCallback2) {
        if (this.messageTokenChannels == null) {
            return;
        }
        if (TextUtils.isEmpty(jSONObject.getString("instanceId")) || !jSONObject.containsKey("message")) {
            if (weexCallback2 != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("result", (Object) BiddingConst.ADN_ID.OTHER);
                jSONObject2.put("message", (Object) "post message args error");
                weexCallback2.invoke(jSONObject2);
            }
            if (weexCallback != null) {
                weexCallback.release();
                return;
            }
            return;
        }
        String string = jSONObject.getString("instanceId");
        Object obj = jSONObject.get("message");
        MessageChannel messageChannel = this.messageTokenChannels.get(string);
        if (messageChannel == null) {
            if (weexCallback2 != null) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("result", (Object) BiddingConst.ADN_ID.OTHER);
                jSONObject3.put("message", (Object) "channel token not exist");
                weexCallback2.invoke(jSONObject3);
            }
            if (weexCallback != null) {
                weexCallback.release();
                return;
            }
            return;
        }
        messageChannel.postMessage(obj);
        if (weexCallback != null) {
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("result", (Object) "0");
            jSONObject4.put("message", (Object) "post message success");
            weexCallback.invoke(jSONObject4);
        }
        if (weexCallback2 != null) {
            weexCallback2.release();
        }
    }

    private void closeChannel(JSONObject jSONObject) {
        close(jSONObject);
    }

    private void close(JSONObject jSONObject) {
        if (jSONObject == null || this.messageTokenChannels == null || !jSONObject.containsKey("instanceId")) {
            return;
        }
        MessageChannel messageChannelRemove = this.messageTokenChannels.remove(jSONObject.getString("instanceId"));
        if (messageChannelRemove != null) {
            messageChannelRemove.close();
        }
    }

    @Override // com.taobao.android.weex.module.WeexInnerModule, com.taobao.android.weex.WeexModule
    public void onMainThreadDestroy() {
        super.onMainThreadDestroy();
        Map<String, MessageChannel> map = this.messageTokenChannels;
        if (map != null) {
            for (Map.Entry<String, MessageChannel> entry : map.entrySet()) {
                if (entry.getValue() != null) {
                    entry.getValue().close();
                }
            }
            this.messageTokenChannels.clear();
        }
    }
}
