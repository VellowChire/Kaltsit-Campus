package p007cj.mobile.p010ad.supply.interstitial;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import java.io.IOException;
import java.util.HashMap;
import org.json.JSONObject;
import p007cj.mobile.p010ad.supply.Bean;
import p007cj.mobile.p010ad.supply.SupplyCommon;
import p007cj.mobile.utils.AdType;
import p007cj.mobile.utils.Common;
import p007cj.mobile.utils.HttpCallback;
import p007cj.mobile.utils.HttpCommon;
import p007cj.mobile.utils.HttpUtils;
import p007cj.mobile.utils.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public class Interstitial {
    public Bean bean;
    public String cjPosId;
    public String code;
    public Context context;
    public InterstitialDialog dialog;
    public Handler handler = new Handler(Looper.getMainLooper()) { // from class: cj.mobile.ad.supply.interstitial.Interstitial.2
        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            int i = message.what;
            if (i == 100) {
                Interstitial interstitial = Interstitial.this;
                interstitial.getInterstitialView(interstitial.context);
            } else {
                if (i != 101) {
                    return;
                }
                Interstitial.this.listener.onError(Interstitial.this.code, Interstitial.this.message);
            }
        }
    };
    public InterstitialListener listener;
    public String message;
    public String requestId;

    /* JADX INFO: Access modifiers changed from: private */
    public void getInterstitialView(Context context) {
        this.listener.onLoad();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toJson(Context context, String str, InterstitialListener interstitialListener) throws Exception {
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.optInt("code") == 1) {
            this.bean = SupplyCommon.toBean(jSONObject.optJSONObject("data"));
            this.handler.sendEmptyMessage(100);
            return;
        }
        this.code = jSONObject.optInt("code") + "";
        this.message = jSONObject.optString("message");
        this.handler.sendEmptyMessage(101);
    }

    public void loadInterstitial(final Context context, String str, String str2, final InterstitialListener interstitialListener) {
        this.requestId = str2;
        this.listener = interstitialListener;
        this.context = context;
        this.cjPosId = str;
        HashMap map = new HashMap();
        map.put("rid", str2);
        map.put("adType", Integer.valueOf(AdType.Interstitial));
        map.put("appKey", Common.appKey);
        map.put("adKey", str);
        map.put("timestamp", Long.valueOf(System.currentTimeMillis() / 1000));
        HttpUtils.httpPost(context, HttpCommon.supMat, map, new HttpCallback() { // from class: cj.mobile.ad.supply.interstitial.Interstitial.1
            @Override // p007cj.mobile.utils.HttpCallback
            public void onError(IOException iOException) {
                Interstitial.this.code = "1001";
                Interstitial.this.message = "网络获取失败";
                Interstitial.this.handler.sendEmptyMessage(101);
            }

            @Override // p007cj.mobile.utils.HttpCallback
            public void onSuccess(String str3) {
                LogUtils.logV("supply-splash-http", str3);
                try {
                    Interstitial.this.toJson(context, str3, interstitialListener);
                } catch (Exception e) {
                    e.printStackTrace();
                    Interstitial.this.code = "1002";
                    Interstitial.this.message = "数据解析错误";
                    Interstitial.this.handler.sendEmptyMessage(101);
                }
            }
        });
    }

    public void show(Activity activity) {
        InterstitialDialog interstitialDialog = new InterstitialDialog(activity, this.bean, this.cjPosId, this.requestId, this.listener);
        this.dialog = interstitialDialog;
        interstitialDialog.show();
    }
}
