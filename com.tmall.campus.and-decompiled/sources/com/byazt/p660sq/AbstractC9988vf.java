package com.byazt.p660sq;

import android.content.Context;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.byazt.ckr.C7388vf;
import com.byazt.p378fv.C7892fo;
import com.byazt.p505ln.C8816jq;
import com.byazt.p505ln.C8826qa;
import com.byazt.p545nl.PluginConstants;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9414td;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11128lg;
import com.byazt.vev.C10323a;
import com.byazt.vev.InterfaceC10326vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.meizu.cloud.pushsdk.notification.model.TimeDisplaySetting;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import com.taobao.android.weex_framework.common.MUSConfig;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.sq.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_REND_FIRST_FRAME_TIME, 16})
public abstract class AbstractC9988vf {

    /* JADX INFO: renamed from: a */
    public String f44929a;

    /* JADX INFO: renamed from: dt */
    public AtomicBoolean f44930dt = new AtomicBoolean(false);

    /* JADX INFO: renamed from: i */
    public AtomicBoolean f44931i = new AtomicBoolean(false);

    /* JADX INFO: renamed from: mj */
    public String f44932mj;

    /* JADX INFO: renamed from: t */
    public String f44933t;

    /* JADX INFO: renamed from: vf */
    public InterfaceC10326vf f44934vf;

    /* JADX INFO: renamed from: w */
    public JSONObject f44935w;

    /* JADX INFO: renamed from: com.byazt.sq.vf$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo48192vf(boolean z, Map<String, Object> map);
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo48176a(Context context, String str, C10323a c10323a, WebResourceResponse webResourceResponse, C7892fo c7892fo, Map<String, Object> map);

    /* JADX INFO: renamed from: t */
    public abstract void mo48179t();

    /* JADX INFO: renamed from: vf */
    public abstract void mo48180vf();

    /* JADX INFO: renamed from: vf */
    public abstract void mo48181vf(Context context, String str, C10323a c10323a, WebResourceResponse webResourceResponse, C7892fo c7892fo, Map<String, Object> map);

    /* JADX INFO: renamed from: vf */
    public abstract void mo48182vf(C10323a c10323a, WebResourceResponse webResourceResponse, C7892fo c7892fo, vf vfVar);

    /* JADX INFO: renamed from: vf */
    public abstract void mo48183vf(String str);

    /* JADX INFO: renamed from: vf */
    public abstract void mo48184vf(String str, String str2);

    /* JADX INFO: renamed from: vf */
    public abstract void mo48186vf(JSONObject jSONObject, String str, C7892fo c7892fo, String str2, String str3, Map<String, String> map, Map<String, Object> map2);

    /* JADX INFO: renamed from: vf */
    public abstract boolean mo48187vf(WebView webView);

    /* JADX INFO: renamed from: vf */
    public abstract boolean mo48188vf(C7892fo c7892fo);

    /* JADX INFO: renamed from: a */
    public void m48191a() {
        mo48180vf();
    }

    public AbstractC9988vf(InterfaceC10326vf interfaceC10326vf, String str, String str2, JSONObject jSONObject, String str3, String str4) {
        this.f44934vf = interfaceC10326vf;
        this.f44929a = str;
        this.f44932mj = str4;
        this.f44933t = str2;
        JSONObject jSONObject2 = new JSONObject();
        this.f44935w = jSONObject2;
        try {
            if (this instanceof C9985a) {
                jSONObject2.putOpt("log_extra", str3);
                this.f44935w.putOpt("resource_type", "union");
                this.f44935w.putOpt(TimeDisplaySetting.TIME_DISPLAY_SETTING, Long.valueOf(System.currentTimeMillis() / 1000));
            } else if (this instanceof C9987t) {
                jSONObject2.putOpt("timestamp", Long.valueOf(System.currentTimeMillis() / 1000));
                this.f44935w.putOpt(MediationConstant.EXTRA_ADID, jSONObject.optString(MediationConstant.EXTRA_ADID));
                this.f44935w.putOpt("customer_id", jSONObject.optString("customer_id"));
            }
            this.f44935w.putOpt(InnoMain.INNO_KEY_CID, str);
            this.f44935w.putOpt("ac", Integer.valueOf(C8816jq.m41020t(C9390c.getContext())));
            this.f44935w.putOpt("app_name", C9420y.m44864qa().m44879cp());
            this.f44935w.putOpt("app_id", C9420y.m44864qa().m44925ot());
            this.f44935w.putOpt("app_version", C7388vf.m31148i());
            this.f44935w.putOpt(PluginConstants.KEY_SDK_VERSION, C9414td.f41932i);
            this.f44935w.putOpt(PluginConstants.KEY_PLUGIN_VERSION, "7.6.1.1");
            this.f44935w.putOpt("platform", MUSConfig.ANDROID);
            this.f44935w.putOpt("device_id", C11128lg.m54407vf());
            this.f44935w.putOpt("web_url", str4);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        mo48184vf(str, str2);
    }
}
