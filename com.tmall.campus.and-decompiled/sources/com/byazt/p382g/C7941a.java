package com.byazt.p382g;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.anythink.core.common.p119f.C4582g;
import com.byazt.p295cb.C7319i;
import com.byazt.p295cb.C7321l;
import com.byazt.p347ei.DownloadModel;
import com.byazt.p390gk.C7985t;
import com.byazt.p432ie.C8278y;
import com.byazt.p493kx.C8752a;
import com.byazt.p493kx.C8755i;
import com.byazt.p493kx.C8759w;
import com.byazt.p505ln.C8826qa;
import com.byazt.p533my.C9031ju;
import com.byazt.p533my.RunnableC9034t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p756ww.InterfaceC10577tn;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.p1274qq.p1275e.ads.nativ.NativeUnifiedADAppInfoImpl;
import com.p1449ss.android.downloadlib.activity.TTDelegateActivity;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.g.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS, 63})
public class C7941a {

    /* JADX INFO: renamed from: vf */
    public SoftReference<Activity> f34026vf;

    /* JADX INFO: renamed from: com.byazt.g.a$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS, 108})
    public static class vf {

        /* JADX INFO: renamed from: vf */
        public static C7941a f34035vf = new C7941a();
    }

    /* JADX INFO: renamed from: vf */
    public static C7941a m35202vf() {
        return vf.f34035vf;
    }

    private C7941a() {
    }

    /* JADX INFO: renamed from: vf */
    public void m35206vf(long j) {
        TTDelegateActivity.m78429vf(j);
    }

    /* JADX INFO: renamed from: vf */
    public boolean m35208vf(DownloadModel downloadModel) {
        if (!downloadModel.isAd() || C7321l.m30801g().optInt("ad_lp_show_app_dialog") == 0) {
            return false;
        }
        String webUrl = downloadModel.getDeepLink() == null ? null : downloadModel.getDeepLink().getWebUrl();
        return (TextUtils.isEmpty(webUrl) || Pattern.compile(C7321l.m30801g().optString("ad_allow_web_url_regex", ".+(www.chengzijianzhan.com|www.toutiaopage.com/tetris/page|ad.toutiao.com/tetris/page).+")).matcher(webUrl).matches()) ? false : true;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m35209vf(@NonNull C8755i c8755i) {
        long jM42407vf;
        long j;
        if (!TextUtils.isEmpty(c8755i.f38849a.getLogExtra())) {
            try {
                jM42407vf = C9031ju.m42407vf(new JSONObject(c8755i.f38849a.getLogExtra()), "convert_id");
            } catch (Exception e) {
                C8826qa.m41139vf(e);
                jM42407vf = 0;
            }
            if (jM42407vf <= 0) {
                C7944mj.m35280vf(3, c8755i);
            }
            j = jM42407vf;
        } else {
            C7944mj.m35280vf(9, c8755i);
            C7985t.m35686vf().m35690vf("requestAppInfo getLogExtra null");
            j = 0;
        }
        final long j2 = c8755i.f38853vf;
        C8752a c8752aM35285vf = C7945t.m35284vf().m35285vf(j, j2);
        if (c8752aM35285vf != null) {
            C7942dt.m35216vf().m35218vf(c8752aM35285vf.m40656vf(), j2, c8752aM35285vf.f38827dt);
            m35206vf(c8752aM35285vf.m40656vf());
            C7944mj.m35282vf("lp_app_dialog_try_show", c8755i);
            return true;
        }
        StringBuilder sb = new StringBuilder();
        if (j > 0) {
            sb.append("convert_id=");
            sb.append(j);
        }
        if (!TextUtils.isEmpty(c8755i.f38849a.getPackageName())) {
            if (sb.length() > 0) {
                sb.append("&");
            }
            sb.append("package_name=");
            sb.append(c8755i.f38849a.getPackageName());
        }
        if (sb.length() <= 0) {
            C7944mj.m35280vf(6, c8755i);
            return false;
        }
        final long j3 = j;
        RunnableC9034t.m42435vf((RunnableC9034t.vf<String, R>) new RunnableC9034t.vf<String, Boolean>() { // from class: com.byazt.g.a.2
            @Override // com.byazt.p533my.RunnableC9034t.vf
            /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public Boolean mo35210vf(String str) {
                final boolean[] zArr = {false};
                C7321l.m30798dt().mo46897vf("GET", str, new HashMap(), new InterfaceC10577tn() { // from class: com.byazt.g.a.2.1
                    @Override // com.byazt.p756ww.InterfaceC10577tn
                    /* JADX INFO: renamed from: vf */
                    public void mo35211vf(String str2) {
                        boolean[] zArr2 = zArr;
                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                        zArr2[0] = C7941a.this.m35203vf(j3, j2, str2);
                    }

                    @Override // com.byazt.p756ww.InterfaceC10577tn
                    /* JADX INFO: renamed from: vf */
                    public void mo35212vf(Throwable th) {
                        C7944mj.m35279vf(2, j2);
                        zArr[0] = false;
                    }
                });
                return Boolean.valueOf(zArr[0]);
            }
        }, "https://apps.oceanengine.com/customer/api/app/pkg_info?" + sb.toString()).m42437vf(new RunnableC9034t.vf<Boolean, Object>() { // from class: com.byazt.g.a.1
            @Override // com.byazt.p533my.RunnableC9034t.vf
            /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public Object mo35210vf(Boolean bool) {
                if (bool.booleanValue()) {
                    C7941a.this.m35206vf(C8752a.m40655vf(j3, j2));
                    C7944mj.m35278a("lp_app_dialog_try_show", j2);
                    return null;
                }
                C7941a.this.m35205a(j2);
                return null;
            }
        }).m42438vf();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public boolean m35203vf(long j, long j2, String str) {
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("package");
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() != 0) {
                C8752a c8752a = new C8752a();
                c8752a.f38832vf = j;
                c8752a.f38826a = j2;
                c8752a.f38827dt = jSONObjectOptJSONObject.optString(C4582g.a.f12064p);
                c8752a.f38829i = jSONObjectOptJSONObject.optString("app_name");
                c8752a.f38831t = jSONObjectOptJSONObject.optString("package_name");
                c8752a.f38833w = jSONObjectOptJSONObject.optString(NativeUnifiedADAppInfoImpl.Keys.VERSION_NAME);
                c8752a.f38830mj = jSONObjectOptJSONObject.optString("developer_name");
                c8752a.f38828g = jSONObjectOptJSONObject.optString("policy_url");
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("permissions");
                if (jSONArrayOptJSONArray != null) {
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        JSONObject jSONObject = (JSONObject) jSONArrayOptJSONArray.get(i);
                        c8752a.f38834y.add(new Pair<>(jSONObject.optString("permission_name"), jSONObject.optString("permission_desc")));
                    }
                }
                C7945t.m35284vf().m35286vf(c8752a);
                C7942dt.m35216vf().m35218vf(c8752a.m40656vf(), j2, c8752a.f38827dt);
                return true;
            }
            C7944mj.m35279vf(7, j2);
            return false;
        } catch (Exception e) {
            C7985t.m35686vf().mo30835vf(e, "AdLpComplianceManager parseResponse");
            C7944mj.m35279vf(7, j2);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m35205a(long j) {
        C7319i c7319iM37837vf = C8278y.m37832vf().m37837vf(C8759w.m40707vf().m40715i(j).f38849a.getDownloadUrl());
        if (c7319iM37837vf != null) {
            c7319iM37837vf.m30774vf(true, true);
        } else {
            C7944mj.m35279vf(11, j);
            C7985t.m35686vf().m35688a("startDownload handler null");
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m35207vf(Activity activity) {
        this.f34026vf = new SoftReference<>(activity);
    }
}
