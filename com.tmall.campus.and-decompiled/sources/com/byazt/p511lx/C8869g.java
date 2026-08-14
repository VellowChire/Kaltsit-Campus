package com.byazt.p511lx;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.ViewGroup;
import com.byazt.p291bw.C7303vf;
import com.byazt.p392gn.InterfaceC8009i;
import com.byazt.p392gn.InterfaceC8012w;
import com.byazt.p562oh.C9289dt;
import com.byazt.p647sb.InterfaceC9886vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p824zu.InterfaceC11202a;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;

/* JADX INFO: renamed from: com.byazt.lx.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_END_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C8869g extends AbstractC8868dt {

    /* JADX INFO: renamed from: fo */
    public InterfaceC8012w f39267fo;

    public C8869g(InterfaceC9886vf interfaceC9886vf) {
        super(interfaceC9886vf);
    }

    /* JADX INFO: renamed from: vf */
    private InterfaceC8009i m41269vf() {
        return (InterfaceC8009i) this.f46752mj;
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public Integer isReadyStatus() {
        return AbstractC8868dt.isReadyStatus(((AbstractC8868dt) this).f39266y);
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public void showSplashAd(ViewGroup viewGroup) {
        super.showSplashAd(viewGroup);
        if (((AbstractC8868dt) this).f39266y != null) {
            ((AbstractC8868dt) this).f39266y.apply(C9289dt.m43885vf().m43888vf(6152).m43890vf(Void.class).m43889vf(20060, viewGroup).m43887a());
        }
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public void showSplashCardView(ViewGroup viewGroup, Activity activity) {
        super.showSplashCardView(viewGroup, activity);
        if (((AbstractC8868dt) this).f39266y != null) {
            ((AbstractC8868dt) this).f39266y.apply(C9289dt.m43885vf().m43888vf(6154).m43890vf(Void.class).m43889vf(20060, viewGroup).m43889vf(20033, activity).m43887a());
        }
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public void hideSkipBtn() {
        super.hideSkipBtn();
        if (((AbstractC8868dt) this).f39266y != null) {
            ((AbstractC8868dt) this).f39266y.apply(C9289dt.m43885vf().m43888vf(6165).m43890vf(Void.class).m43887a());
        }
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public void showMinWindow(Rect rect, InterfaceC8012w interfaceC8012w) {
        super.showMinWindow(rect, interfaceC8012w);
        if (((AbstractC8868dt) this).f39266y != null) {
            ((AbstractC8868dt) this).f39266y.apply(C9289dt.m43885vf().m43888vf(6161).m43890vf(Void.class).m43889vf(20067, rect).m43887a());
        }
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public void splashMinWindowAnimationFinish() {
        super.splashMinWindowAnimationFinish();
        if (((AbstractC8868dt) this).f39266y != null) {
            ((AbstractC8868dt) this).f39266y.apply(C9289dt.m43885vf().m43888vf(6162).m43890vf(Void.class).m43887a());
        }
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public Bitmap getSplashBitMap() {
        if (((AbstractC8868dt) this).f39266y != null) {
            Object objApply = ((AbstractC8868dt) this).f39266y.apply(C9289dt.m43885vf().m43888vf(6163).m43890vf(Bitmap.class).m43887a());
            if (objApply instanceof Bitmap) {
                return (Bitmap) objApply;
            }
        }
        return null;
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.byazt.p511lx.AbstractC8868dt
    public <T> T callMethod(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        String strStringValue;
        if (i == 8143) {
            return (T) Double.valueOf(getCpm());
        }
        int iIntValue = 0;
        if (i == 1009) {
            if (pluginValueSet != null && pluginValueSet.booleanValue(20040, false)) {
                InterfaceC8012w interfaceC8012w = this.f39267fo;
                if (!(interfaceC8012w instanceof InterfaceC11202a)) {
                    return null;
                }
                ((InterfaceC11202a) interfaceC8012w).mo27514dt();
                return null;
            }
            if (m41269vf() == null) {
                return null;
            }
            m41269vf().mo27514dt();
            return null;
        }
        if (i == 1017) {
            if (m41269vf() == null) {
                return null;
            }
            if (pluginValueSet == null) {
                strStringValue = "";
            } else {
                iIntValue = pluginValueSet.intValue(8014, 0);
                strStringValue = pluginValueSet.stringValue(8015);
            }
            m41269vf().mo27517vf(new C7303vf(iIntValue, strStringValue));
            return null;
        }
        if (i == 1011) {
            boolean zBooleanValue = pluginValueSet != null ? pluginValueSet.booleanValue(20040, false) : false;
            if (pluginValueSet != null) {
                pluginValueSet.intValue(8552);
            }
            if (zBooleanValue) {
                InterfaceC8012w interfaceC8012w2 = this.f39267fo;
                if (!(interfaceC8012w2 instanceof InterfaceC11202a)) {
                    return null;
                }
                ((InterfaceC11202a) interfaceC8012w2).mo27513a(2);
                return null;
            }
            if (m41269vf() == null) {
                return null;
            }
            m41269vf().mo27513a(2);
            return null;
        }
        if (i == 1008) {
            if (pluginValueSet != null && pluginValueSet.booleanValue(20040, false)) {
                InterfaceC8012w interfaceC8012w3 = this.f39267fo;
                if (!(interfaceC8012w3 instanceof InterfaceC11202a)) {
                    return null;
                }
                ((InterfaceC11202a) interfaceC8012w3).mo27515i();
                return null;
            }
            if (m41269vf() == null) {
                return null;
            }
            m41269vf().mo27515i();
            return null;
        }
        if (i == 1019) {
            boolean zBooleanValue2 = pluginValueSet != null ? pluginValueSet.booleanValue(20040, false) : false;
            if (pluginValueSet != null) {
                pluginValueSet.intValue(8552);
            }
            if (zBooleanValue2) {
                InterfaceC8012w interfaceC8012w4 = this.f39267fo;
                if (!(interfaceC8012w4 instanceof InterfaceC11202a)) {
                    return null;
                }
                ((InterfaceC11202a) interfaceC8012w4).mo27516vf(1);
                return null;
            }
            if (m41269vf() == null) {
                return null;
            }
            m41269vf().mo27516vf(1);
            return null;
        }
        if (i == 1074) {
            if (m41269vf() != null) {
                return (T) m41269vf().getActivity();
            }
            return null;
        }
        if (i == 1051) {
            m41269vf();
            return null;
        }
        if (i == 1052) {
            m41269vf();
            return null;
        }
        if (i == 6156) {
            if (m41269vf() == null) {
                return null;
            }
            m41269vf().mo31483l_();
            return null;
        }
        if (i != 8111) {
            return null;
        }
        setCpm(pluginValueSet.doubleValue(8016));
        return null;
    }
}
