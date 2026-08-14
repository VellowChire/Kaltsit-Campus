package com.byazt.p332dr;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import com.anythink.network.gdt.GDTATConst;
import com.byazt.aka.C6997a;
import com.byazt.hpr.C8149vf;
import com.byazt.p362fc.C7753vf;
import com.byazt.p420hs.C8157vf;
import com.byazt.p483kk.C8651a;
import com.byazt.p483kk.C8655vf;
import com.byazt.p511lx.InterfaceC8867a;
import com.byazt.p540nf.InterfaceC9133dt;
import com.byazt.p562oh.C9289dt;
import com.byazt.p567om.C9313a;
import com.byazt.p567om.C9315i;
import com.byazt.p567om.C9318vf;
import com.byazt.p647sb.C9885a;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p688tw.C10162g;
import com.byazt.p750wq.C10501i;
import com.byazt.p786yd.C10881a;
import com.byazt.p786yd.C10885vf;
import com.byazt.p813zj.C11071vf;
import com.byazt.vog.C10348a;
import com.byazt.zsh.C11189dt;
import com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.dr.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SIDX_VIDEO_WINDOW_SIZE, 15})
public class C7548t extends AbstractC7546a {

    /* JADX INFO: renamed from: a */
    public C7549vf f31963a;

    /* JADX INFO: renamed from: dt */
    public C10105a f31964dt;

    /* JADX INFO: renamed from: t */
    public C9885a f31965t;

    public C7548t(InterfaceC8867a interfaceC8867a) {
        super(interfaceC8867a);
    }

    @Override // com.byazt.p332dr.AbstractC7546a
    public void startLoad(Context context, C9885a c9885a, C10105a c10105a, Map<String, Object> map) {
        this.f31965t = c9885a;
        this.f31964dt = c10105a;
        C9289dt c9289dtM32229vf = m32229vf(c9885a, c10105a, map);
        if (c9289dtM32229vf != null) {
            this.f31963a = new C7549vf(c10105a, c9885a, this);
            c9289dtM32229vf.m43889vf(8429, c9885a.m47773qa());
            c9289dtM32229vf.m43889vf(8430, c9885a.m47753cz());
            c9289dtM32229vf.m43889vf(AVMDLDataLoader.KeyIsLiveMobileDownloadAllow, this.f31963a);
            c9289dtM32229vf.m43889vf(AVMDLDataLoader.KeyIsLiveMobileUploadAllow, c9885a.m47762jq());
            c9289dtM32229vf.m43889vf(8561, Integer.valueOf(c9885a.m47771po()));
            m32231vf(context, c9885a.m47763ju(), c9289dtM32229vf);
        }
    }

    @Override // com.byazt.p332dr.AbstractC7546a, com.byazt.p511lx.InterfaceC8873vf
    public String getBiddingToken(Context context, C9885a c9885a, C10105a c10105a) {
        if (c9885a != null && c10105a != null) {
            HashMap map = new HashMap();
            map.put("bidding_token", "true");
            if (this.f31963a == null) {
                this.f31963a = new C7549vf(c10105a, c9885a, this);
                C9289dt c9289dtM43885vf = C9289dt.m43885vf();
                c9289dtM43885vf.m43889vf(AVMDLDataLoader.KeyIsLiveMobileDownloadAllow, this.f31963a);
                c9289dtM43885vf.m43889vf(AVMDLDataLoader.KeyIsLiveMobileUploadAllow, c9885a.m47762jq());
                C9289dt c9289dtM43885vf2 = C9289dt.m43885vf();
                c9289dtM43885vf2.m43889vf(8449, map);
                C9289dt c9289dtM43885vf3 = C9289dt.m43885vf();
                c9289dtM43885vf3.m43889vf(8443, c9289dtM43885vf2.m43887a());
                c9289dtM43885vf.m43889vf(8090, C9289dt.m43886vf(c10105a.mo49187fj()).m43889vf(8089, c9289dtM43885vf3.m43887a()).m43887a());
                Function<SparseArray<Object>, Object> functionM36830w = C8149vf.m36815vf().m36830w();
                if (functionM36830w != null) {
                    C9289dt c9289dtM43885vf4 = C9289dt.m43885vf();
                    c9289dtM43885vf4.m43889vf(AVMDLDataLoader.KeyIsLiveWaitP2pReadyThreshold, C8655vf.m40038vf(context)).m43888vf(8106).m43890vf(Void.class);
                    C9315i.m44014vf(c9289dtM43885vf4, c9289dtM43885vf);
                    functionM36830w.apply(c9289dtM43885vf4.m43887a());
                } else {
                    C8651a.m40000a(MediationConstant.TAG, "load ad class loader is null ");
                }
            }
            if (this.f31963a != null && c10105a.mo49195jq() != null) {
                C10881a c10881aM53109yz = c10105a.mo49195jq().m53109yz();
                return this.f31963a.getBiddingToken(context, c9885a.m47764l(), C11071vf.m54015vf(c10881aM53109yz != null ? c10881aM53109yz.m53093w() : null));
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    private void m32231vf(Context context, String str, C9289dt c9289dt) {
        C9885a c9885a = this.f31965t;
        Function<SparseArray<Object>, Object> functionM51419vf = (c9885a == null || this.f31964dt == null) ? null : C10501i.m51419vf(c9885a.m47763ju(), this.f31964dt.mo49221tn(), this.f31965t.m47765lg());
        C9318vf.m44029vf(str, functionM51419vf != null);
        if (functionM51419vf != null) {
            this.f31965t.m47749a(true);
            functionM51419vf.apply(C9289dt.m43885vf().m43888vf(8241).m43890vf(Void.class).m43889vf(AVMDLDataLoader.KeyIsLiveWaitP2pReadyThreshold, C8655vf.m40038vf(context)).m43889vf(8424, c9289dt.m43887a()).m43887a());
        } else {
            this.f31965t.m47749a(false);
            m32230vf(context, c9289dt);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m32230vf(Context context, C9289dt c9289dt) {
        Function<SparseArray<Object>, Object> functionM36830w = C8149vf.m36815vf().m36830w();
        if (functionM36830w != null) {
            if (C6997a.m26889vf() >= 5900) {
                C9289dt c9289dtM43890vf = C9289dt.m43885vf().m43889vf(AVMDLDataLoader.KeyIsLiveWaitP2pReadyThreshold, C8655vf.m40038vf(context)).m43888vf(8106).m43890vf(Void.class);
                C9315i.m44014vf(c9289dtM43890vf, c9289dt);
                functionM36830w.apply(c9289dtM43890vf.m43887a());
                return;
            } else {
                c9289dt.m43889vf(AVMDLDataLoader.KeyIsLiveWaitP2pReadyThreshold, C8655vf.m40038vf(context)).m43888vf(8106).m43890vf(Void.class);
                functionM36830w.apply(c9289dt.m43887a());
                return;
            }
        }
        C8651a.m40000a(MediationConstant.TAG, "load ad class loader is null ");
    }

    /* JADX INFO: renamed from: vf */
    private C9289dt m32229vf(C9885a c9885a, C10105a c10105a, Map<String, Object> map) {
        HashMap map2 = null;
        if (c9885a == null || c10105a == null || c10105a.mo49195jq() == null) {
            return null;
        }
        C9289dt c9289dtM43885vf = C9289dt.m43885vf();
        C10885vf c10885vfMo49195jq = c10105a.mo49195jq();
        C10881a c10881aM53109yz = c10885vfMo49195jq.m53109yz();
        C9289dt c9289dtM43889vf = C9289dt.m43886vf(c10105a.mo49187fj()).m43889vf(15, c10885vfMo49195jq.mo28814h()).m43889vf(13, Integer.valueOf(c10105a.mo49184e())).m43889vf(7, Integer.valueOf(c10885vfMo49195jq.mo28828w())).m43889vf(8, Integer.valueOf(c10885vfMo49195jq.mo28820mj())).m43889vf(16, Integer.valueOf(c10885vfMo49195jq.mo28819lg())).m43889vf(20, Integer.valueOf(c10885vfMo49195jq.mo28816jq())).m43889vf(11, Boolean.valueOf(c10885vfMo49195jq.mo28812fo())).m43889vf(17, Integer.valueOf(c10105a.mo49213qa()));
        C9289dt c9289dtM43885vf2 = C9289dt.m43885vf();
        HashMap map3 = new HashMap();
        if (c10881aM53109yz != null) {
            if (c10881aM53109yz.m53093w() != null) {
                map3.putAll(c10881aM53109yz.m53093w());
            }
            if (c9885a.m47790y() != null) {
                map3.put("waterfall_config", c9885a.m47790y());
            }
            map3.put("dynamic_adapter_type", Integer.valueOf(C10348a.m50529vf().m50532dt()));
            map3.put("wf_dynamic_adapter_type", Integer.valueOf(C10348a.m50529vf().m50533i()));
            C7753vf.m34058vf(c10105a, c9885a.m47790y(), map3);
            c9289dtM43885vf2.m43889vf(8444, Boolean.valueOf(c10881aM53109yz.m53091t())).m43889vf(8445, Boolean.valueOf(c10881aM53109yz.m53092vf())).m43889vf(8446, Boolean.valueOf(c10881aM53109yz.m53081a())).m43889vf(8447, Float.valueOf(c10881aM53109yz.m53082dt())).m43889vf(8448, Boolean.valueOf(c10881aM53109yz.m53086i())).m43889vf(8450, Boolean.valueOf(c10881aM53109yz.m53090mj())).m43889vf(8451, c10881aM53109yz.m53094y()).m43889vf(8454, Boolean.valueOf(c10881aM53109yz.m53084g())).m43889vf(8455, Float.valueOf(c10881aM53109yz.m53095z())).m43889vf(8456, Float.valueOf(c10881aM53109yz.m53088l()));
        } else {
            map3.put("dynamic_adapter_type", Integer.valueOf(C10348a.m50529vf().m50532dt()));
            map3.put("wf_dynamic_adapter_type", Integer.valueOf(C10348a.m50529vf().m50533i()));
        }
        C10162g c10162gMo49555a = C8157vf.m36867l().m36875cp().mo49555a();
        if (c10162gMo49555a != null) {
            map3.put("lng", Double.valueOf(c10162gMo49555a.m49552a()));
            map3.put("lat", Double.valueOf(c10162gMo49555a.m49553vf()));
            map3.put(GDTATConst.EXTRA_DATA.LOC_TIME, Long.valueOf(System.currentTimeMillis() / 1000));
        } else {
            map3.put("lng", -1);
            map3.put("lat", -1);
            map3.put(GDTATConst.EXTRA_DATA.LOC_TIME, -1);
        }
        map3.put("load_can_log", Boolean.valueOf(C10348a.m50529vf().m50534mj()));
        c9289dtM43885vf2.m43889vf(8449, map3);
        c9289dtM43885vf2.m43889vf(8044, map3);
        m32232vf(c9289dtM43885vf2, c10885vfMo49195jq, c10881aM53109yz);
        c9289dtM43889vf.m43889vf(8443, c9289dtM43885vf2.m43887a());
        c9289dtM43885vf.m43889vf(8090, C11189dt.m54924vf(C9289dt.m43886vf(c10105a.mo49187fj()).m43889vf(8089, c9289dtM43889vf.m43887a()).m43887a()));
        c9289dtM43885vf.m43889vf(AVMDLDataLoader.KeyIsLiveCacheThresholdP2pToHttp, c9885a.m47764l());
        c9289dtM43885vf.m43889vf(4, c10105a.mo49178c());
        c9289dtM43885vf.m43889vf(8003, c9885a.m47763ju());
        c9289dtM43885vf.m43889vf(17, Integer.valueOf(c10105a.mo49213qa()));
        if (c10105a.mo49233xj() != null) {
            HashMap map4 = new HashMap();
            for (Map.Entry<String, Object> entry : c10105a.mo49233xj().entrySet()) {
                Object value = entry.getValue();
                map4.put(entry.getKey(), value == null ? null : value.toString());
            }
            map2 = map4;
        }
        if (map2 != null) {
            c9289dtM43885vf.m43889vf(8013, map2);
        }
        if (map != null) {
            c9289dtM43885vf.m43889vf(8096, Integer.valueOf(map.get("ad_load_timeout") != null ? ((Integer) map.get("ad_load_timeout")).intValue() : 3000));
        }
        Object obj = map.get("contentUrl");
        if (obj instanceof String) {
            c9289dtM43885vf.m43889vf(8083, (String) obj);
        }
        Object obj2 = map.get("testDevices");
        if (obj2 instanceof String) {
            c9289dtM43885vf.m43889vf(8084, (String) obj2);
        }
        Object obj3 = map.get("tt_ad_origin_type");
        if (obj3 != null) {
            Integer num = (Integer) obj3;
            int iIntValue = num.intValue();
            if (iIntValue == 1 || iIntValue == 3) {
                c9289dtM43885vf.m43889vf(8033, Boolean.TRUE);
            }
            c9289dtM43885vf.m43889vf(8085, num);
        }
        Object obj4 = map.get("tt_ad_sub_type");
        if (obj4 != null) {
            c9289dtM43885vf.m43889vf(8094, (Integer) obj4);
        }
        Object obj5 = map.get("render_control");
        if (obj5 instanceof Integer) {
            Integer num2 = (Integer) obj5;
            num2.intValue();
            c9289dtM43885vf.m43889vf(8553, num2);
        }
        return c9289dtM43885vf;
    }

    /* JADX INFO: renamed from: vf */
    private void m32232vf(C9289dt c9289dt, C10885vf c10885vf, C10881a c10881a) {
        if (c9289dt == null || c10885vf == null) {
            return;
        }
        if (c10881a != null && !TextUtils.isEmpty(c10881a.m53085h()) && c10881a.m53089lg() != 0) {
            c9289dt.m43889vf(8452, c10881a.m53085h());
            c9289dt.m43889vf(8453, Integer.valueOf(c10881a.m53089lg()));
        } else {
            if (TextUtils.isEmpty(c10885vf.mo28811e()) || c10885vf.mo28823pw() == 0) {
                return;
            }
            c9289dt.m43889vf(8452, c10885vf.mo28811e());
            c9289dt.m43889vf(8453, Integer.valueOf(c10885vf.mo28823pw()));
        }
    }

    @Override // com.byazt.p511lx.InterfaceC8873vf
    public String getSdkVersion(String str) {
        InterfaceC9133dt interfaceC9133dtM44000vf = C9313a.m43996vf().m44000vf(str);
        if (interfaceC9133dtM44000vf != null) {
            return interfaceC9133dtM44000vf.getNetworkSdkVersion();
        }
        return null;
    }
}
