package p007cj.mobile.content;

import android.app.Activity;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.weex_framework.util.AtomString;
import mtopsdk.security.util.SignConstants;
import org.json.JSONObject;
import p007cj.mobile.CJRewardVideo;
import p007cj.mobile.dialog.LoadingDialog;
import p007cj.mobile.listener.CJRewardListener;

/* JADX INFO: loaded from: classes.dex */
public class JSListener {
    public Activity activity;
    public CJRewardVideo cwRewardVideo = CJRewardVideo.getInstance();
    public LoadingDialog dialog;
    public boolean isOnLoadReward;
    public String rewardId;
    public WebView webView;

    public JSListener(Activity activity, WebView webView, String str) {
        this.activity = activity;
        this.dialog = new LoadingDialog(activity);
        this.webView = webView;
        this.rewardId = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadReward(final Object obj) {
        this.dialog.show();
        this.cwRewardVideo.setListener(new CJRewardListener() { // from class: cj.mobile.content.JSListener.3
            @Override // p007cj.mobile.listener.CJRewardListener
            public void onClick() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("eventType", AtomString.ATOM_EXT_onClick);
                    jSONObject.put("adType", MediationConstant.RIT_TYPE_REWARD_VIDEO);
                    JSListener jSListener = JSListener.this;
                    jSListener.callBackAd(jSListener.activity, jSONObject);
                } catch (Exception unused) {
                }
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onClose() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("eventType", "onClose");
                    jSONObject.put("adType", MediationConstant.RIT_TYPE_REWARD_VIDEO);
                    JSListener jSListener = JSListener.this;
                    jSListener.callBackAd(jSListener.activity, jSONObject);
                } catch (Exception unused) {
                }
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onError(String str, String str2) {
                JSListener.this.dialog.dismiss();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("eventType", MessageID.onError);
                    jSONObject.put("adType", MediationConstant.RIT_TYPE_REWARD_VIDEO);
                    jSONObject.put("code", str);
                    jSONObject.put("msg", str2);
                    JSListener jSListener = JSListener.this;
                    jSListener.callBackAd(jSListener.activity, jSONObject);
                } catch (Exception unused) {
                }
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onLoad() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("eventType", "onLoad");
                    jSONObject.put("adType", MediationConstant.RIT_TYPE_REWARD_VIDEO);
                    JSListener jSListener = JSListener.this;
                    jSListener.callBackAd(jSListener.activity, jSONObject);
                } catch (Exception unused) {
                }
                if (JSListener.this.isOnLoadReward) {
                    JSListener.this.isOnLoadReward = false;
                    JSListener.this.cwRewardVideo.showAd(JSListener.this.activity);
                }
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onReward(String str) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("eventType", "onReward");
                    jSONObject.put("adType", MediationConstant.RIT_TYPE_REWARD_VIDEO);
                    jSONObject.put(SignConstants.MIDDLE_PARAM_REQUEST_ID, str);
                    jSONObject.put("index", obj);
                    JSListener jSListener = JSListener.this;
                    jSListener.callBackAd(jSListener.activity, jSONObject);
                } catch (Exception unused) {
                }
                CJRewardListener cJRewardListener = ContentCommon.rewardListener;
                if (cJRewardListener != null) {
                    cJRewardListener.onReward(str);
                }
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onShow() {
                JSListener.this.dialog.dismiss();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("eventType", MessageID.onShow);
                    jSONObject.put("adType", MediationConstant.RIT_TYPE_REWARD_VIDEO);
                    JSListener jSListener = JSListener.this;
                    jSListener.callBackAd(jSListener.activity, jSONObject);
                } catch (Exception unused) {
                }
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onVideoEnd() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("eventType", "onVideoEnd");
                    jSONObject.put("adType", MediationConstant.RIT_TYPE_REWARD_VIDEO);
                    JSListener jSListener = JSListener.this;
                    jSListener.callBackAd(jSListener.activity, jSONObject);
                } catch (Exception unused) {
                }
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onVideoStart() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("eventType", "onVideoStart");
                    jSONObject.put("adType", MediationConstant.RIT_TYPE_REWARD_VIDEO);
                    JSListener jSListener = JSListener.this;
                    jSListener.callBackAd(jSListener.activity, jSONObject);
                } catch (Exception unused) {
                }
            }
        });
        if (this.cwRewardVideo.isValid()) {
            this.cwRewardVideo.showAd(this.activity);
        } else {
            if (this.cwRewardVideo.isLoading()) {
                this.isOnLoadReward = true;
                return;
            }
            this.isOnLoadReward = true;
            this.cwRewardVideo.setMainActivity(this.activity);
            this.cwRewardVideo.loadAd(this.rewardId);
        }
    }

    @JavascriptInterface
    public void backInGame() {
        this.activity.runOnUiThread(new Runnable() { // from class: cj.mobile.content.JSListener.2
            @Override // java.lang.Runnable
            public void run() {
                JSListener.this.activity.finish();
            }
        });
    }

    public void callBackAd(Activity activity, final JSONObject jSONObject) {
        activity.runOnUiThread(new Runnable() { // from class: cj.mobile.content.JSListener.4
            @Override // java.lang.Runnable
            public void run() {
                JSListener.this.webView.loadUrl("javascript:loadAdResultCallbackInGame(" + jSONObject + ")");
            }
        });
    }

    @JavascriptInterface
    public void loadRewardAdInGame(final int i) {
        this.activity.runOnUiThread(new Runnable() { // from class: cj.mobile.content.JSListener.1
            @Override // java.lang.Runnable
            public void run() {
                JSListener.this.loadReward(Integer.valueOf(i));
            }
        });
    }
}
