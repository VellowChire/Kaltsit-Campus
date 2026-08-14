package com.byazt.p511lx;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.byazt.hwf.InterfaceC8181vf;
import com.byazt.p321de.C7494fo;
import com.byazt.p559ob.C9274vf;
import com.byazt.p562oh.C9289dt;
import com.byazt.p647sb.InterfaceC9886vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.lx.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_END_TIME, 15})
public class C8872t extends AbstractC8868dt {
    public C8872t(InterfaceC9886vf interfaceC9886vf) {
        super(interfaceC9886vf);
    }

    /* JADX INFO: renamed from: vf */
    private InterfaceC8181vf m41272vf() {
        return (InterfaceC8181vf) this.f46752mj;
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public Integer isReadyStatus() {
        return AbstractC8868dt.isReadyStatus(((AbstractC8868dt) this).f39266y);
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
    public View getAdView() {
        if (((AbstractC8868dt) this).f39266y != null) {
            Object objApply = ((AbstractC8868dt) this).f39266y.apply(C9289dt.m43885vf().m43888vf(6081).m43890vf(View.class).m43887a());
            if (objApply instanceof View) {
                return (View) objApply;
            }
            return null;
        }
        return super.getAdView();
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public boolean hasDislike() {
        try {
            if (((AbstractC8868dt) this).f39266y != null) {
                Object objApply = ((AbstractC8868dt) this).f39266y.apply(C9289dt.m43885vf().m43888vf(8135).m43890vf(Boolean.class).m43887a());
                if (objApply instanceof Boolean) {
                    return ((Boolean) objApply).booleanValue();
                }
                return false;
            }
        } catch (Exception unused) {
        }
        return super.hasDislike();
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public void registerViewForInteraction(Activity activity, @NonNull ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, C7494fo c7494fo, List<View> list4) {
        if (((AbstractC8868dt) this).f39266y != null) {
            ((AbstractC8868dt) this).f39266y.apply(C9289dt.m43885vf().m43888vf(8159).m43890vf(Void.class).m43889vf(20033, activity).m43889vf(8067, viewGroup).m43889vf(8068, list).m43889vf(8069, list2).m43889vf(8070, list3).m43889vf(8071, C7494fo.m32043vf(c7494fo)).m43887a());
        }
    }

    @Override // com.byazt.p511lx.AbstractC8868dt
    public <T> T callMethod(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        if (i == 1008) {
            if (!(this.f46752mj instanceof InterfaceC8181vf)) {
                return null;
            }
            m41272vf().mo31565a(null);
            return null;
        }
        if (i != 1009) {
            if (i != 1014) {
                if (i == 1016) {
                    boolean z = this.f46752mj instanceof InterfaceC8181vf;
                } else if (i == 8111) {
                    setCpm(pluginValueSet.doubleValue(8016));
                } else if (i == 8140) {
                    String strStringValue = pluginValueSet.stringValue(8045);
                    String strStringValue2 = pluginValueSet.stringValue(8046);
                    int iIntValue = pluginValueSet.intValue(8047);
                    String strStringValue3 = pluginValueSet.stringValue(8048);
                    String strStringValue4 = pluginValueSet.stringValue(8049);
                    String strStringValue5 = pluginValueSet.stringValue(8050);
                    int iIntValue2 = pluginValueSet.intValue(8051);
                    int iIntValue3 = pluginValueSet.intValue(8052);
                    List<String> list = (List) pluginValueSet.objectValue(8053, List.class);
                    String strStringValue6 = pluginValueSet.stringValue(8054);
                    boolean zBooleanValue = pluginValueSet.booleanValue(8055);
                    String strStringValue7 = pluginValueSet.stringValue(8056);
                    String strStringValue8 = pluginValueSet.stringValue(8057);
                    Object objObjectValue = pluginValueSet.objectValue(8036, Object.class);
                    String strStringValue9 = pluginValueSet.stringValue(8058);
                    double dDoubleValue = pluginValueSet.doubleValue(8016);
                    boolean zBooleanValue2 = pluginValueSet.booleanValue(8033);
                    int iIntValue4 = pluginValueSet.intValue(8060);
                    String strStringValue10 = pluginValueSet.stringValue(8061);
                    String strStringValue11 = pluginValueSet.stringValue(8061);
                    long jLongValue = pluginValueSet.longValue(8078);
                    String strStringValue12 = pluginValueSet.stringValue(8079);
                    Map<String, String> map = (Map) pluginValueSet.objectValue(8427, Map.class);
                    String strStringValue13 = pluginValueSet.stringValue(8080);
                    String strStringValue14 = pluginValueSet.stringValue(8081);
                    double dDoubleValue2 = pluginValueSet.doubleValue(8082);
                    int iIntValue5 = pluginValueSet.intValue(8059);
                    String strStringValue15 = pluginValueSet.stringValue(8551);
                    String strStringValue16 = pluginValueSet.stringValue(8559);
                    setTitle(strStringValue);
                    setAdDescription(strStringValue2);
                    setAppSize(iIntValue);
                    setIconUrl(strStringValue3);
                    setSource(strStringValue4);
                    setImageUrl(strStringValue5);
                    setImageHeight(iIntValue2);
                    setImageWidth(iIntValue3);
                    setImages(list);
                    setPackageName(strStringValue6);
                    setIsAppDownload(zBooleanValue);
                    setAppName(strStringValue7);
                    setAuthorName(strStringValue8);
                    if (TextUtils.equals(getAdNetWorkName(), "baidu")) {
                        putExtraMsg(MediationConstant.BAIDU_DISLIKE_INFO, objObjectValue);
                    }
                    setLevelTag(strStringValue9);
                    setCpm(dDoubleValue);
                    setExpressAd(zBooleanValue2);
                    setImageMode(iIntValue4);
                    setInteractionType(iIntValue5);
                    setActionText(strStringValue10);
                    setStore(strStringValue11);
                    setPackageSizeBytes(jLongValue);
                    setPermissionsUrl(strStringValue12);
                    setPermissionsMap(map);
                    setPrivacyAgreement(strStringValue13);
                    setVersionName(strStringValue14);
                    setRating(dDoubleValue2);
                    setFunctionDescUrl(strStringValue15);
                    setRegUrl(strStringValue16);
                } else if (i == 8207) {
                    setLevelTag(pluginValueSet.stringValue(8058));
                }
            } else if (this.f46752mj instanceof InterfaceC8181vf) {
                InterfaceC9886vf interfaceC9886vf = ((AbstractC8868dt) this).f39265g;
                if (interfaceC9886vf != null) {
                    C9274vf.m43829vf(interfaceC9886vf.mo47746a());
                }
                m41272vf().mo31574vf();
            }
        } else if (this.f46752mj instanceof InterfaceC8181vf) {
            m41272vf().mo31577vf((View) null);
            return null;
        }
        return null;
    }
}
