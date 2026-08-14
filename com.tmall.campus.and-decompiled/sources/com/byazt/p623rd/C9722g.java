package com.byazt.p623rd;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.p271az.C7063c;
import com.byazt.p271az.C7088k;
import com.byazt.p334dt.C7555a;
import com.byazt.p468js.C8567dt;
import com.byazt.p505ln.C8826qa;
import com.byazt.p549nr.BaseConstants;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.rzt.C9869a;
import com.byazt.rzt.C9870t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.android.weex_framework.module.builtin.stream.WXStreamModule;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.rd.g */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_UPDATE_TIMESTAMP_MODE, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C9722g {
    /* JADX INFO: renamed from: vf */
    public static JSONObject m46837vf(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA);
        if (TextUtils.isEmpty(strOptString)) {
            return null;
        }
        try {
            return new JSONObject(strOptString);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m46838vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains("open_ad_sdk_download_extra");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static boolean m46836t(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return C7555a.AD_TAG_FEED.equals(str) || "draw_ad".equals(str) || "draw_ad_landingpage".equals(str) || C7555a.AD_TAG_BANNER.equals(str) || "banner_call".equals(str) || "banner_ad_landingpage".equals(str) || "feed_call".equals(str) || "embeded_ad_landingpage".equals(str) || "interaction".equals(str) || "interaction_call".equals(str) || "interaction_landingpage".equals(str) || C7555a.AD_TAG_EXPRESS_BANNER.equals(str) || "splash_ad".equals(str) || "fullscreen_interstitial_ad".equals(str) || "splash_ad_landingpage".equals(str) || "rewarded_video".equals(str) || "rewarded_video_landingpage".equals(str) || "openad_sdk_download_complete_tag".equals(str) || "fullscreen_interstitial_ad_landingpage".equals(str) || WXStreamModule.MODULE_NAME.equals(str);
    }

    /* JADX INFO: renamed from: com.byazt.rd.g$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_UPDATE_TIMESTAMP_MODE, 147})
    public static class vf extends AbstractRunnableC10183mj {

        /* JADX INFO: renamed from: a */
        public C9869a f43745a;

        /* JADX INFO: renamed from: dt */
        public boolean f43746dt;

        /* JADX INFO: renamed from: t */
        public C7088k f43747t;

        /* JADX INFO: renamed from: vf */
        public C9733y f43748vf;

        /* JADX INFO: renamed from: vf */
        public static vf m46839vf(C9733y c9733y, boolean z) {
            return new vf(c9733y, z);
        }

        /* JADX INFO: renamed from: vf */
        private boolean m46841vf(JSONObject jSONObject, JSONObject jSONObject2) {
            if (jSONObject != null && jSONObject2 != null) {
                long jOptLong = jSONObject.optLong(MediationConstant.EXTRA_ADID);
                long jOptLong2 = jSONObject2.optLong(MediationConstant.EXTRA_ADID);
                String strOptString = jSONObject.optString("req_id");
                String strOptString2 = jSONObject2.optString("req_id");
                long jOptLong3 = jSONObject.optLong("creative_id");
                long jOptLong4 = jSONObject2.optLong("creative_id");
                String strOptString3 = jSONObject.optString("origin_req_id");
                String strOptString4 = jSONObject2.optString("origin_req_id");
                if (jOptLong != 0 && jOptLong == jOptLong2 && jOptLong3 != 0 && jOptLong3 == jOptLong4) {
                    if (!TextUtils.isEmpty(strOptString3) && !TextUtils.isEmpty(strOptString4)) {
                        return TextUtils.equals(strOptString3, strOptString4);
                    }
                    return TextUtils.equals(strOptString, strOptString2);
                }
            }
            return false;
        }

        private vf(C9733y c9733y, boolean z) {
            JSONObject jSONObjectM46950dt;
            C7088k c7088k;
            super("LogTask");
            this.f43748vf = c9733y;
            this.f43746dt = z;
            if (c9733y == null || c9733y.m46950dt() == null || (jSONObjectM46950dt = this.f43748vf.m46950dt()) == null) {
                return;
            }
            String strOptString = jSONObjectM46950dt.optString(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA);
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(strOptString).optJSONObject("open_ad_sdk_download_extra");
                C9869a c9869aM47415vf = C9869a.m47415vf(jSONObjectOptJSONObject);
                this.f43745a = c9869aM47415vf;
                if (c9869aM47415vf == null) {
                    return;
                }
                c9869aM47415vf.m47420vf(c9733y.m46949a());
                this.f43745a.m47416a(this.f43748vf.m46952t());
                this.f43747t = this.f43745a.f44369vf;
                JSONObject jSONObjectM46951i = c9733y.m46951i();
                if (jSONObjectM46951i == null || (c7088k = this.f43747t) == null || m46841vf(jSONObjectM46951i, c7088k.mo28351q_())) {
                    return;
                }
                this.f43747t.m28180e(jSONObjectM46951i.toString());
                this.f43747t.m28337p(String.valueOf(jSONObjectM46951i.optLong("creative_id")));
                JSONObject jSONObjectM28288ll = this.f43747t.m28288ll();
                jSONObjectOptJSONObject.put("material_meta", jSONObjectM28288ll);
                C9869a c9869aM47415vf2 = C9869a.m47415vf(jSONObjectOptJSONObject);
                if (c9869aM47415vf2 == null) {
                    return;
                }
                this.f43745a = c9869aM47415vf2;
                c9869aM47415vf2.m47416a(c9733y.m46952t());
                this.f43748vf = C9733y.m46946vf().m46953vf(c9733y.m46949a()).m46947a(c9733y.m46952t()).m46954vf(jSONObjectM28288ll).m46948a(jSONObjectM46950dt);
                this.f43747t = this.f43745a.f44369vf;
            } catch (Exception unused) {
            }
        }

        private Context getContext() {
            return C9390c.getContext();
        }

        /* JADX INFO: renamed from: vf */
        private boolean m46840vf(String str) {
            return this.f43746dt || C9722g.m46836t(str);
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C9733y c9733y = this.f43748vf;
                if (c9733y == null) {
                    return;
                }
                String strM46949a = c9733y.m46949a();
                C8826qa.m41136vf("pl_LibEventLogger", "label: " + this.f43748vf.m46952t() + " tag: " + strM46949a);
                C9869a c9869a = this.f43745a;
                if (c9869a != null && !TextUtils.isEmpty(c9869a.f44366a)) {
                    strM46949a = this.f43745a.f44366a;
                }
                if (!C9870t.m47441vf(strM46949a, this.f43748vf.m46952t(), this.f43747t, 0) && this.f43745a != null && this.f43747t != null && !TextUtils.isEmpty(this.f43748vf.m46949a()) && !TextUtils.isEmpty(this.f43748vf.m46952t())) {
                    JSONObject jSONObjectM46837vf = C9722g.m46837vf(this.f43748vf.m46950dt());
                    String str = this.f43745a.f44366a;
                    if (!m46840vf(this.f43748vf.m46949a()) || "click".equals(this.f43748vf.m46952t())) {
                        return;
                    }
                    jSONObjectM46837vf.remove("open_ad_sdk_download_extra");
                    jSONObjectM46837vf.putOpt("obm_convert", C7063c.m27637t(this.f43747t));
                    C8567dt.m39456a(this.f43747t, str, this.f43748vf.m46952t(), jSONObjectM46837vf);
                }
            } catch (Throwable unused) {
            }
        }
    }
}
