package com.byazt.p622rc;

import android.text.TextUtils;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.rc.mj */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1050, 120})
public class C9714mj {

    /* JADX INFO: renamed from: a */
    public String f43702a;

    /* JADX INFO: renamed from: dt */
    public C9718y f43703dt;

    /* JADX INFO: renamed from: fo */
    public int f43704fo;

    /* JADX INFO: renamed from: g */
    public double f43705g;

    /* JADX INFO: renamed from: i */
    public vf f43706i;

    /* JADX INFO: renamed from: mj */
    public List<C9718y> f43707mj;

    /* JADX INFO: renamed from: t */
    public String f43708t;

    /* JADX INFO: renamed from: vf */
    public String f43709vf;

    /* JADX INFO: renamed from: w */
    public List<C9717w> f43710w;

    /* JADX INFO: renamed from: y */
    public JSONObject f43711y;

    /* JADX INFO: renamed from: z */
    public double f43712z;

    /* JADX INFO: renamed from: vf */
    public double m46756vf() {
        return this.f43705g;
    }

    /* JADX INFO: renamed from: vf */
    public void m46760vf(String str) {
        try {
            this.f43705g = Double.valueOf(str).doubleValue();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public int m46745a() {
        return this.f43704fo;
    }

    /* JADX INFO: renamed from: vf */
    public void m46757vf(int i) {
        this.f43704fo = i;
    }

    /* JADX INFO: renamed from: t */
    public double m46754t() {
        return this.f43712z;
    }

    /* JADX INFO: renamed from: a */
    public void m46746a(String str) {
        try {
            this.f43712z = Double.valueOf(str).doubleValue();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: dt */
    public List<C9718y> m46748dt() {
        return this.f43707mj;
    }

    /* JADX INFO: renamed from: vf */
    public void m46761vf(List<C9718y> list) {
        this.f43707mj = list;
    }

    /* JADX INFO: renamed from: i */
    public List<C9717w> m46751i() {
        return this.f43710w;
    }

    /* JADX INFO: renamed from: a */
    public void m46747a(List<C9717w> list) {
        this.f43710w = list;
    }

    /* JADX INFO: renamed from: t */
    public void m46755t(String str) {
        this.f43709vf = str;
    }

    /* JADX INFO: renamed from: dt */
    public void m46749dt(String str) {
        this.f43702a = str;
    }

    /* JADX INFO: renamed from: w */
    public String m46763w() {
        return this.f43708t;
    }

    /* JADX INFO: renamed from: i */
    public void m46752i(String str) {
        this.f43708t = str;
    }

    /* JADX INFO: renamed from: vf */
    public void m46759vf(C9718y c9718y) {
        this.f43703dt = c9718y;
    }

    /* JADX INFO: renamed from: vf */
    public void m46758vf(vf vfVar) {
        this.f43706i = vfVar;
    }

    /* JADX INFO: renamed from: vf */
    public void m46762vf(JSONObject jSONObject) {
        this.f43711y = jSONObject;
    }

    /* JADX INFO: renamed from: mj */
    public JSONObject m46753mj() {
        return this.f43711y;
    }

    /* JADX INFO: renamed from: y */
    public boolean m46764y() {
        vf vfVar = this.f43706i;
        return (vfVar == null || TextUtils.isEmpty(vfVar.f43714vf)) ? false : true;
    }

    /* JADX INFO: renamed from: g */
    public List<C9711fo> m46750g() {
        vf vfVar = this.f43706i;
        if (vfVar == null) {
            return null;
        }
        return vfVar.f43713a;
    }

    /* JADX INFO: renamed from: com.byazt.rc.mj$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 1050, MediaPlayer.MEDIA_PLAYER_OPTION_SECURE_BUFFER_THRESHOLD})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public List<C9711fo> f43713a = new ArrayList();

        /* JADX INFO: renamed from: vf */
        public String f43714vf;

        /* JADX INFO: renamed from: vf */
        public void m46767vf(String str) {
            this.f43714vf = str;
        }

        /* JADX INFO: renamed from: vf */
        public void m46768vf(List<C9711fo> list) {
            this.f43713a = list;
        }
    }
}
