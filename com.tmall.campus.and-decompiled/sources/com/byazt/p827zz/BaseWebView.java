package com.byazt.p827zz;

import android.content.Context;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.byazt.lrx.C8862a;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8826qa;
import com.byazt.p542nh.InterfaceC9140t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_OPEN_VIDEO_FIRST, 403})
public class BaseWebView extends WebView {

    /* JADX INFO: renamed from: a */
    public C8862a f51450a;

    /* JADX INFO: renamed from: c */
    public Boolean f51451c;

    /* JADX INFO: renamed from: cp */
    public Boolean f51452cp;

    /* JADX INFO: renamed from: cz */
    public Boolean f51453cz;

    /* JADX INFO: renamed from: dt */
    public DownloadListener f51454dt;

    /* JADX INFO: renamed from: e */
    public Boolean f51455e;

    /* JADX INFO: renamed from: fo */
    public Boolean f51456fo;

    /* JADX INFO: renamed from: g */
    public Boolean f51457g;

    /* JADX INFO: renamed from: h */
    public Integer f51458h;

    /* JADX INFO: renamed from: i */
    public Integer f51459i;

    /* JADX INFO: renamed from: jq */
    public WebSettings.LayoutAlgorithm f51460jq;

    /* JADX INFO: renamed from: ju */
    public Boolean f51461ju;

    /* JADX INFO: renamed from: l */
    public Boolean f51462l;

    /* JADX INFO: renamed from: lg */
    public Integer f51463lg;

    /* JADX INFO: renamed from: mg */
    public InterfaceC9140t.vf f51464mg;

    /* JADX INFO: renamed from: mj */
    public Boolean f51465mj;

    /* JADX INFO: renamed from: ot */
    public Boolean f51466ot;

    /* JADX INFO: renamed from: p */
    public Boolean f51467p;

    /* JADX INFO: renamed from: pw */
    public Integer f51468pw;

    /* JADX INFO: renamed from: qa */
    public String f51469qa;

    /* JADX INFO: renamed from: t */
    public WebChromeClient f51470t;

    /* JADX INFO: renamed from: td */
    public Boolean f51471td;

    /* JADX INFO: renamed from: tn */
    public Boolean f51472tn;

    /* JADX INFO: renamed from: vf */
    public Map<String, AbstractC11322vf> f51473vf;

    /* JADX INFO: renamed from: w */
    public View.OnScrollChangeListener f51474w;

    /* JADX INFO: renamed from: ww */
    public Boolean f51475ww;

    /* JADX INFO: renamed from: y */
    public Boolean f51476y;

    /* JADX INFO: renamed from: yz */
    public Boolean f51477yz;

    /* JADX INFO: renamed from: z */
    public Boolean f51478z;

    public InterfaceC9140t.vf getOnTouchEventListener() {
        return this.f51464mg;
    }

    public Map<String, AbstractC11322vf> getJavascriptInterfaces() {
        return this.f51473vf;
    }

    public C8862a getClient() {
        return this.f51450a;
    }

    public WebChromeClient getChromeClient() {
        return this.f51470t;
    }

    public View.OnScrollChangeListener getOnScrollChangeListener() {
        return this.f51474w;
    }

    public Boolean getMediaPlaybackRequiresUserGesture() {
        return this.f51465mj;
    }

    public Boolean getSavePassword() {
        return this.f51476y;
    }

    public Boolean getAllowUniversalAccessFromFileURLs() {
        return this.f51457g;
    }

    public Boolean getAllowFileAccessFromFileURLs() {
        return this.f51456fo;
    }

    public Boolean getBlockNetworkImage() {
        return this.f51478z;
    }

    public Boolean getAllowFileAccess() {
        return this.f51462l;
    }

    public Boolean getDatabaseEnabled() {
        return this.f51461ju;
    }

    public Integer getMixedContentMode() {
        return this.f51458h;
    }

    public Integer getDefaultFontSize() {
        return this.f51463lg;
    }

    public String getDefaultTextEncodingName() {
        return this.f51469qa;
    }

    public Boolean getLoadWithOverviewMod() {
        return this.f51453cz;
    }

    public WebSettings.LayoutAlgorithm getLayoutAlgorithm() {
        return this.f51460jq;
    }

    public Boolean getBuiltInZoomControls() {
        return this.f51472tn;
    }

    public Boolean getDomStorageEnabled() {
        return this.f51451c;
    }

    public Boolean getJavaScriptCanOpenWindowsAutomatically() {
        return this.f51466ot;
    }

    public Boolean getSupportZoom() {
        return this.f51452cp;
    }

    public Boolean getUseWideViewPort() {
        return this.f51467p;
    }

    public Boolean getAppCacheEnabled() {
        return this.f51455e;
    }

    public Integer getCacheMode() {
        return this.f51468pw;
    }

    public Boolean getDisplayZoomControls() {
        return this.f51475ww;
    }

    public Boolean getJavaScriptEnabled() {
        return this.f51471td;
    }

    public Boolean getNetworkAvailable() {
        return this.f51477yz;
    }

    public BaseWebView(Context context) {
        super(context);
        this.f51474w = null;
    }

    public BaseWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f51474w = null;
    }

    public BaseWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f51474w = null;
    }

    /* JADX INFO: renamed from: vf */
    public void m55082vf(Runnable runnable) {
        if (m55084vf()) {
            runnable.run();
        } else {
            C8811fo.m40998a().post(runnable);
        }
    }

    /* JADX INFO: renamed from: vf */
    public boolean m55084vf() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    public DownloadListener getDownloadListener() {
        return this.f51454dt;
    }

    public Integer getBackgroundColor() {
        return this.f51459i;
    }

    /* JADX INFO: renamed from: a */
    public void mo55080a() {
        this.f51473vf = null;
        this.f51450a = null;
        this.f51470t = null;
        this.f51454dt = null;
        this.f51474w = null;
        this.f51459i = null;
        this.f51465mj = null;
        this.f51476y = null;
        this.f51457g = null;
        this.f51456fo = null;
        this.f51478z = null;
        this.f51462l = null;
        this.f51461ju = null;
        this.f51458h = null;
        this.f51463lg = null;
        this.f51469qa = null;
        this.f51453cz = null;
        this.f51460jq = null;
        this.f51472tn = null;
        this.f51451c = null;
        this.f51466ot = null;
        this.f51452cp = null;
        this.f51467p = null;
        this.f51455e = null;
        this.f51468pw = null;
        this.f51475ww = null;
        this.f51471td = null;
        this.f51477yz = null;
        this.f51464mg = null;
    }

    @Override // android.webkit.WebView
    public void destroy() {
        mo55080a();
        super.destroy();
    }

    /* JADX INFO: renamed from: vf */
    public void m55083vf(String str, String str2, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt("__msg_type", "callback");
            jSONObject2.putOpt("__callback_id", str2);
            jSONObject2.putOpt("__params", jSONObject);
            m55079vf(str, jSONObject2);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m55081a(String str, String str2, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt("__msg_type", "event");
            jSONObject2.putOpt("__event_id", str2);
            jSONObject2.putOpt("__params", jSONObject);
            m55079vf(str, jSONObject2);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m55079vf(String str, JSONObject jSONObject) {
        evaluateJavascript("javascript:" + str + "._handleMessageFromToutiao(" + jSONObject + ")", null);
    }
}
