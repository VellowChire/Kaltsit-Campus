package com.byazt.p511lx;

import android.app.Activity;
import com.byazt.p291bw.C7303vf;
import com.byazt.p438ik.InterfaceC8368vf;
import com.byazt.p562oh.C9289dt;
import com.byazt.p647sb.InterfaceC9886vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p776xs.InterfaceC10828vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.lx.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_END_TIME, 73})
public class C8870i extends AbstractC8868dt {
    public C8870i(InterfaceC9886vf interfaceC9886vf) {
        super(interfaceC9886vf);
    }

    /* JADX INFO: renamed from: vf */
    private InterfaceC10828vf m41270vf() {
        return (InterfaceC10828vf) this.f46752mj;
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public Integer isReadyStatus() {
        return AbstractC8868dt.isReadyStatus(((AbstractC8868dt) this).f39266y);
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public void showAd(Activity activity, Object obj, String str) {
        super.showAd(activity, obj, str);
        if (((AbstractC8868dt) this).f39266y != null) {
            ((AbstractC8868dt) this).f39266y.apply(C9289dt.m43885vf().m43888vf(8113).m43890vf(Void.class).m43889vf(20033, activity).m43887a());
        }
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public String getReqId() {
        if (((AbstractC8868dt) this).f39266y != null) {
            Object objApply = ((AbstractC8868dt) this).f39266y.apply(C9289dt.m43885vf().m43888vf(8147).m43890vf(String.class).m43887a());
            if (objApply instanceof String) {
                return (String) objApply;
            }
            return null;
        }
        return super.getReqId();
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public boolean adnHasAdVideoCachedApi() {
        if (((AbstractC8868dt) this).f39266y != null) {
            Object objApply = ((AbstractC8868dt) this).f39266y.apply(C9289dt.m43885vf().m43888vf(8211).m43890vf(Boolean.class).m43887a());
            if (objApply instanceof Boolean) {
                return ((Boolean) objApply).booleanValue();
            }
            return super.adnHasAdVideoCachedApi();
        }
        return super.adnHasAdVideoCachedApi();
    }

    @Override // com.byazt.p511lx.AbstractC8868dt
    public <T> T callMethod(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        String strStringValue;
        if (i == 8143) {
            return (T) Double.valueOf(getCpm());
        }
        if (i == 8111) {
            if (pluginValueSet == null) {
                return null;
            }
            if (!isClientBidding() && !isMultiBiddingAd()) {
                return null;
            }
            setCpm(pluginValueSet.doubleValue(8016));
            return null;
        }
        int iIntValue = 0;
        if (i == 8129) {
            if (pluginValueSet == null) {
                return null;
            }
            setExpressAd(pluginValueSet.booleanValue(8033, false));
            return null;
        }
        if (i == 1008) {
            if (m41270vf() == null) {
                return null;
            }
            m41270vf().mo31534vf();
            return null;
        }
        if (i == 1017) {
            if (m41270vf() == null) {
                return null;
            }
            if (pluginValueSet == null) {
                strStringValue = "";
            } else {
                iIntValue = pluginValueSet.intValue(8014, 0);
                strStringValue = pluginValueSet.stringValue(8015);
            }
            m41270vf().mo31535vf(new C7303vf(iIntValue, strStringValue));
            return null;
        }
        if (i == 1009) {
            if (m41270vf() == null) {
                return null;
            }
            m41270vf().mo31530g_();
            return null;
        }
        if (i == 1014) {
            if (m41270vf() == null) {
                return null;
            }
            m41270vf().mo31531h_();
            return null;
        }
        if (i == 1026) {
            if (m41270vf() == null) {
                return null;
            }
            m41270vf().mo31529dt();
            return null;
        }
        if (i == 1021) {
            if (m41270vf() == null) {
                return null;
            }
            m41270vf().mo31532i();
            return null;
        }
        if (i == 1037) {
            if (m41270vf() == null) {
                return null;
            }
            m41270vf().mo31537w();
            return null;
        }
        if (i != 1018 || m41270vf() == null) {
            return null;
        }
        final boolean zBooleanValue = pluginValueSet.booleanValue(8017);
        final float fIntValue = pluginValueSet.intValue(8018);
        final String strStringValue2 = pluginValueSet.stringValue(8019);
        m41270vf().mo31536vf(new InterfaceC8368vf() { // from class: com.byazt.lx.i.1
            @Override // com.byazt.p438ik.InterfaceC8368vf
            /* JADX INFO: renamed from: dt */
            public Map<String, Object> mo31516dt() {
                return null;
            }

            @Override // com.byazt.p438ik.InterfaceC8368vf
            /* JADX INFO: renamed from: vf */
            public boolean mo31518vf() {
                return zBooleanValue;
            }

            @Override // com.byazt.p438ik.InterfaceC8368vf
            /* JADX INFO: renamed from: a */
            public float mo31515a() {
                return fIntValue;
            }

            @Override // com.byazt.p438ik.InterfaceC8368vf
            /* JADX INFO: renamed from: t */
            public String mo31517t() {
                return strStringValue2;
            }
        });
        return null;
    }
}
