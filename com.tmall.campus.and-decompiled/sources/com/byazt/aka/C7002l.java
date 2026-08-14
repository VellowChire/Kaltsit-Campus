package com.byazt.aka;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.ezw.C7730t;
import com.byazt.ezw.InterfaceC7728a;
import com.byazt.hpr.C8149vf;
import com.byazt.p420hs.C8155a;
import com.byazt.p483kk.C8651a;
import com.byazt.p515mb.C8894a;
import com.byazt.p562oh.C9290i;
import com.byazt.p575oy.AdSdkInitializerHolder;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9413t;
import com.byazt.p575oy.C9414td;
import com.byazt.p575oy.C9420y;
import com.byazt.p575oy.C9421yz;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p750wq.C10501i;
import com.byazt.p796yt.C10956vf;
import com.byazt.p809zf.C11066vf;
import com.byazt.p817zn.C11133n;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import com.bytedance.pangle.annotations.ForbidWrapParam;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.aka.l */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 524, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public class C7002l implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: a */
    public C7730t f28432a;

    /* JADX INFO: renamed from: dt */
    public C6998dt f28433dt;

    /* JADX INFO: renamed from: i */
    public Bundle f28434i;

    /* JADX INFO: renamed from: t */
    public final C9413t f28435t;

    /* JADX INFO: renamed from: vf */
    public C10956vf f28436vf;

    public C7002l(Bundle bundle, C9413t c9413t) {
        this.f28435t = c9413t;
        this.f28434i = bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m26911vf(Context context, C10956vf c10956vf, C7730t c7730t, long j, long j2, JSONObject jSONObject) {
        C7006w.m26945vf(jSONObject, "s-init_gm");
        C6998dt c6998dt = new C6998dt();
        this.f28433dt = c6998dt;
        c6998dt.m26901vf(context, c10956vf, c7730t, j, this.f28435t, j2, jSONObject);
    }

    /* JADX INFO: renamed from: vf */
    private void m26912vf(final Context context, final PluginValueSet pluginValueSet) {
        final JSONObject jSONObject = new JSONObject();
        C7730t c7730t = new C7730t(this.f28436vf.m53555t());
        this.f28432a = c7730t;
        c7730t.m33760vf(new InterfaceC7728a() { // from class: com.byazt.aka.l.1
            @Override // com.byazt.ezw.InterfaceC7728a
            /* JADX INFO: renamed from: vf */
            public void mo26915vf(boolean z) {
                final long jLongValue;
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j = 0;
                try {
                    jLongValue = pluginValueSet.longValue(1, SystemClock.elapsedRealtime());
                    if (jLongValue != 0) {
                        try {
                            C7006w.f28477vf = jElapsedRealtime - jLongValue;
                            C7006w.f28476t = jElapsedRealtime - C7006w.f28479y;
                        } catch (Exception unused) {
                            j = jLongValue;
                            jLongValue = j;
                        }
                    }
                } catch (Exception unused2) {
                }
                if (z) {
                    C10501i.m51422vf(new Runnable() { // from class: com.byazt.aka.l.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            C7002l c7002l = C7002l.this;
                            c7002l.m26911vf(context, c7002l.f28436vf, C7002l.this.f28432a, jLongValue, jElapsedRealtime, jSONObject);
                        }
                    });
                }
            }
        });
        if (this.f28435t != null) {
            C8894a.m41370vf(C8155a.m36855a()).m41396vf(pluginValueSet, jSONObject);
            this.f28435t.init(context, pluginValueSet, this.f28432a);
        } else {
            this.f28432a.m33759vf(0, C9290i.m43891vf().m43896vf(false).m43893vf(MediationConstant.ErrorCode.ADN_INIT_FAIL).m43895vf("init error Initializer is null").m43892a());
        }
    }

    public boolean isInitSuccess() {
        C10956vf c10956vf = this.f28436vf;
        if (c10956vf != null && c10956vf.m53558vf()) {
            C9413t c9413t = this.f28435t;
            return c9413t != null && this.f28433dt != null && c9413t.isInitSuccess() && this.f28433dt.m26902vf();
        }
        C9413t c9413t2 = this.f28435t;
        if (c9413t2 != null) {
            return c9413t2.isInitSuccess();
        }
        return false;
    }

    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet pluginValueSetM33673a = C7715vf.m33671vf(sparseArray).m33673a();
        switch (pluginValueSetM33673a.intValue(-99999987)) {
            case -999002:
                return Boolean.valueOf(isInitSuccess());
            case -999001:
                try {
                    C10956vf c10956vfM53534vf = C10956vf.m53534vf(pluginValueSetM33673a);
                    this.f28436vf = c10956vfM53534vf;
                    if (c10956vfM53534vf.m53539dt()) {
                        C8651a.m40006vf();
                        C11066vf.m53989vf();
                    }
                    if (this.f28436vf.m53547l() && !AdSdkInitializerHolder.isSdkInitSuccess()) {
                        C11133n.m54446vf();
                    }
                    C9420y.m44864qa().m44933t(pluginValueSetM33673a.stringValue(261001));
                    m26914vf(pluginValueSetM33673a);
                    Context context = (Context) pluginValueSetM33673a.objectValue(-998000, Context.class);
                    C9390c.m44360vf(context);
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    long jLongValue = pluginValueSetM33673a.longValue(25, 0L);
                    C7006w.f28474i = jLongValue;
                    if (jLongValue == 0) {
                        C7006w.f28474i = jElapsedRealtime;
                    }
                    long jLongValue2 = pluginValueSetM33673a.longValue(24, 0L);
                    C7006w.f28478w = jLongValue2;
                    if (jLongValue2 == 0) {
                        C7006w.f28478w = jElapsedRealtime;
                    }
                    long jLongValue3 = pluginValueSetM33673a.longValue(1, 0L);
                    C7006w.f28475mj = jLongValue3;
                    if (jLongValue3 == 0) {
                        C7006w.f28475mj = jElapsedRealtime;
                    }
                    long jLongValue4 = pluginValueSetM33673a.longValue(27, 0L);
                    C7006w.f28479y = jLongValue4;
                    if (jLongValue4 <= 0) {
                        C7006w.f28479y = C7006w.f28475mj;
                    }
                    boolean zM52281gz = C9390c.m44357a().m52281gz();
                    if (this.f28436vf.m53558vf() || zM52281gz) {
                        C8149vf.m36815vf().m36819a();
                        C9420y.m44864qa().m44960w(zM52281gz);
                        C9420y.m44864qa().m44918mj(true);
                        m26912vf(context, pluginValueSetM33673a);
                    } else {
                        this.f28435t.apply(sparseArray);
                    }
                } catch (Throwable th) {
                    C10956vf c10956vf = this.f28436vf;
                    if (c10956vf != null) {
                        new C7730t(c10956vf.m53555t()).m33759vf(0, C9290i.m43891vf().m43896vf(false).m43893vf(4000).m43895vf(th.getMessage() != null ? th.getMessage() : "init error").m43892a());
                    }
                }
                break;
            case -999000:
                if (this.f28435t != null) {
                    C8651a.m40000a("TMe", "getManager mediation");
                    C9421yz manager = this.f28435t.getManager();
                    if (manager != null) {
                        return new C7008z(manager);
                    }
                }
                break;
        }
        return C7715vf.f32906a.apply(sparseArray);
    }

    /* JADX INFO: renamed from: vf */
    private void m26914vf(@ForbidWrapParam PluginValueSet pluginValueSet) {
        try {
            Boolean bool = (Boolean) pluginValueSet.objectValue(14, Boolean.class);
            if (bool != null) {
                C9414td.f41934t = bool.booleanValue();
            }
        } catch (Exception unused) {
        }
    }
}
