package com.byazt.p523mj;

import android.view.View;
import com.byazt.hwf.InterfaceC8181vf;
import com.byazt.p291bw.C7303vf;
import com.byazt.p305cl.C7407vf;
import com.byazt.p431id.AbstractC8268vf;
import com.byazt.p467jr.AbstractC8562t;
import com.byazt.p467jr.C8556a;
import com.byazt.p483kk.C8651a;
import com.byazt.p511lx.InterfaceC8867a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.mj.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 120, 16})
public class C8954vf extends AbstractC8949a {

    /* JADX INFO: renamed from: g */
    public AbstractC8562t f39775g;

    public C8954vf(String str, InterfaceC8867a interfaceC8867a) {
        super(str, interfaceC8867a);
    }

    public void callLoadSucceed(double d, Map<String, Object> map) {
        if (!hasNotifySuccess()) {
            C8651a.m40003dt(MediationConstant.TAG, "自定义Adapter callLoadSuccess");
            C8556a c8556a = new C8556a(this, ((AbstractC8949a) this).f39739t);
            this.f39775g = c8556a;
            c8556a.setMediaExtraInfo(this.f39737i);
            this.f39775g.setAdType(this.f39734dt.m47788ww());
            if (d > 0.0d && getBiddingType() == 1) {
                this.f39775g.setCpm(d);
            }
            if (map != null) {
                this.f39737i.putAll(map);
            }
            this.f39775g.putExtraMsg(this.f39737i);
            notifyLoadSuccess(this.f39775g);
            return;
        }
        C8651a.m40003dt(MediationConstant.TAG, "自定义Adapter 加载成功或者失败回调只能调用一次");
    }

    public void callLoadFail(C7407vf c7407vf) {
        if (!hasNotifyFail()) {
            notifyLoadFail(new C7303vf(49004, C7303vf.m30599vf(49004), c7407vf == null ? -1 : c7407vf.m31189vf(), c7407vf == null ? "" : c7407vf.m31188a()));
        } else {
            C8651a.m40003dt(MediationConstant.TAG, "自定义Adapter 加载成功或者失败回调只能调用一次");
        }
    }

    public void callBannerAdShow() {
        if (this.f39775g != null) {
            checkLoadSuccess(new AbstractC8268vf.vf() { // from class: com.byazt.mj.vf.1
                @Override // com.byazt.p431id.AbstractC8268vf.vf
                /* JADX INFO: renamed from: vf */
                public void mo37711vf() {
                    InterfaceC8181vf interfaceC8181vf = (InterfaceC8181vf) C8954vf.this.f39775g.getTTAdatperCallback();
                    if (interfaceC8181vf != null) {
                        interfaceC8181vf.mo31565a(null);
                    }
                }
            });
        }
    }

    public void callBannerAdClicked() {
        if (this.f39775g != null) {
            checkLoadSuccess(new AbstractC8268vf.vf() { // from class: com.byazt.mj.vf.2
                @Override // com.byazt.p431id.AbstractC8268vf.vf
                /* JADX INFO: renamed from: vf */
                public void mo37711vf() {
                    C8954vf.this.checkClick(new AbstractC8268vf.vf() { // from class: com.byazt.mj.vf.2.1
                        @Override // com.byazt.p431id.AbstractC8268vf.vf
                        /* JADX INFO: renamed from: vf */
                        public void mo37711vf() {
                            InterfaceC8181vf interfaceC8181vf = (InterfaceC8181vf) C8954vf.this.f39775g.getTTAdatperCallback();
                            if (interfaceC8181vf != null) {
                                interfaceC8181vf.mo31577vf((View) null);
                            }
                        }
                    });
                }
            });
        }
    }

    public void callBannerAdClosed() {
        if (this.f39775g != null) {
            checkLoadSuccess(new AbstractC8268vf.vf() { // from class: com.byazt.mj.vf.3
                @Override // com.byazt.p431id.AbstractC8268vf.vf
                /* JADX INFO: renamed from: vf */
                public void mo37711vf() {
                    InterfaceC8181vf interfaceC8181vf = (InterfaceC8181vf) C8954vf.this.f39775g.getTTAdatperCallback();
                    if (interfaceC8181vf != null) {
                        interfaceC8181vf.mo31574vf();
                    }
                }
            });
        }
    }

    @Override // com.byazt.p523mj.AbstractC8949a
    public <T> T callManager(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        double dDoubleValue;
        Map<String, Object> map;
        if (i == 8123) {
            int iIntValue = pluginValueSet.intValue(8014);
            String strStringValue = pluginValueSet.stringValue(8015);
            C8651a.m40000a(MediationConstant.TAG, "Adn custom banner loader : callLoaderFail  code:" + iIntValue + " msg:" + strStringValue);
            callLoaderFail(iIntValue, strStringValue);
        } else if (i == 8107) {
            if (pluginValueSet != null) {
                dDoubleValue = pluginValueSet.doubleValue(8409);
                map = (Map) pluginValueSet.objectValue(8075, Map.class);
            } else {
                dDoubleValue = 0.0d;
                map = null;
            }
            C8651a.m40000a(MediationConstant.TAG, "Adn custom banner loader : callLoadSucceed price:" + dDoubleValue + " mextraMsg:" + map);
            callLoadSucceed(dDoubleValue, map);
        } else if (i == 1008) {
            C8651a.m40000a(MediationConstant.TAG, "Adn custom banner loader : callBannerAdShow");
            callBannerAdShow();
        } else if (i == 1009) {
            C8651a.m40000a(MediationConstant.TAG, "Adn custom banner loader : callBannerAdClick");
            callBannerAdClicked();
        } else if (i == 1014) {
            C8651a.m40000a(MediationConstant.TAG, "Adn custom banner loader : callBannerAdClosed");
            callBannerAdClosed();
        }
        return null;
    }
}
