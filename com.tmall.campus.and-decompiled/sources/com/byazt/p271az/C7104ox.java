package com.byazt.p271az;

import android.text.TextUtils;
import com.anythink.core.common.p119f.C4594s;
import com.byazt.eyk.C7724vf;
import com.byazt.p364fe.C7762a;
import com.byazt.p399gv.C8070l;
import com.byazt.p399gv.C8076z;
import com.byazt.p427hz.C8192dt;
import com.byazt.p427hz.C8195vf;
import com.byazt.p427hz.C8196w;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9414td;
import com.byazt.p611qp.InterfaceC9638i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.wuj.C10554vf;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.huawei.hms.adapter.internal.CommonCode;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.az.ox */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, 2401})
public class C7104ox {

    /* JADX INFO: renamed from: a */
    public C8192dt f29486a;

    /* JADX INFO: renamed from: t */
    public C8195vf f29487t;

    /* JADX INFO: renamed from: vf */
    public C8192dt f29488vf;

    public C7104ox() {
    }

    public C7104ox(JSONObject jSONObject) {
        String str;
        String str2;
        String str3;
        String str4;
        C7104ox c7104ox;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("video");
        if (jSONObjectOptJSONObject != null) {
            C8192dt c8192dt = new C8192dt();
            c8192dt.setCover_height(jSONObjectOptJSONObject.optInt("cover_height"));
            c8192dt.setCover_width(jSONObjectOptJSONObject.optInt("cover_width"));
            c8192dt.setResolution(jSONObjectOptJSONObject.optString(CommonCode.MapKey.HAS_RESOLUTION));
            str2 = CommonCode.MapKey.HAS_RESOLUTION;
            str3 = "cover_width";
            c8192dt.setSize(jSONObjectOptJSONObject.optLong("size"));
            c8192dt.setVideo_duration(jSONObjectOptJSONObject.optDouble("video_duration"));
            c8192dt.setCover_url(jSONObjectOptJSONObject.optString("cover_url"));
            c8192dt.setVideo_url(jSONObjectOptJSONObject.optString(C4594s.a.f12185b));
            c8192dt.setEndcard(jSONObjectOptJSONObject.optString("endcard"));
            c8192dt.setFileHash(jSONObjectOptJSONObject.optString("file_hash"));
            str = "file_hash";
            c8192dt.setPlay_speed_ratio((float) jSONObjectOptJSONObject.optDouble("play_speed_ratio", -1.0d));
            c8192dt.setFallbackEndCardJudge(jSONObjectOptJSONObject.optInt("fallback_endcard_judge", 0));
            c8192dt.setVideoPreloadSize(jSONObjectOptJSONObject.optInt("video_preload_size", 307200));
            c8192dt.setRewardVideoCachedType(jSONObjectOptJSONObject.optInt("reward_video_cached_type", 0));
            c8192dt.setExecuteCachedType(jSONObjectOptJSONObject.optInt("execute_cached_type", 0));
            c8192dt.setStart(jSONObjectOptJSONObject.optDouble("start", -1.0d));
            c7104ox = this;
            str4 = "size";
            c7104ox.f29488vf = c8192dt;
        } else {
            str = "file_hash";
            str2 = CommonCode.MapKey.HAS_RESOLUTION;
            str3 = "cover_width";
            str4 = "size";
            c7104ox = this;
        }
        String str5 = str;
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("h265_video");
        if (jSONObjectOptJSONObject2 != null) {
            C8192dt c8192dt2 = new C8192dt();
            c8192dt2.setCover_height(jSONObjectOptJSONObject2.optInt("cover_height"));
            c8192dt2.setCover_width(jSONObjectOptJSONObject2.optInt(str3));
            c8192dt2.setResolution(jSONObjectOptJSONObject2.optString(str2));
            c8192dt2.setSize(jSONObjectOptJSONObject2.optLong(str4));
            c8192dt2.setVideo_duration(jSONObjectOptJSONObject2.optDouble("video_duration"));
            c8192dt2.setCover_url(jSONObjectOptJSONObject2.optString("cover_url"));
            c8192dt2.setVideo_url(jSONObjectOptJSONObject2.optString(C4594s.a.f12185b));
            c8192dt2.setEndcard(jSONObjectOptJSONObject2.optString("endcard"));
            c8192dt2.setFileHash(jSONObjectOptJSONObject2.optString(str5));
            c8192dt2.setPlay_speed_ratio((float) jSONObjectOptJSONObject2.optDouble("play_speed_ratio", -1.0d));
            c8192dt2.setFallbackEndCardJudge(jSONObjectOptJSONObject2.optInt("fallback_endcard_judge", 0));
            c8192dt2.setVideoPreloadSize(jSONObjectOptJSONObject2.optInt("video_preload_size", 307200));
            c8192dt2.setRewardVideoCachedType(jSONObjectOptJSONObject2.optInt("reward_video_cached_type", 0));
            c8192dt2.setExecuteCachedType(jSONObjectOptJSONObject2.optInt("execute_cached_type", 0));
            c8192dt2.setStart(jSONObjectOptJSONObject2.optDouble("start", -1.0d));
            c7104ox.f29486a = c8192dt2;
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("audio");
        if (jSONObjectOptJSONObject3 != null) {
            C8195vf c8195vf = new C8195vf();
            c8195vf.m37220a(jSONObjectOptJSONObject3.optString("audio_url"));
            c8195vf.m37227vf(jSONObjectOptJSONObject3.optInt("reward_audio_cached_type", Integer.MIN_VALUE));
            c8195vf.m37219a(jSONObjectOptJSONObject3.optLong("audio_preload_size", -2147483648L));
            c8195vf.m37228vf(jSONObjectOptJSONObject3.optLong(str4, -2147483648L));
            c8195vf.m37229vf(jSONObjectOptJSONObject3.optString(str5));
            c8195vf.m37217a(jSONObjectOptJSONObject3.optDouble("audio_duration", -2.147483648E9d));
            c8195vf.m37226vf(jSONObjectOptJSONObject3.optDouble("start", -1.0d));
            c8195vf.m37218a(jSONObjectOptJSONObject3.optInt("repeat_count", 0));
            c7104ox.f29487t = c8195vf;
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m28730vf(JSONObject jSONObject) {
        try {
            C8192dt c8192dt = this.f29488vf;
            if (c8192dt != null) {
                jSONObject.put("video", c8192dt.toJsonObj());
            }
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        try {
            C8192dt c8192dt2 = this.f29486a;
            if (c8192dt2 != null) {
                jSONObject.put("h265_video", c8192dt2.toJsonObj());
            }
        } catch (JSONException e2) {
            C8826qa.m41139vf(e2);
        }
        try {
            C8195vf c8195vf = this.f29487t;
            if (c8195vf != null) {
                jSONObject.put("audio", c8195vf.m37225vf());
            }
        } catch (JSONException e3) {
            C8826qa.m41139vf(e3);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m28729vf(C8192dt c8192dt) {
        this.f29488vf = c8192dt;
    }

    /* JADX INFO: renamed from: vf */
    public static String m28725vf(C7088k c7088k) {
        C7104ox c7104oxM28723tn = m28723tn(c7088k);
        if (c7104oxM28723tn == null) {
            return "";
        }
        if (C10554vf.m51549vf(c7088k)) {
            return C7096mp.m28595mj(c7088k);
        }
        if (C8070l.m36175vf(c7088k)) {
            return m28710cz(c7088k).m37222i();
        }
        C8192dt c8192dt = c7104oxM28723tn.f29488vf;
        if (c8192dt == null) {
            return "";
        }
        return c8192dt.getVideo_url();
    }

    /* JADX INFO: renamed from: a */
    public static String m28709a(C7088k c7088k) {
        C7104ox c7104oxM28723tn = m28723tn(c7088k);
        if (c7104oxM28723tn == null) {
            return "";
        }
        if (C10554vf.m51549vf(c7088k)) {
            return C7096mp.m28599y(c7088k);
        }
        C8192dt c8192dt = c7104oxM28723tn.f29488vf;
        if (c8192dt == null) {
            return "";
        }
        return c8192dt.getCover_url();
    }

    /* JADX INFO: renamed from: t */
    public static int m28722t(C7088k c7088k) {
        C8192dt c8192dt;
        C7104ox c7104oxM28723tn = m28723tn(c7088k);
        if (c7104oxM28723tn == null || (c8192dt = c7104oxM28723tn.f29488vf) == null) {
            return 0;
        }
        return c8192dt.getCover_height();
    }

    /* JADX INFO: renamed from: dt */
    public static int m28711dt(C7088k c7088k) {
        C8192dt c8192dt;
        C7104ox c7104oxM28723tn = m28723tn(c7088k);
        if (c7104oxM28723tn == null || (c8192dt = c7104oxM28723tn.f29488vf) == null) {
            return 0;
        }
        return c8192dt.getCover_width();
    }

    /* JADX INFO: renamed from: i */
    public static int[] m28715i(C7088k c7088k) {
        if (c7088k == null) {
            return null;
        }
        if (c7088k.m28539zc() == 166 && C7096mp.m28597vf(c7088k)) {
            return new int[]{C7096mp.m28594l(c7088k), C7096mp.m28593ju(c7088k)};
        }
        C8192dt c8192dtM28721qa = m28721qa(c7088k);
        if (m28726w(c7088k) && c8192dtM28721qa != null) {
            return c8192dtM28721qa.getWidthAndHeight();
        }
        C8192dt c8192dtM28719lg = m28719lg(c7088k);
        if (c8192dtM28719lg != null) {
            return c8192dtM28719lg.getWidthAndHeight();
        }
        return null;
    }

    /* JADX INFO: renamed from: w */
    public static boolean m28726w(C7088k c7088k) {
        return c7088k != null && c7088k.m28133ay() == 1 && C9414td.m44756i() && c7088k.m28217gg() == 1 && m28721qa(c7088k) != null;
    }

    /* JADX INFO: renamed from: mj */
    public static double m28720mj(C7088k c7088k) {
        C7104ox c7104oxM28723tn = m28723tn(c7088k);
        if (c7104oxM28723tn == null) {
            return 0.0d;
        }
        if (C10554vf.m51549vf(c7088k)) {
            int iM28587a = C7096mp.m28587a(c7088k);
            C7762a c7762aM28208fy = c7088k.m28208fy();
            if (c7762aM28208fy != null && c7762aM28208fy.mo28807c() == 9) {
                iM28587a *= 2;
            }
            return iM28587a;
        }
        if (C8070l.m36175vf(c7088k)) {
            return ((int) m28710cz(c7088k).m37230w()) * (m28710cz(c7088k).m37223mj() + 1);
        }
        C8192dt c8192dt = c7104oxM28723tn.f29488vf;
        if (c8192dt == null) {
            return 0.0d;
        }
        return c8192dt.getVideo_duration();
    }

    /* JADX INFO: renamed from: y */
    public static String m28727y(C7088k c7088k) {
        C7104ox c7104oxM28723tn = m28723tn(c7088k);
        if (c7104oxM28723tn == null) {
            return "";
        }
        if (C10554vf.m51549vf(c7088k)) {
            return C7724vf.m33735vf(C7096mp.m28595mj(c7088k));
        }
        if (C8070l.m36175vf(c7088k)) {
            return m28710cz(c7088k).m37216a();
        }
        return c7104oxM28723tn.f29488vf.getFileHash();
    }

    /* JADX INFO: renamed from: g */
    public static String m28713g(C7088k c7088k) {
        C8192dt c8192dt;
        C7104ox c7104oxM28723tn = m28723tn(c7088k);
        if (c7104oxM28723tn == null || (c8192dt = c7104oxM28723tn.f29488vf) == null) {
            return "";
        }
        return c8192dt.getEndcard();
    }

    /* JADX INFO: renamed from: fo */
    public static int m28712fo(C7088k c7088k) {
        if (m28723tn(c7088k) == null) {
            return TTAdConstant.VIDEO_INFO_CODE;
        }
        if (TextUtils.isEmpty(m28725vf(c7088k))) {
            return TTAdConstant.VIDEO_URL_CODE;
        }
        if (TextUtils.isEmpty(m28709a(c7088k))) {
            return TTAdConstant.VIDEO_COVER_URL_CODE;
        }
        return 200;
    }

    /* JADX INFO: renamed from: z */
    public static boolean m28728z(C7088k c7088k) {
        C8192dt c8192dt;
        C7104ox c7104oxM28723tn = m28723tn(c7088k);
        return (c7104oxM28723tn == null || (c8192dt = c7104oxM28723tn.f29488vf) == null || c8192dt.getFallbackEndCardJudge() != 1) ? false : true;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m28718l(C7088k c7088k) {
        C7104ox c7104oxM28723tn = m28723tn(c7088k);
        return (c7104oxM28723tn == null || c7104oxM28723tn.f29487t == null) ? false : true;
    }

    /* JADX INFO: renamed from: ju */
    public static boolean m28717ju(C7088k c7088k) {
        C7104ox c7104oxM28723tn = m28723tn(c7088k);
        if (c7104oxM28723tn == null) {
            return false;
        }
        return c7104oxM28723tn.f29488vf.isExecCallbackWhenFail();
    }

    /* JADX INFO: renamed from: h */
    public static C8192dt m28714h(C7088k c7088k) {
        C7104ox c7104oxM28723tn = m28723tn(c7088k);
        if (c7104oxM28723tn == null) {
            return null;
        }
        C8192dt c8192dt = new C8192dt();
        C8192dt c8192dt2 = c7104oxM28723tn.f29488vf;
        if (c8192dt2 != null) {
            c8192dt.setCover_height(c8192dt2.getCover_height());
            c8192dt.setCover_width(c7104oxM28723tn.f29488vf.getCover_width());
            c8192dt.setResolution(c7104oxM28723tn.f29488vf.getResolution());
            c8192dt.setSize(c7104oxM28723tn.f29488vf.getSize());
            c8192dt.setVideo_duration(c7104oxM28723tn.f29488vf.getVideo_duration());
            c8192dt.setCover_url(c7104oxM28723tn.f29488vf.getCover_url());
            c8192dt.setVideo_url(c7104oxM28723tn.f29488vf.getVideo_url());
            c8192dt.setEndcard(c7104oxM28723tn.f29488vf.getEndcard());
            c8192dt.setFileHash(c7104oxM28723tn.f29488vf.getFileHash());
            c8192dt.setFallbackEndCardJudge(c7104oxM28723tn.f29488vf.getFallbackEndCardJudge());
            c8192dt.setVideoPreloadSize(c7104oxM28723tn.f29488vf.getVideoPreloadSize());
            c8192dt.setRewardVideoCachedType(c7104oxM28723tn.f29488vf.getRewardVideoCachedType());
            c8192dt.setExecuteCachedType(c7104oxM28723tn.f29488vf.getExecuteCachedType());
            c8192dt.setPlay_speed_ratio(c7104oxM28723tn.f29488vf.getPlay_speed_ratio());
            c8192dt.setStart(c7104oxM28723tn.f29488vf.getStart());
        }
        if (C10554vf.m51549vf(c7088k)) {
            c8192dt.setCover_url(C7096mp.m28599y(c7088k));
            c8192dt.setVideo_url(C7096mp.m28595mj(c7088k));
            c8192dt.setFileHash(C7724vf.m33735vf(C7096mp.m28595mj(c7088k)));
            c8192dt.setSize(-1L);
            c8192dt.setVideo_duration(C7096mp.m28587a(c7088k));
            c8192dt.setVideoPreloadSize(0);
            c8192dt.setRewardVideoCachedType(1);
        }
        if (C8070l.m36175vf(c7088k)) {
            c8192dt.setVideo_url(c7104oxM28723tn.f29487t.m37222i());
            c8192dt.setRewardVideoCachedType(0);
            c8192dt.setVideoPreloadSize(0);
            c8192dt.setFileHash(c7104oxM28723tn.f29487t.m37216a());
            c8192dt.setSize(c7104oxM28723tn.f29487t.m37224t());
            c8192dt.setStart(c7104oxM28723tn.f29487t.m37221dt());
            c8192dt.setVideo_duration(c7104oxM28723tn.f29487t.m37230w() * ((double) (c7104oxM28723tn.f29487t.m37223mj() + 1)));
        }
        return c8192dt;
    }

    /* JADX INFO: renamed from: lg */
    public static C8192dt m28719lg(C7088k c7088k) {
        C7104ox c7104oxM28723tn = m28723tn(c7088k);
        if (c7104oxM28723tn == null) {
            return null;
        }
        C8192dt c8192dt = c7104oxM28723tn.f29488vf;
        if (c8192dt != null) {
            return c8192dt;
        }
        if (C8070l.m36175vf(c7088k) && C7084if.m28049a(c7088k) == 3) {
            return c8192dt;
        }
        if (!C8070l.m36175vf(c7088k)) {
            return c7104oxM28723tn.f29488vf;
        }
        C8192dt c8192dt2 = new C8192dt();
        if (C8070l.m36175vf(c7088k)) {
            c8192dt2.setVideo_url(c7104oxM28723tn.f29487t.m37222i());
            c8192dt2.setRewardVideoCachedType(0);
            c8192dt2.setVideoPreloadSize(0);
            c8192dt2.setFileHash(c7104oxM28723tn.f29487t.m37216a());
            c8192dt2.setSize(c7104oxM28723tn.f29487t.m37224t());
            c8192dt2.setVideo_duration(c7104oxM28723tn.f29487t.m37230w() * ((double) (c7104oxM28723tn.f29487t.m37223mj() + 1)));
        }
        c7104oxM28723tn.f29488vf = c8192dt2;
        return c8192dt2;
    }

    /* JADX INFO: renamed from: qa */
    public static C8192dt m28721qa(C7088k c7088k) {
        C7104ox c7104oxM28723tn = m28723tn(c7088k);
        if (c7104oxM28723tn == null) {
            return null;
        }
        return c7104oxM28723tn.f29486a;
    }

    /* JADX INFO: renamed from: cz */
    public static C8195vf m28710cz(C7088k c7088k) {
        C7104ox c7104oxM28723tn = m28723tn(c7088k);
        if (c7104oxM28723tn == null) {
            return null;
        }
        return c7104oxM28723tn.f29487t;
    }

    /* JADX INFO: renamed from: vf */
    public static C8196w m28724vf(int i, C7088k c7088k) {
        String rewardFullCacheDir;
        if (c7088k.m28133ay() == 1 && !C9414td.m44756i()) {
            c7088k.m28162dd(0);
        }
        if (C8070l.m36175vf(c7088k)) {
            c7088k.m28162dd(0);
        }
        if (i == 1) {
            rewardFullCacheDir = C8076z.m36216vf(c7088k.m28133ay()).getRewardFullCacheDir();
        } else if (i == 2) {
            rewardFullCacheDir = C8076z.m36216vf(c7088k.m28133ay()).getBrandCacheDir();
        } else if (i == 3) {
            rewardFullCacheDir = C8076z.m36216vf(c7088k.m28133ay()).getSplashCacheDir();
        } else if (i != 4) {
            rewardFullCacheDir = "";
        } else {
            rewardFullCacheDir = C8076z.m36216vf(c7088k.m28133ay()).getOtherCacheDir();
        }
        C8196w c8196w = new C8196w(rewardFullCacheDir, m28714h(c7088k), m28721qa(c7088k), c7088k.m28133ay(), c7088k.m28217gg());
        c8196w.setVideoSkipResult(c7088k.m28169dl());
        return c8196w;
    }

    /* JADX INFO: renamed from: jq */
    public static C8196w m28716jq(C7088k c7088k) {
        C7104ox c7104oxM28502xd;
        C8196w c8196wM28724vf = m28724vf(4, c7088k);
        c8196wM28724vf.setAudio(true);
        if (c7088k != null && (c7104oxM28502xd = c7088k.m28502xd()) != null) {
            InterfaceC9638i currentVideoInfo = c8196wM28724vf.getCurrentVideoInfo();
            C8195vf c8195vf = c7104oxM28502xd.f29487t;
            if (c8195vf != null && currentVideoInfo != null) {
                currentVideoInfo.setVideo_url(c8195vf.m37222i());
                currentVideoInfo.setRewardVideoCachedType(0);
                currentVideoInfo.setVideoPreloadSize(0);
                currentVideoInfo.setFileHash(c7104oxM28502xd.f29487t.m37216a());
                currentVideoInfo.setSize(c7104oxM28502xd.f29487t.m37224t());
                currentVideoInfo.setStart(c7104oxM28502xd.f29487t.m37221dt());
                currentVideoInfo.setVideo_duration(c7104oxM28502xd.f29487t.m37230w() * ((double) (c7104oxM28502xd.f29487t.m37223mj() + 1)));
            }
        }
        return c8196wM28724vf;
    }

    /* JADX INFO: renamed from: tn */
    private static C7104ox m28723tn(C7088k c7088k) {
        if (c7088k == null) {
            return null;
        }
        return c7088k.m28502xd();
    }
}
