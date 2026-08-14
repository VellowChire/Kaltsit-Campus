package p007cj.mobile;

import android.app.Activity;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import java.io.IOException;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;
import p007cj.mobile.listener.CJVideoContentListener;
import p007cj.mobile.p010ad.KSSDK;
import p007cj.mobile.utils.Common;
import p007cj.mobile.utils.HttpCallback;
import p007cj.mobile.utils.HttpCommon;
import p007cj.mobile.utils.HttpUtils;
import p007cj.mobile.utils.LogUtils;
import p007cj.mobile.utils.SPUtils;

/* JADX INFO: loaded from: classes.dex */
public class CJVideoContent {
    public Activity activity;
    public String cjPosId;
    public String code;
    public JSONArray data;
    public String errMsg;
    public Handler handler = new Handler() { // from class: cj.mobile.CJVideoContent.2
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            int i = message.what;
            if (i == 1) {
                CJVideoContent.this.listener.onError(CJVideoContent.this.code, CJVideoContent.this.errMsg);
            } else {
                if (i != 2) {
                    return;
                }
                CJVideoContent cJVideoContent = CJVideoContent.this;
                cJVideoContent.sort(cJVideoContent.data);
            }
        }
    };
    public KSSDK kssdk;
    public CJVideoContentListener listener;
    public String requestId;

    private void loadKs(String str) {
        if (this.kssdk == null) {
            this.kssdk = new KSSDK();
        }
        this.kssdk.loadVideoContent(this.activity, str, this.listener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sort(JSONArray jSONArray) {
        int length = jSONArray == null ? 0 : jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            String strOptString = jSONObjectOptJSONObject.optString("plat");
            String strOptString2 = jSONObjectOptJSONObject.optString("id");
            if (strOptString.indexOf("-") > 0) {
                strOptString = strOptString.substring(0, strOptString.indexOf("-"));
            }
            strOptString.hashCode();
            if (strOptString.equals("ks") && !TextUtils.isEmpty(strOptString2) && Common.isLoadKS) {
                loadKs(strOptString2.trim());
                return;
            }
        }
        HttpUtils.sendHttpTask(this.activity, this.cjPosId, 0, this.requestId, 0L);
        this.code = "CJ-10004";
        this.errMsg = "广告填充失败，请稍后尝试~";
        this.handler.sendEmptyMessage(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toJson(String str, String str2) {
        try {
            LogUtils.logV("videoContent-http", str);
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("code");
            String strOptString = jSONObject.optString("message");
            if (iOptInt != 1) {
                this.code = "CJ-" + iOptInt;
                this.errMsg = strOptString;
                this.handler.sendEmptyMessage(1);
                return;
            }
            this.data = jSONObject.optJSONArray("data");
            if (str2.equals("")) {
                this.requestId = jSONObject.optString("rId");
            } else {
                this.requestId = str2;
            }
            JSONArray jSONArray = this.data;
            if (jSONArray != null && jSONArray.length() != 0) {
                this.handler.sendEmptyMessage(2);
                return;
            }
            this.code = "CJ-10003";
            this.errMsg = "联系开发人员检查配置,广告位id'" + this.cjPosId + DXBindingXConstant.SINGLE_QUOTE;
            this.handler.sendEmptyMessage(1);
        } catch (Exception unused) {
            this.code = "CJ-10002";
            this.errMsg = "数据解析失败";
            this.handler.sendEmptyMessage(1);
        }
    }

    public void loadVideoContent(final Activity activity, String str, CJVideoContentListener cJVideoContentListener) {
        this.activity = activity;
        this.cjPosId = str;
        this.listener = cJVideoContentListener;
        HashMap map = new HashMap();
        map.put("appKey", Common.appKey);
        map.put("advertId", str);
        HttpUtils.httpPost(activity, HttpCommon.Http_getAd, map, new HttpCallback() { // from class: cj.mobile.CJVideoContent.1
            @Override // p007cj.mobile.utils.HttpCallback
            public void onError(IOException iOException) {
                if (SPUtils.getString(activity, "ad" + CJVideoContent.this.cjPosId).equals("")) {
                    CJVideoContent.this.code = "CJ-10001";
                    CJVideoContent.this.errMsg = "网络状态较差，请稍后重试~";
                    CJVideoContent.this.handler.sendEmptyMessage(1);
                } else {
                    CJVideoContent.this.toJson(SPUtils.getString(activity, "ad" + CJVideoContent.this.cjPosId), Common.createRequestId());
                }
            }

            @Override // p007cj.mobile.utils.HttpCallback
            public void onSuccess(String str2) {
                CJVideoContent.this.toJson(str2, "");
                SPUtils.putString(activity, "ad" + CJVideoContent.this.cjPosId, str2);
            }
        });
    }
}
