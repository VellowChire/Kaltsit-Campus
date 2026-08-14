package com.byazt.p538nc;

import android.text.TextUtils;
import com.byazt.p420hs.C8155a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p820zq.C11171dt;
import com.byazt.p820zq.InterfaceC11174t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.byazt.nc.fo */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 258, 88})
public class C9110fo {

    /* JADX INFO: renamed from: vf */
    public static final String f40393vf = "TTMediationSDK_" + C9110fo.class.getSimpleName();

    /* JADX INFO: renamed from: a */
    public Map<String, C9111g> f40394a;

    /* JADX INFO: renamed from: t */
    public InterfaceC11174t<C9111g> f40395t;

    private C9110fo() {
        this.f40395t = new C11171dt(C8155a.getContext());
        this.f40394a = new ConcurrentHashMap();
    }

    /* JADX INFO: renamed from: vf */
    public static C9110fo m42749vf() {
        return vf.f40396vf;
    }

    /* JADX INFO: renamed from: com.byazt.nc.fo$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 258, MediaPlayer.MEDIA_PLAYER_OPTION_OPEN_VOICE_IN_PREPARE})
    public static class vf {

        /* JADX INFO: renamed from: vf */
        public static C9110fo f40396vf = new C9110fo();
    }

    /* JADX INFO: renamed from: vf */
    public void m42754vf(String str, long j) {
        if (this.f40395t != null) {
            Map<String, C9111g> map = this.f40394a;
            C9111g c9111g = map != null ? map.get(str) : null;
            if (c9111g != null) {
                c9111g.m42761vf(j);
            }
            this.f40395t.mo54838vf(str, j);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m42756vf(String str, String str2, long j) {
        C9111g c9111g;
        if (this.f40395t != null) {
            Map<String, C9111g> map = this.f40394a;
            if (map != null) {
                c9111g = map.get(str + "_" + str2);
            } else {
                c9111g = null;
            }
            if (c9111g != null) {
                c9111g.m42761vf(j);
            }
            this.f40395t.mo54839vf(str, str2, j);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m42753vf(String str) {
        if (this.f40395t != null) {
            Map<String, C9111g> map = this.f40394a;
            if (map != null) {
                map.remove(str);
            }
            this.f40395t.delete(str);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m42755vf(String str, String str2) {
        if (this.f40395t != null) {
            Map<String, C9111g> map = this.f40394a;
            if (map != null) {
                map.remove(str + "_" + str2);
            }
            this.f40395t.delete(str, str2);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m42752vf(C9111g c9111g) {
        if (this.f40395t == null || TextUtils.isEmpty(c9111g.m42758fo())) {
            return;
        }
        Map<String, C9111g> map = this.f40394a;
        if (map != null) {
            map.put(c9111g.m42742dt(), c9111g);
        }
        this.f40395t.mo54834a(c9111g);
    }

    /* JADX INFO: renamed from: a */
    public C9111g m42750a(String str) {
        if (this.f40395t == null) {
            return null;
        }
        Map<String, C9111g> map = this.f40394a;
        C9111g c9111g = map != null ? map.get(str) : null;
        if (c9111g != null) {
            return c9111g;
        }
        C9111g c9111gQuery = this.f40395t.query(str);
        if (c9111gQuery != null) {
            this.f40394a.put(c9111gQuery.m42741a(), c9111gQuery);
        }
        return c9111gQuery;
    }

    /* JADX INFO: renamed from: a */
    public C9111g m42751a(String str, String str2) {
        C9111g c9111g = null;
        if (this.f40395t == null) {
            return null;
        }
        Map<String, C9111g> map = this.f40394a;
        if (map != null) {
            c9111g = map.get(str + "_" + str2);
        }
        if (c9111g != null) {
            return c9111g;
        }
        C9111g c9111gQuery = this.f40395t.query(str, str2);
        if (c9111gQuery != null) {
            this.f40394a.put(c9111gQuery.m42742dt(), c9111gQuery);
        }
        return c9111gQuery;
    }
}
