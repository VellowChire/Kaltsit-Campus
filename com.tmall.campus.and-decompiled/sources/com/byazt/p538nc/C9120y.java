package com.byazt.p538nc;

import com.byazt.p420hs.C8155a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p820zq.C11170a;
import com.byazt.p820zq.InterfaceC11175vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.byazt.nc.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 258, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C9120y {

    /* JADX INFO: renamed from: vf */
    public static final String f40437vf = "TTMediationSDK_" + C9120y.class.getSimpleName();

    /* JADX INFO: renamed from: a */
    public Map<String, C9116mj> f40438a;

    /* JADX INFO: renamed from: t */
    public InterfaceC11175vf<C9116mj> f40439t;

    private C9120y() {
        this.f40439t = new C11170a(C8155a.getContext());
        this.f40438a = new ConcurrentHashMap();
    }

    /* JADX INFO: renamed from: vf */
    public static C9120y m42827vf() {
        return vf.f40440vf;
    }

    /* JADX INFO: renamed from: com.byazt.nc.y$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 258, MediaPlayer.MEDIA_PLAYER_OPTION_TT_HLS_DRM_TOKEN})
    public static class vf {

        /* JADX INFO: renamed from: vf */
        public static C9120y f40440vf = new C9120y();
    }

    /* JADX INFO: renamed from: vf */
    public void m42834vf(String str) {
        if (this.f40439t != null) {
            Map<String, C9116mj> map = this.f40438a;
            if (map != null) {
                map.remove(str);
            }
            this.f40439t.delete(str);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m42835vf(String str, String str2) {
        if (this.f40439t != null) {
            Map<String, C9116mj> map = this.f40438a;
            if (map != null) {
                map.remove(str + "_" + str2);
            }
            this.f40439t.delete(str, str2);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m42831vf(C9116mj c9116mj) {
        C9116mj c9116mjM42828a;
        C9113i c9113i;
        if (c9116mj.m42746vf()) {
            c9116mjM42828a = m42829a(c9116mj.m42741a(), c9116mj.m42745t());
        } else {
            c9116mjM42828a = m42828a(c9116mj.m42741a());
        }
        if (c9116mjM42828a == null) {
            if (this.f40439t != null) {
                Map<String, C9116mj> map = this.f40438a;
                if (map != null) {
                    map.put(c9116mj.m42742dt(), c9116mj);
                }
                this.f40439t.mo54834a(c9116mj);
                return;
            }
            return;
        }
        HashMap map2 = new HashMap();
        for (C9113i c9113i2 : c9116mjM42828a.m42815z()) {
            map2.put(c9113i2.m42773t(), c9113i2);
        }
        for (C9113i c9113i3 : c9116mj.m42815z()) {
            if (map2.containsKey(c9113i3.m42773t()) && (c9113i = (C9113i) map2.get(c9113i3.m42773t())) != null) {
                c9113i3.m42777vf(c9113i);
            }
        }
        Map<String, C9116mj> map3 = this.f40438a;
        if (map3 != null) {
            map3.put(c9116mj.m42742dt(), c9116mj);
        }
        m42830a(c9116mj);
    }

    /* JADX INFO: renamed from: a */
    public C9116mj m42828a(String str) {
        if (this.f40439t != null) {
            Map<String, C9116mj> map = this.f40438a;
            C9116mj c9116mj = map != null ? map.get(str) : null;
            if (c9116mj != null) {
                return c9116mj;
            }
            C9116mj c9116mjQuery = this.f40439t.query(str);
            if (c9116mjQuery != null) {
                Map<String, C9116mj> map2 = this.f40438a;
                if (map2 != null) {
                    map2.put(c9116mjQuery.m42742dt(), c9116mjQuery);
                }
                return c9116mjQuery;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public C9116mj m42829a(String str, String str2) {
        C9116mj c9116mj;
        if (this.f40439t != null) {
            Map<String, C9116mj> map = this.f40438a;
            if (map != null) {
                c9116mj = map.get(str + "_" + str2);
            } else {
                c9116mj = null;
            }
            if (c9116mj != null) {
                return c9116mj;
            }
            C9116mj c9116mjQuery = this.f40439t.query(str, str2);
            if (c9116mjQuery != null) {
                Map<String, C9116mj> map2 = this.f40438a;
                if (map2 != null) {
                    map2.put(c9116mjQuery.m42742dt(), c9116mjQuery);
                }
                return c9116mjQuery;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m42830a(C9116mj c9116mj) {
        if (this.f40439t != null) {
            Map<String, C9116mj> map = this.f40438a;
            if (map != null) {
                map.put(c9116mj.m42742dt(), c9116mj);
            }
            this.f40439t.mo54835vf(c9116mj);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m42832vf(C9116mj c9116mj, String str, int i) {
        if (this.f40439t != null) {
            c9116mj.m42813vf(str, i);
            Map<String, C9116mj> map = this.f40438a;
            if (map != null) {
                map.put(c9116mj.m42742dt(), c9116mj);
            }
            this.f40439t.mo54835vf(c9116mj);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m42833vf(C9116mj c9116mj, String str, long j) {
        if (this.f40439t != null) {
            c9116mj.m42814vf(str, j);
            Map<String, C9116mj> map = this.f40438a;
            if (map != null) {
                map.put(c9116mj.m42742dt(), c9116mj);
            }
            this.f40439t.mo54835vf(c9116mj);
        }
    }
}
