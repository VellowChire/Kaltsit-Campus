package com.byazt.p523mj;

import android.content.Context;
import android.util.SparseArray;
import com.byazt.aka.C6997a;
import com.byazt.hel.C8119vf;
import com.byazt.hpr.C8149vf;
import com.byazt.p291bw.C7303vf;
import com.byazt.p332dr.AbstractC7546a;
import com.byazt.p431id.AbstractC8268vf;
import com.byazt.p483kk.C8651a;
import com.byazt.p483kk.C8655vf;
import com.byazt.p511lx.InterfaceC8867a;
import com.byazt.p562oh.C9289dt;
import com.byazt.p567om.C9318vf;
import com.byazt.p590po.C9508vf;
import com.byazt.p647sb.C9885a;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p740wg.C10441t;
import com.byazt.zsh.C11189dt;
import com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.mj.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 120, 63})
public abstract class AbstractC8949a extends AbstractC7546a {
    public static final int CLICK_TIMES = 60;
    public static final int SHOW_TIMES = 2;

    /* JADX INFO: renamed from: a */
    public C10441t f39733a;

    /* JADX INFO: renamed from: dt */
    public C9885a f39734dt;

    /* JADX INFO: renamed from: fo */
    public String f39735fo;

    /* JADX INFO: renamed from: g */
    public String f39736g;

    /* JADX INFO: renamed from: i */
    public Map<String, Object> f39737i;

    /* JADX INFO: renamed from: mj */
    public int f39738mj;

    /* JADX INFO: renamed from: t */
    public Function<SparseArray<Object>, Object> f39739t;

    /* JADX INFO: renamed from: w */
    public boolean f39740w;

    /* JADX INFO: renamed from: y */
    public int f39741y;

    /* JADX INFO: renamed from: z */
    public C10105a f39742z;

    public abstract <T> T callManager(int i, PluginValueSet pluginValueSet, Class<T> cls);

    public AbstractC8949a(String str, InterfaceC8867a interfaceC8867a) {
        super(interfaceC8867a);
        this.f39737i = new ConcurrentHashMap();
        this.f39740w = false;
        this.f39738mj = 0;
        this.f39741y = 0;
        this.f39735fo = str;
    }

    public void callLoaderFail(int i, String str) {
        notifyLoadFail(new C7303vf(i, str));
    }

    @Override // com.byazt.p332dr.AbstractC7546a
    public final void startLoad(Context context, C9885a c9885a, C10105a c10105a, Map<String, Object> map) {
        this.f39734dt = c9885a;
        this.f39742z = c10105a;
        this.f39733a = new C10441t(c9885a.m47752cp(), c9885a.m47764l(), c9885a.m47760h(), c9885a.m47765lg(), c9885a.m47789xj());
        C9508vf c9508vfM44026vf = C9318vf.m44026vf(c9885a.m47763ju());
        this.f39736g = c9508vfM44026vf != null ? c9508vfM44026vf.getNetworkSdkVersion() : "";
        C9289dt c9289dtM43885vf = C9289dt.m43885vf();
        c9289dtM43885vf.m43889vf(AVMDLDataLoader.KeyIsLiveMobileDownloadAllow, this);
        if (C6997a.m26889vf() >= 5900) {
            c9289dtM43885vf.m43889vf(AVMDLDataLoader.KeyIsLiveWaitP2pReadyThreshold, C8655vf.m40038vf(context));
        } else {
            c9289dtM43885vf.m43889vf(AVMDLDataLoader.KeyIsLiveWaitP2pReadyThreshold, context);
        }
        c9289dtM43885vf.m43889vf(AVMDLDataLoader.KeyIsLiveMobileUploadAllow, this.f39735fo);
        c9289dtM43885vf.m43889vf(8546, C11189dt.m54924vf(this.f39733a.m50976vf()));
        if (c10105a.mo49187fj() != null) {
            c9289dtM43885vf.m43889vf(8548, C11189dt.m54924vf(c10105a.mo49187fj()));
        }
        Function<SparseArray<Object>, Object> functionM36830w = C8149vf.m36815vf().m36830w();
        if (functionM36830w != null) {
            c9289dtM43885vf.m43890vf(Void.class);
            c9289dtM43885vf.m43888vf(8106);
            functionM36830w.apply(c9289dtM43885vf.m43887a());
            return;
        }
        notifyLoadFail(new C7303vf("Adn custom class loader is null"));
    }

    @Override // com.byazt.p511lx.InterfaceC8873vf
    public String getSdkVersion(String str) {
        return this.f39736g;
    }

    public void mediationCallShow() {
        this.f39740w = true;
    }

    public String getAdm() {
        C9885a c9885a = this.f39734dt;
        if (c9885a != null) {
            return c9885a.m47772pw();
        }
        return "";
    }

    public Object getExtraDataNoParse() {
        C9885a c9885a = this.f39734dt;
        if (c9885a != null) {
            return c9885a.m47756fj();
        }
        return "";
    }

    public int getBiddingType() {
        C9885a c9885a = this.f39734dt;
        if (c9885a != null) {
            return c9885a.m47779tn();
        }
        return 0;
    }

    public void setExtraInfo(Map<String, Object> map) {
        if (map != null) {
            this.f39737i.clear();
            this.f39737i.putAll(map);
        }
    }

    public Integer isReadyStatus() {
        if (this.f39739t == null) {
            return 1;
        }
        Integer numM36515vf = C8119vf.m36515vf(this.f39739t.apply(C9289dt.m43885vf().m43888vf(8121).m43890vf(Object.class).m43889vf(20068, 1).m43887a()));
        if (numM36515vf == null) {
            return 1;
        }
        return numM36515vf;
    }

    public void receiveBidResult(boolean z, double d, int i, Map<String, Object> map) {
        if (this.f39739t != null) {
            this.f39739t.apply(C9289dt.m43885vf().m43888vf(8225).m43890vf(Void.class).m43889vf(8406, Boolean.valueOf(z)).m43889vf(8407, Double.valueOf(d)).m43889vf(8408, Integer.valueOf(i)).m43889vf(8075, map).m43887a());
        }
    }

    public void onPause() {
        if (this.f39739t != null) {
            this.f39739t.apply(C9289dt.m43885vf().m43888vf(8149).m43890vf(Void.class).m43887a());
        }
    }

    public void onResume() {
        if (this.f39739t != null) {
            this.f39739t.apply(C9289dt.m43885vf().m43888vf(8148).m43890vf(Void.class).m43887a());
        }
    }

    public void onDestroy() {
        if (this.f39739t != null) {
            this.f39739t.apply(C9289dt.m43885vf().m43888vf(8109).m43890vf(Void.class).m43887a());
        }
    }

    @Override // com.byazt.p332dr.AbstractC7546a, com.byazt.ezw.AbstractC7729dt
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        if (i == 8221) {
            this.f39739t = (Function) pluginValueSet.objectValue(8405, Function.class);
        } else {
            if (i == 8137) {
                T t = (T) getAdm();
                C8651a.m40000a(MediationConstant.TAG, "Adn custom loader : getAdm = ".concat(String.valueOf(t)));
                return t;
            }
            if (i == 8224) {
                T t2 = (T) getExtraDataNoParse();
                C8651a.m40000a(MediationConstant.TAG, "Adn custom loader : getExtraDataNoParse = ".concat(String.valueOf(t2)));
                return t2;
            }
            if (i == 8226) {
                T t3 = (T) Integer.valueOf(getBiddingType());
                C8651a.m40000a(MediationConstant.TAG, "Adn custom loader : getBiddingType = ".concat(String.valueOf(t3)));
                return t3;
            }
            if (i == 8227 && pluginValueSet != null) {
                Map<String, Object> map = (Map) pluginValueSet.objectValue(8075, Map.class);
                C8651a.m40000a(MediationConstant.TAG, "Adn custom loader : setExtraInfo map =".concat(String.valueOf(map)));
                setExtraInfo(map);
            }
        }
        return (T) callManager(i, pluginValueSet, cls);
    }

    public final void checkLoadSuccess(AbstractC8268vf.vf vfVar) {
        if (!hasNotifySuccess()) {
            C8651a.m40003dt(MediationConstant.TAG, "自定义Adapter 调用错误需要在load成功之后才可以调用");
        } else if (vfVar != null) {
            vfVar.mo37711vf();
        }
    }

    public final void checkShow(AbstractC8268vf.vf vfVar) {
        if (this.f39740w) {
            int i = this.f39738mj;
            if (i < 2) {
                this.f39738mj = i + 1;
                if (vfVar != null) {
                    vfVar.mo37711vf();
                    return;
                }
                return;
            }
            C8651a.m40003dt(MediationConstant.TAG, "自定义Adapter show方法回调次数需要小于2次");
            return;
        }
        C8651a.m40003dt(MediationConstant.TAG, "自定义Adapter show方法回调必须由GroMore触发show时才会生效");
    }

    public final void checkClick(AbstractC8268vf.vf vfVar) {
        int i = this.f39741y;
        if (i < 60) {
            this.f39741y = i + 1;
            if (vfVar != null) {
                vfVar.mo37711vf();
                return;
            }
            return;
        }
        C8651a.m40003dt(MediationConstant.TAG, "自定义Adapter click方法回调次数需要小于60次");
    }

    @Override // com.byazt.p332dr.AbstractC7546a
    public void notifyLoadSuccess(AbstractC10288t abstractC10288t) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(abstractC10288t);
        notifyLoadSuccess(arrayList);
    }

    /* JADX INFO: renamed from: vf */
    public void m41938vf(AbstractC10288t abstractC10288t, double d, Map<String, Object> map) {
        if (d > 0.0d && getBiddingType() == 1) {
            abstractC10288t.setCpm(d);
        }
        if (map != null) {
            this.f39737i.putAll(map);
        }
        abstractC10288t.putExtraMsg(this.f39737i);
        notifyLoadSuccess(abstractC10288t);
    }

    @Override // com.byazt.p332dr.AbstractC7546a, com.byazt.p511lx.InterfaceC8867a
    public void notifyLoadSuccess(List<AbstractC10288t> list) {
        for (AbstractC10288t abstractC10288t : list) {
            abstractC10288t.setMediaExtraInfo(this.f39737i);
            abstractC10288t.setAdType(this.f39734dt.m47788ww());
        }
        super.notifyLoadSuccess(list);
    }
}
