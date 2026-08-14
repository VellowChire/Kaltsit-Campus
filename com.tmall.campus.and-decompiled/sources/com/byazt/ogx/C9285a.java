package com.byazt.ogx;

import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.byazt.cxp.C7461dt;
import com.byazt.mad.C8891dt;
import com.byazt.p271az.C7074f;
import com.byazt.p271az.C7088k;
import com.byazt.p331dq.InterfaceC7545vf;
import com.byazt.p412hj.AbstractC8134a;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9414td;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p763xd.C10666g;
import com.byazt.p794yq.C10940a;
import com.byazt.uwb.InterfaceC10279g;
import com.byazt.yly.C10935a;
import com.byazt.yly.InterfaceC10936vf;
import com.byazt.zui.C11206a;
import com.byazt.zui.C11208i;
import com.byazt.zui.C11209mj;
import com.byazt.zui.InterfaceC11207dt;
import com.byazt.zui.InterfaceC11210t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.ubixnow.ooooo.ooOOO0Oo;
import java.util.Map;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ogx.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DEBUG_UI_NOTIFY, 63})
public class C9285a {

    /* JADX INFO: renamed from: vf */
    public final InterfaceC11207dt f41203vf;

    private C9285a() {
        if (!C10666g.m52113vf()) {
            this.f41203vf = new C11206a();
            return;
        }
        if (C9414td.f41933mj) {
            this.f41203vf = new C11209mj();
        } else if (C9414td.m44762y()) {
            this.f41203vf = new C11208i();
        } else {
            this.f41203vf = new C11206a();
        }
    }

    /* JADX INFO: renamed from: vf */
    public static final C9285a m43852vf() {
        return vf.f41209vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m43872vf(Function<SparseArray<Object>, Object> function) {
        this.f41203vf.mo54977vf(function);
    }

    /* JADX INFO: renamed from: vf */
    public int m43864vf(Context context, InterfaceC10279g interfaceC10279g, Map<String, Object> map) {
        if (context == null || interfaceC10279g == null) {
            return 5;
        }
        return this.f41203vf.mo54969vf(context, interfaceC10279g, map);
    }

    /* JADX INFO: renamed from: vf */
    public void m43871vf(String str, boolean z) {
        this.f41203vf.mo54976vf(str, z);
    }

    /* JADX INFO: renamed from: vf */
    public int m43866vf(InterfaceC10279g interfaceC10279g, InterfaceC11210t interfaceC11210t, String str, Map<String, Object> map) {
        return this.f41203vf.mo54971vf(interfaceC10279g, interfaceC11210t, str, map);
    }

    /* JADX INFO: renamed from: vf */
    public int m43863vf(Context context, C7088k c7088k, Map<String, Object> map) {
        return this.f41203vf.mo54968vf(context, c7088k, map);
    }

    /* JADX INFO: renamed from: vf */
    public boolean m43873vf(C7088k c7088k) {
        return this.f41203vf.mo54962a_(c7088k);
    }

    /* JADX INFO: renamed from: vf */
    public void m43870vf(String str, C7088k c7088k, long j) {
        this.f41203vf.mo54975vf(str, c7088k, j);
    }

    /* JADX INFO: renamed from: a */
    public boolean m43854a(C7088k c7088k) {
        if (c7088k == null || TextUtils.isEmpty(c7088k.mo28200fo())) {
            return false;
        }
        return m43874vf(c7088k.mo28200fo(), c7088k.mo28235i());
    }

    /* JADX INFO: renamed from: vf */
    public boolean m43874vf(String str, int i) {
        return this.f41203vf.mo54978vf(str, i);
    }

    /* JADX INFO: renamed from: a */
    public void m43853a() {
        this.f41203vf.mo54973vf();
    }

    /* JADX INFO: renamed from: t */
    public int m43861t() {
        return this.f41203vf.mo54960a();
    }

    /* JADX INFO: renamed from: t */
    public int m43862t(C7088k c7088k) {
        if (C9390c.m44357a().m52241df()) {
            return this.f41203vf.mo54961a(c7088k);
        }
        return 0;
    }

    /* JADX INFO: renamed from: dt */
    public void m43855dt() {
        this.f41203vf.mo54963dt();
    }

    /* JADX INFO: renamed from: i */
    public int m43858i() {
        return this.f41203vf.mo54964i();
    }

    /* JADX INFO: renamed from: dt */
    public void m43856dt(final C7088k c7088k) {
        if (c7088k == null) {
            return;
        }
        m43859i(c7088k);
        if (TextUtils.isEmpty(c7088k.mo28200fo())) {
            return;
        }
        int iM31696t = C7461dt.m31667vf().m31696t() + 1;
        if (iM31696t > 100) {
            iM31696t = 100;
        }
        C7461dt.m31667vf().m31703vf(iM31696t);
        final int iM43861t = m43861t();
        final int iM43858i = m43858i();
        final long jElapsedRealtime = SystemClock.elapsedRealtime() - Process.getStartElapsedRealtime();
        if (c7088k.mo28235i() == 1 && c7088k.m28311mr() == 1) {
            C10940a.m53409t().mo49490vf(new InterfaceC7545vf() { // from class: com.byazt.ogx.a.1
                @Override // com.byazt.p331dq.InterfaceC7545vf
                /* JADX INFO: renamed from: vf */
                public InterfaceC10936vf mo27576vf() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("ext", c7088k.mo28488w_());
                        jSONObject.put("live_sdk_status", iM43861t);
                        jSONObject.put("live_auth_status", iM43858i);
                        jSONObject.put(ooOOO0Oo.OooO, jElapsedRealtime);
                        jSONObject.put("is_web", c7088k.mo28378s_());
                    } catch (Throwable unused) {
                    }
                    return C10935a.m53374a().m53397vf("saas_miss").m53378a(jSONObject.toString());
                }
            }, "saas_miss", true);
        }
    }

    /* JADX INFO: renamed from: w */
    public int m43875w() {
        return C7461dt.m31667vf().m31696t();
    }

    /* JADX INFO: renamed from: mj */
    public String m43860mj() {
        return this.f41203vf.mo54965mj();
    }

    /* JADX INFO: renamed from: vf */
    public void m43868vf(View view, C7074f c7074f, Map<String, Object> map, Map<String, Object> map2) {
        Object tag;
        if (view == null || c7074f == null || (tag = view.getTag(TTAdConstant.KEY_CLICK_AREA)) == null || !(tag instanceof Integer)) {
            return;
        }
        int iIntValue = ((Integer) tag).intValue();
        int i = iIntValue & 255;
        int i2 = (iIntValue & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >>> 8;
        if (i <= 0 || i2 <= 0) {
            return;
        }
        if (i == 101 && !c7074f.m27833t()) {
            i = 102;
        }
        map.put("live_saas_param_interaction_type", Integer.valueOf(i));
        map2.put("click_saas_area", Integer.valueOf(i2));
    }

    /* JADX INFO: renamed from: y */
    public JSONObject m43877y() {
        return this.f41203vf.mo54980y();
    }

    /* JADX INFO: renamed from: vf */
    public int m43867vf(String str) {
        return this.f41203vf.mo54972vf(str);
    }

    /* JADX INFO: renamed from: vf */
    public int m43865vf(AbstractC8134a abstractC8134a, boolean z) {
        return this.f41203vf.mo54970vf(abstractC8134a, z);
    }

    /* JADX INFO: renamed from: i */
    public void m43859i(C7088k c7088k) {
        this.f41203vf.mo54967t(c7088k);
    }

    /* JADX INFO: renamed from: vf */
    public void m43869vf(C8891dt c8891dt) {
        this.f41203vf.mo54974vf(c8891dt);
    }

    /* JADX INFO: renamed from: g */
    public long m43857g() {
        return this.f41203vf.mo54966t();
    }

    /* JADX INFO: renamed from: w */
    public boolean m43876w(C7088k c7088k) {
        return c7088k != null && c7088k.m28224gt() == 2;
    }

    /* JADX INFO: renamed from: com.byazt.ogx.a$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DEBUG_UI_NOTIFY, 108})
    public static final class vf {

        /* JADX INFO: renamed from: vf */
        public static final C9285a f41209vf = new C9285a();
    }
}
