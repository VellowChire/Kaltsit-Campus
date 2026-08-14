package com.taobao.mtop.wvplugin;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.text.TextUtils;
import anet.channel.request.ByteArrayEntry;
import anetwork.channel.NetworkCallBack$FinishListener;
import anetwork.channel.NetworkCallBack$ProgressListener;
import anetwork.channel.NetworkEvent$FinishEvent;
import anetwork.channel.NetworkEvent$ProgressEvent;
import anetwork.channel.degrade.DegradableNetwork;
import anetwork.channel.entity.RequestImpl;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.ubixnow.ooooo.o0O0o;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import mtopsdk.common.util.StringUtils;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.global.SDKConfig;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class ANetBridge {
    public Context mContext = SDKConfig.getInstance().getGlobalContext();
    public Handler mHandler = new Handler(Looper.getMainLooper()) { // from class: com.taobao.mtop.wvplugin.ANetBridge.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            Bundle data = message.getData();
            WVResult wVResult = new WVResult();
            wVResult.addData(o0O0o.o000o000, String.valueOf(data.getInt(o0O0o.o000o000, 0)));
            String string = data.getString("status");
            if (TextUtils.isEmpty(string)) {
                wVResult.addData("status", string);
            }
            int i = message.what;
            if (i == -1) {
                wVResult.addData("ret", new JSONArray().put("HY_FAILED"));
                ANetBridge.this.mJsContext.error(wVResult);
            } else if (i == 1) {
                wVResult.addData("ret", new JSONArray().put("HY_SUCCESS"));
                wVResult.addData("content", data.getString("content"));
                ANetBridge.this.mJsContext.success(wVResult);
            }
        }
    };
    public WVCallBackContext mJsContext;

    public class NetworkListener implements NetworkCallBack$FinishListener, NetworkCallBack$ProgressListener {
        public ByteArrayOutputStream outStream;

        public NetworkListener() {
            this.outStream = new ByteArrayOutputStream();
        }

        @Override // anetwork.channel.NetworkCallBack$FinishListener
        public void onFinished(NetworkEvent$FinishEvent networkEvent$FinishEvent, Object obj) {
            Message messageObtainMessage = ANetBridge.this.mHandler.obtainMessage();
            Bundle bundle = new Bundle();
            try {
                if (networkEvent$FinishEvent.getHttpCode() > 0) {
                    messageObtainMessage.what = 1;
                    bundle.putString("content", new String(this.outStream.toByteArray(), "UTF-8"));
                } else {
                    messageObtainMessage.what = -1;
                }
            } catch (UnsupportedEncodingException unused) {
                TBSdkLog.m86610e("ANetBridge", "ByteArray -> String Error");
            }
            bundle.putInt(o0O0o.o000o000, networkEvent$FinishEvent.getHttpCode());
            bundle.putString("status", networkEvent$FinishEvent.getDesc());
            messageObtainMessage.setData(bundle);
            ANetBridge.this.mHandler.sendMessage(messageObtainMessage);
        }

        @Override // anetwork.channel.NetworkCallBack$ProgressListener
        public void onDataReceived(NetworkEvent$ProgressEvent networkEvent$ProgressEvent, Object obj) {
            this.outStream.write(networkEvent$ProgressEvent.getBytedata(), 0, networkEvent$ProgressEvent.getSize());
        }
    }

    public void sendRequest(WVCallBackContext wVCallBackContext, String str) {
        if (TBSdkLog.isPrintLog()) {
            TBSdkLog.m86607d("ANetBridge", "Send Params: " + str);
        }
        this.mJsContext = wVCallBackContext;
        RequestImpl params = parseParams(str);
        if (params == null) {
            this.mHandler.sendEmptyMessage(-1);
        }
        new DegradableNetwork(this.mContext).asyncSend(params, null, null, new NetworkListener());
    }

    public final RequestImpl parseParams(String str) {
        byte[] bytes;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("url");
            String string2 = jSONObject.getString("method");
            RequestImpl requestImpl = new RequestImpl(string);
            requestImpl.setMethod(string2);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(ProtocolConst.VAL_POSITION_HEADER);
            if (jSONObjectOptJSONObject != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String string3 = jSONObjectOptJSONObject.getString(next);
                    if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(string3)) {
                        requestImpl.addHeader(next, string3);
                    }
                }
            }
            if ("POST".equals(string2)) {
                String string4 = jSONObject.getString("data");
                if (!StringUtils.isBlank(string4)) {
                    try {
                        bytes = string4.getBytes("UTF-8");
                    } catch (UnsupportedEncodingException e) {
                        e.printStackTrace();
                        bytes = null;
                    }
                    if (bytes != null) {
                        requestImpl.setBodyEntry(new ByteArrayEntry(bytes));
                    }
                }
            }
            return requestImpl;
        } catch (JSONException unused) {
            TBSdkLog.m86610e("ANetBridge", "parseParams error, param=" + str);
            return null;
        }
    }
}
