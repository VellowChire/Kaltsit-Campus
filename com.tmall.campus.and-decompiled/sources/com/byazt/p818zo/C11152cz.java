package com.byazt.p818zo;

import com.byazt.p271az.C7088k;
import com.byazt.p427hz.C8196w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.byazt.zo.cz */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1033, MediaPlayer.MEDIA_PLAYER_OPTION_PREPARE_CACHE_MS})
public class C11152cz {

    /* JADX INFO: renamed from: a */
    public String f51154a;

    /* JADX INFO: renamed from: dt */
    public C8196w f51155dt;

    /* JADX INFO: renamed from: i */
    public C7088k f51156i;

    /* JADX INFO: renamed from: t */
    public int f51157t;

    /* JADX INFO: renamed from: vf */
    public long f51158vf;

    public C11152cz(long j, String str, int i, C8196w c8196w, C7088k c7088k) {
        this.f51158vf = j;
        this.f51154a = str;
        this.f51157t = i;
        this.f51155dt = c8196w;
        this.f51156i = c7088k;
    }

    /* JADX INFO: renamed from: vf */
    public long m54734vf() {
        return this.f51158vf;
    }

    /* JADX INFO: renamed from: a */
    public String m54730a() {
        return this.f51154a;
    }

    /* JADX INFO: renamed from: t */
    public int m54733t() {
        return this.f51157t;
    }

    /* JADX INFO: renamed from: dt */
    public C8196w m54731dt() {
        return this.f51155dt;
    }

    /* JADX INFO: renamed from: i */
    public C7088k m54732i() {
        return this.f51156i;
    }

    /* JADX INFO: renamed from: com.byazt.zo.cz$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 1033, 612})
    public static class vf {

        /* JADX INFO: renamed from: fo */
        public int f51161fo;

        /* JADX INFO: renamed from: g */
        public int f51162g;

        /* JADX INFO: renamed from: h */
        public JSONArray f51163h;

        /* JADX INFO: renamed from: l */
        public int f51166l;

        /* JADX INFO: renamed from: lg */
        public Map<String, Object> f51167lg;

        /* JADX INFO: renamed from: y */
        public int f51172y;

        /* JADX INFO: renamed from: z */
        public int f51173z;

        /* JADX INFO: renamed from: vf */
        public long f51170vf = 0;

        /* JADX INFO: renamed from: a */
        public long f51159a = 0;

        /* JADX INFO: renamed from: t */
        public long f51169t = 0;

        /* JADX INFO: renamed from: dt */
        public boolean f51160dt = false;

        /* JADX INFO: renamed from: i */
        public boolean f51164i = false;

        /* JADX INFO: renamed from: w */
        public int f51171w = 0;

        /* JADX INFO: renamed from: mj */
        public int f51168mj = 0;

        /* JADX INFO: renamed from: ju */
        public boolean f51165ju = false;

        /* JADX INFO: renamed from: vf */
        public void m54759vf(JSONArray jSONArray) {
            this.f51163h = jSONArray;
        }

        /* JADX INFO: renamed from: vf */
        public JSONArray m54755vf() {
            return this.f51163h;
        }

        /* JADX INFO: renamed from: a */
        public long m54735a() {
            return this.f51170vf;
        }

        /* JADX INFO: renamed from: vf */
        public void m54757vf(long j) {
            this.f51170vf = j;
        }

        /* JADX INFO: renamed from: t */
        public long m54751t() {
            return this.f51159a;
        }

        /* JADX INFO: renamed from: a */
        public void m54737a(long j) {
            this.f51159a = j;
        }

        /* JADX INFO: renamed from: dt */
        public long m54739dt() {
            return this.f51169t;
        }

        /* JADX INFO: renamed from: t */
        public void m54753t(long j) {
            this.f51169t = j;
        }

        /* JADX INFO: renamed from: i */
        public int m54744i() {
            return this.f51171w;
        }

        /* JADX INFO: renamed from: vf */
        public void m54756vf(int i) {
            this.f51171w = i;
        }

        /* JADX INFO: renamed from: w */
        public int m54761w() {
            return this.f51168mj;
        }

        /* JADX INFO: renamed from: a */
        public void m54736a(int i) {
            this.f51168mj = i;
        }

        /* JADX INFO: renamed from: mj */
        public int m54749mj() {
            return this.f51172y;
        }

        /* JADX INFO: renamed from: t */
        public void m54752t(int i) {
            this.f51172y = i;
        }

        /* JADX INFO: renamed from: y */
        public int m54763y() {
            return this.f51162g;
        }

        /* JADX INFO: renamed from: dt */
        public void m54740dt(int i) {
            this.f51162g = i;
        }

        /* JADX INFO: renamed from: g */
        public int m54742g() {
            long j = this.f51169t;
            if (j <= 0) {
                return 0;
            }
            return Math.min((int) ((this.f51170vf * 100) / j), 100);
        }

        /* JADX INFO: renamed from: fo */
        public int m54741fo() {
            return this.f51161fo;
        }

        /* JADX INFO: renamed from: i */
        public void m54745i(int i) {
            this.f51161fo = i;
        }

        /* JADX INFO: renamed from: z */
        public int m54764z() {
            return this.f51173z;
        }

        /* JADX INFO: renamed from: l */
        public int m54747l() {
            return this.f51166l;
        }

        /* JADX INFO: renamed from: w */
        public void m54762w(int i) {
            this.f51166l = i;
        }

        /* JADX INFO: renamed from: ju */
        public boolean m54746ju() {
            return this.f51165ju;
        }

        /* JADX INFO: renamed from: vf */
        public void m54760vf(boolean z) {
            this.f51165ju = z;
        }

        /* JADX INFO: renamed from: h */
        public boolean m54743h() {
            return this.f51160dt;
        }

        /* JADX INFO: renamed from: a */
        public void m54738a(boolean z) {
            this.f51160dt = z;
        }

        /* JADX INFO: renamed from: t */
        public void m54754t(boolean z) {
            this.f51164i = z;
        }

        /* JADX INFO: renamed from: lg */
        public boolean m54748lg() {
            return this.f51164i;
        }

        /* JADX INFO: renamed from: vf */
        public void m54758vf(Map<String, Object> map) {
            this.f51167lg = map;
        }

        /* JADX INFO: renamed from: qa */
        public Map<String, Object> m54750qa() {
            return this.f51167lg;
        }
    }
}
