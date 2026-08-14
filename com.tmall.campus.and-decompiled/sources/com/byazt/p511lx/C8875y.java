package com.byazt.p511lx;

import android.app.Activity;
import com.byazt.p291bw.C7303vf;
import com.byazt.p438ik.InterfaceC8368vf;
import com.byazt.p507lq.InterfaceC8849vf;
import com.byazt.p562oh.C9289dt;
import com.byazt.p647sb.InterfaceC9886vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p813zj.C11071vf;
import com.byazt.xzp.C10868dt;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.lx.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_END_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C8875y extends AbstractC8868dt {
    public C8875y(InterfaceC9886vf interfaceC9886vf) {
        super(interfaceC9886vf);
    }

    /* JADX INFO: renamed from: vf */
    private InterfaceC8849vf m41274vf() {
        return (InterfaceC8849vf) this.f46752mj;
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
        if (i == 8115) {
            if (this.f46752mj instanceof InterfaceC8849vf) {
                m41274vf().mo31505i_();
            }
        } else if (i == 8116) {
            if (this.f46752mj instanceof InterfaceC8849vf) {
                m41274vf().mo31506j_();
            }
        } else if (i == 8117) {
            if (this.f46752mj instanceof InterfaceC8849vf) {
                m41274vf().mo31504i();
            }
        } else if (i == 8118) {
            if (this.f46752mj instanceof InterfaceC8849vf) {
                m41274vf().mo31503dt();
            }
        } else if (i == 8119) {
            if (this.f46752mj instanceof InterfaceC8849vf) {
                m41274vf().mo31514w();
            }
        } else if (i == 8230) {
            if (this.f46752mj instanceof InterfaceC8849vf) {
                m41274vf().mo31507vf();
            }
        } else if (i == 8231) {
            if (this.f46752mj instanceof InterfaceC8849vf) {
                final boolean zBooleanValue = pluginValueSet.booleanValue(8017);
                final float fIntValue = pluginValueSet.intValue(8018);
                final String strStringValue2 = pluginValueSet.stringValue(8019);
                Map map = (Map) pluginValueSet.objectValue(8020, Map.class);
                final HashMap map2 = new HashMap();
                if (map != null) {
                    map2.putAll(map);
                }
                InterfaceC8368vf interfaceC8368vf = new InterfaceC8368vf() { // from class: com.byazt.lx.y.1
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

                    @Override // com.byazt.p438ik.InterfaceC8368vf
                    /* JADX INFO: renamed from: dt */
                    public Map<String, Object> mo31516dt() {
                        return map2;
                    }
                };
                C10868dt.m53033vf(interfaceC8368vf, "GMRewardAd reward verify");
                m41274vf().mo31511vf(interfaceC8368vf);
            }
        } else if (i == 1017) {
            if (this.f46752mj instanceof InterfaceC8849vf) {
                int iIntValue = 0;
                if (pluginValueSet == null) {
                    strStringValue = "";
                } else {
                    iIntValue = pluginValueSet.intValue(8014, 0);
                    strStringValue = pluginValueSet.stringValue(8015);
                }
                m41274vf().mo31510vf(new C7303vf(iIntValue, strStringValue));
            }
        } else if (i == 8111) {
            setCpm(pluginValueSet.doubleValue(8016));
        }
        return (T) C11071vf.m54014vf(cls);
    }
}
