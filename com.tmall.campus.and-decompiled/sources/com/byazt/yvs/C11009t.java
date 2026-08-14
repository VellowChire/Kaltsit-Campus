package com.byazt.yvs;

import android.os.Handler;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.byazt.p271az.C7088k;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9400jq;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p794yq.C10944h;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.C11144vf;
import com.byazt.p817zn.DeviceUtils;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.yvs.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CLIP_HEAACV2_FIRSTPTS_PACKET, 15})
public class C11009t implements C11144vf.a {

    /* JADX INFO: renamed from: a */
    public static volatile C11009t f50431a;

    /* JADX INFO: renamed from: ju */
    public float f50436ju;

    /* JADX INFO: renamed from: t */
    public final ConcurrentHashMap<Integer, C11006dt> f50439t = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: dt */
    public final Map<String, Float> f50432dt = new ConcurrentHashMap();

    /* JADX INFO: renamed from: i */
    public C11006dt f50435i = null;

    /* JADX INFO: renamed from: mj */
    public JSONArray f50438mj = new JSONArray();

    /* JADX INFO: renamed from: y */
    public final String f50442y = "realtime_feature";

    /* JADX INFO: renamed from: g */
    public long f50434g = 0;

    /* JADX INFO: renamed from: fo */
    public long f50433fo = 0;

    /* JADX INFO: renamed from: z */
    public long f50443z = 0;

    /* JADX INFO: renamed from: l */
    public long f50437l = 0;

    /* JADX INFO: renamed from: vf */
    public long f50440vf = 0;

    /* JADX INFO: renamed from: w */
    public Handler f50441w = C8811fo.m41000vf();

    @Override // com.byazt.p817zn.C11144vf.a
    public void onAppExit() {
    }

    @Override // com.byazt.p817zn.C11144vf.a
    public void onAppStart() {
    }

    /* JADX INFO: renamed from: z */
    private Handler m53749z() {
        return this.f50441w;
    }

    /* JADX INFO: renamed from: vf */
    public long m53757vf() {
        if (this.f50443z == 0) {
            this.f50443z = System.currentTimeMillis() - (SystemClock.elapsedRealtime() - Process.getStartElapsedRealtime());
        }
        return this.f50443z;
    }

    /* JADX INFO: renamed from: a */
    public long m53750a() {
        if (this.f50437l == 0) {
            this.f50437l = System.currentTimeMillis() - (SystemClock.elapsedRealtime() - C9400jq.f41842i);
        }
        return this.f50437l;
    }

    private C11009t() {
        C11144vf c11144vfM44932t = C9420y.m44864qa().m44932t();
        if (c11144vfM44932t != null) {
            c11144vfM44932t.m54668vf(this);
        }
    }

    /* JADX INFO: renamed from: t */
    public static C11009t m53743t() {
        if (f50431a == null) {
            synchronized (C11009t.class) {
                try {
                    if (f50431a == null) {
                        f50431a = new C11009t();
                    }
                } finally {
                }
            }
        }
        return f50431a;
    }

    /* JADX INFO: renamed from: dt */
    public void m53751dt() {
        m53757vf();
        m53750a();
        C11010vf.m53770vf(C11010vf.f50466vf, 0L, 0L);
        C11010vf.m53769vf(C11010vf.f50461dt);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m53748vf(String str, @NonNull String str2, String str3, int i) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || !C9390c.m44357a().m52272gb()) {
            return;
        }
        if (i <= 0 || i > 10) {
            if (this.f50435i == null) {
                this.f50435i = new C11006dt(str2);
            }
            this.f50435i.m53733vf(str, str3);
        } else {
            C11006dt c11006dt = this.f50439t.get(Integer.valueOf(i));
            if (c11006dt == null) {
                c11006dt = new C11006dt(str2);
                this.f50439t.put(Integer.valueOf(i), c11006dt);
            }
            c11006dt.m53733vf(str, str3);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m53761vf(@NonNull final String str, @NonNull final String str2, final String str3, final JSONObject jSONObject, final String str4) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || !C9390c.m44357a().m52272gb()) {
            return;
        }
        str.hashCode();
        switch (str) {
            case "feed_over":
            case "show":
            case "skip":
            case "click":
            case "feed_continue":
            case "feed_break":
            case "feed_pause":
            case "play_start":
                m53749z().post(new Runnable() { // from class: com.byazt.yvs.t.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            String strOptString = str3;
                            int iOptInt = 0;
                            if (jSONObject != null) {
                                if (TextUtils.isEmpty(strOptString)) {
                                    strOptString = jSONObject.optString("req_id");
                                }
                                iOptInt = jSONObject.optInt("ad_slot_type", 0);
                            } else if (str4 != null) {
                                JSONObject jSONObject2 = new JSONObject(str4);
                                if (TextUtils.isEmpty(strOptString)) {
                                    strOptString = jSONObject2.optString("req_id");
                                }
                                iOptInt = jSONObject2.optInt("ad_slot_type", 0);
                            }
                            C11009t.this.m53748vf(str, str2, strOptString, iOptInt);
                        } catch (Exception e) {
                            C8826qa.m41139vf(e);
                        }
                    }
                });
                break;
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m53759vf(@NonNull final String str, final C7088k c7088k) {
        if (!TextUtils.isEmpty(str) && C9390c.m44357a().m52272gb() && "videoPercent30".equals(str)) {
            m53749z().post(new Runnable() { // from class: com.byazt.yvs.t.2
                @Override // java.lang.Runnable
                public void run() {
                    C7088k c7088k2 = c7088k;
                    if (c7088k2 != null) {
                        String strMo28171dt = c7088k2.mo28171dt();
                        if (TextUtils.isEmpty(strMo28171dt)) {
                            return;
                        }
                        C11009t.this.m53748vf(str, strMo28171dt, c7088k.mo28151cp(), C11136po.m54586z(c7088k));
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m53760vf(@NonNull final String str, final C7088k c7088k, final String str2) {
        if (TextUtils.isEmpty(str) || !C9390c.m44357a().m52272gb()) {
            return;
        }
        if ("landingStart".equals(str) || "landingFinish".equals(str) || "landingContinue".equals(str) || "landingPause".equals(str)) {
            m53749z().post(new Runnable() { // from class: com.byazt.yvs.t.3
                @Override // java.lang.Runnable
                public void run() {
                    C7088k c7088k2 = c7088k;
                    if (c7088k2 != null) {
                        String strMo28171dt = c7088k2.mo28171dt();
                        if (TextUtils.isEmpty(strMo28171dt)) {
                            return;
                        }
                        int iM54586z = C11136po.m54586z(c7088k);
                        C11009t.this.m53748vf(str, strMo28171dt, c7088k.mo28151cp() + str2, iM54586z);
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: i */
    public JSONArray m53754i() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.f50439t.keySet().isEmpty()) {
            this.f50438mj = new JSONArray();
        } else {
            JSONArray jSONArray = new JSONArray();
            try {
                try {
                    for (Integer num : this.f50439t.keySet()) {
                        int iIntValue = num.intValue();
                        C11006dt c11006dt = this.f50439t.get(num);
                        if (c11006dt != null && c11006dt.m53732vf().length() > 0) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("slot_type", iIntValue);
                            jSONObject.put("event_cnts", c11006dt.m53732vf());
                            jSONArray.put(jSONObject);
                        }
                    }
                    if (this.f50435i != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("slot_type", -1);
                        jSONObject2.put("event_cnts", this.f50435i.m53732vf());
                        jSONArray.put(jSONObject2);
                    }
                } catch (JSONException e) {
                    C8826qa.m41126t(e.getMessage());
                }
            } catch (Throwable th) {
                C8826qa.m41126t(th.getMessage());
            }
            this.f50438mj = jSONArray;
        }
        if (C9390c.m44357a().m52238da()) {
            double dCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("cost", dCurrentTimeMillis);
                jSONObject3.put("feature_cnt", this.f50438mj.length());
            } catch (JSONException e2) {
                C8826qa.m41126t(e2.getMessage());
            }
            C10944h.m53426vf().m53449fo(jSONObject3);
        }
        return this.f50438mj;
    }

    /* JADX INFO: renamed from: w */
    public void m53762w() {
        long jM53755mj = m53755mj();
        if (jM53755mj != this.f50440vf) {
            C11010vf.m53769vf(C11010vf.f50462i);
            this.f50440vf = jM53755mj;
        }
    }

    /* JADX INFO: renamed from: mj */
    public long m53755mj() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long timeInMillis = calendar.getTimeInMillis();
        if (this.f50440vf == 0) {
            this.f50440vf = timeInMillis;
        }
        return timeInMillis;
    }

    /* JADX INFO: renamed from: y */
    public long m53763y() {
        return this.f50434g;
    }

    /* JADX INFO: renamed from: g */
    public long m53753g() {
        return this.f50433fo;
    }

    @Override // com.byazt.p817zn.C11144vf.a
    public void onAppBackground() {
        if (!C9420y.m44864qa().m44899gn() && C9390c.m44357a().m52272gb()) {
            m53749z().post(new Runnable() { // from class: com.byazt.yvs.t.4
                @Override // java.lang.Runnable
                public void run() {
                    C11010vf.m53770vf(C11010vf.f50465t, C11010vf.m53771w(), 0L);
                    if (C11009t.this.f50435i != null) {
                        C11009t.this.f50435i.m53730a();
                    }
                    Iterator it = C11009t.this.f50439t.values().iterator();
                    while (it.hasNext()) {
                        ((C11006dt) it.next()).m53730a();
                    }
                    C11009t.this.f50433fo = System.currentTimeMillis();
                }
            });
        }
    }

    /* JADX INFO: renamed from: fo */
    public float m53752fo() {
        if (this.f50436ju == 0.0f) {
            this.f50436ju = DeviceUtils.m54197y();
        }
        return this.f50436ju;
    }

    @Override // com.byazt.p817zn.C11144vf.a
    public void onAppForeground() {
        if (!C9420y.m44864qa().m44899gn() && C9390c.m44357a().m52272gb()) {
            m53749z().post(new Runnable() { // from class: com.byazt.yvs.t.5
                @Override // java.lang.Runnable
                public void run() {
                    C11009t.this.f50436ju = DeviceUtils.m54197y();
                    C11010vf.m53770vf(C11010vf.f50459a, 0L, C11010vf.m53766mj());
                    C11010vf.m53769vf(C11010vf.f50467w);
                    C11009t.this.f50434g = System.currentTimeMillis();
                }
            });
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m53758vf(C7088k c7088k, float f) {
        if (c7088k != null) {
            this.f50432dt.put(C11136po.m54554vf(c7088k, ""), Float.valueOf(f));
        }
    }

    /* JADX INFO: renamed from: vf */
    public float m53756vf(String str) {
        Float f;
        if (TextUtils.isEmpty(str) || (f = this.f50432dt.get(str)) == null) {
            return 0.0f;
        }
        return f.floatValue();
    }
}
