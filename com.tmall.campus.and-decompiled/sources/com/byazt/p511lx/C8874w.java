package com.byazt.p511lx;

import android.app.Activity;
import com.byazt.p291bw.C7303vf;
import com.byazt.p562oh.C9289dt;
import com.byazt.p647sb.InterfaceC9886vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p723vn.InterfaceC10344vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;

/* JADX INFO: renamed from: com.byazt.lx.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_END_TIME, 80})
public class C8874w extends AbstractC8868dt {
    public C8874w(InterfaceC9886vf interfaceC9886vf) {
        super(interfaceC9886vf);
    }

    /* JADX INFO: renamed from: vf */
    private InterfaceC10344vf m41273vf() {
        return (InterfaceC10344vf) this.f46752mj;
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
                return objApply.toString();
            }
            return null;
        }
        return super.getReqId();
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
            if (m41273vf() == null) {
                return null;
            }
            m41273vf().mo31523vf();
            return null;
        }
        if (i == 1017) {
            if (m41273vf() == null) {
                return null;
            }
            if (pluginValueSet == null) {
                strStringValue = "";
            } else {
                iIntValue = pluginValueSet.intValue(8014, 0);
                strStringValue = pluginValueSet.stringValue(8015);
            }
            m41273vf().mo31524vf(new C7303vf(iIntValue, strStringValue));
            return null;
        }
        if (i == 1009) {
            if (m41273vf() == null) {
                return null;
            }
            m41273vf().mo31519a();
            return null;
        }
        if (i == 1014) {
            if (m41273vf() == null) {
                return null;
            }
            m41273vf().mo31522t();
            return null;
        }
        if (i == 1015) {
            if (m41273vf() == null) {
                return null;
            }
            m41273vf().mo31520dt();
            return null;
        }
        if (i != 1016 || m41273vf() == null) {
            return null;
        }
        m41273vf().mo31521i();
        return null;
    }
}
