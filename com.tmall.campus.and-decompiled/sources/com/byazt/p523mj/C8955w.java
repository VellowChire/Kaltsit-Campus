package com.byazt.p523mj;

import com.byazt.p291bw.C7303vf;
import com.byazt.p305cl.C7407vf;
import com.byazt.p431id.AbstractC8268vf;
import com.byazt.p467jr.AbstractC8562t;
import com.byazt.p467jr.C8561mj;
import com.byazt.p483kk.C8651a;
import com.byazt.p511lx.InterfaceC8867a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p723vn.InterfaceC10344vf;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.mj.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 120, 80})
public class C8955w extends AbstractC8949a {

    /* JADX INFO: renamed from: g */
    public AbstractC8562t f39780g;

    public C8955w(String str, InterfaceC8867a interfaceC8867a) {
        super(str, interfaceC8867a);
    }

    public void callLoadSucceed(double d, Map<String, Object> map) {
        if (!hasNotifySuccess()) {
            C8651a.m40003dt(MediationConstant.TAG, "自定义Adapter callLoadSuccess");
            C8561mj c8561mj = new C8561mj(this, ((AbstractC8949a) this).f39739t);
            this.f39780g = c8561mj;
            m41938vf(c8561mj, d, map);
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

    public void callInterstitialShow() {
        if (this.f39780g != null) {
            checkLoadSuccess(new AbstractC8268vf.vf() { // from class: com.byazt.mj.w.1
                @Override // com.byazt.p431id.AbstractC8268vf.vf
                /* JADX INFO: renamed from: vf */
                public void mo37711vf() {
                    C8955w.this.checkShow(new AbstractC8268vf.vf() { // from class: com.byazt.mj.w.1.1
                        @Override // com.byazt.p431id.AbstractC8268vf.vf
                        /* JADX INFO: renamed from: vf */
                        public void mo37711vf() {
                            InterfaceC10344vf interfaceC10344vf = (InterfaceC10344vf) C8955w.this.f39780g.getTTAdatperCallback();
                            if (interfaceC10344vf != null) {
                                interfaceC10344vf.mo31523vf();
                            }
                        }
                    });
                }
            });
        }
    }

    public void callInterstitialAdClick() {
        if (this.f39780g != null) {
            checkLoadSuccess(new AbstractC8268vf.vf() { // from class: com.byazt.mj.w.2
                @Override // com.byazt.p431id.AbstractC8268vf.vf
                /* JADX INFO: renamed from: vf */
                public void mo37711vf() {
                    C8955w.this.checkClick(new AbstractC8268vf.vf() { // from class: com.byazt.mj.w.2.1
                        @Override // com.byazt.p431id.AbstractC8268vf.vf
                        /* JADX INFO: renamed from: vf */
                        public void mo37711vf() {
                            InterfaceC10344vf interfaceC10344vf = (InterfaceC10344vf) C8955w.this.f39780g.getTTAdatperCallback();
                            if (interfaceC10344vf != null) {
                                interfaceC10344vf.mo31519a();
                            }
                        }
                    });
                }
            });
        }
    }

    public void callInterstitialClosed() {
        if (this.f39780g != null) {
            checkLoadSuccess(new AbstractC8268vf.vf() { // from class: com.byazt.mj.w.3
                @Override // com.byazt.p431id.AbstractC8268vf.vf
                /* JADX INFO: renamed from: vf */
                public void mo37711vf() {
                    InterfaceC10344vf interfaceC10344vf = (InterfaceC10344vf) C8955w.this.f39780g.getTTAdatperCallback();
                    if (interfaceC10344vf != null) {
                        interfaceC10344vf.mo31522t();
                    }
                }
            });
        }
    }

    public void callInterstitialAdOpened() {
        if (this.f39780g != null) {
            checkLoadSuccess(new AbstractC8268vf.vf() { // from class: com.byazt.mj.w.4
                @Override // com.byazt.p431id.AbstractC8268vf.vf
                /* JADX INFO: renamed from: vf */
                public void mo37711vf() {
                    InterfaceC10344vf interfaceC10344vf = (InterfaceC10344vf) C8955w.this.f39780g.getTTAdatperCallback();
                    if (interfaceC10344vf != null) {
                        interfaceC10344vf.mo31520dt();
                    }
                }
            });
        }
    }

    public void callInterstitialAdLeftApplication() {
        if (this.f39780g != null) {
            checkLoadSuccess(new AbstractC8268vf.vf() { // from class: com.byazt.mj.w.5
                @Override // com.byazt.p431id.AbstractC8268vf.vf
                /* JADX INFO: renamed from: vf */
                public void mo37711vf() {
                    InterfaceC10344vf interfaceC10344vf = (InterfaceC10344vf) C8955w.this.f39780g.getTTAdatperCallback();
                    if (interfaceC10344vf != null) {
                        interfaceC10344vf.mo31521i();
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
            C8651a.m40000a(MediationConstant.TAG, "Adn custom interstitial loader : callLoaderFail  code:" + iIntValue + " msg:" + strStringValue);
            callLoaderFail(iIntValue, strStringValue);
        } else if (i == 8107) {
            if (pluginValueSet != null) {
                dDoubleValue = pluginValueSet.doubleValue(8409);
                map = (Map) pluginValueSet.objectValue(8075, Map.class);
            } else {
                dDoubleValue = 0.0d;
                map = null;
            }
            C8651a.m40000a(MediationConstant.TAG, "Adn custom interstitial loader : callLoadSucceed price:" + dDoubleValue + " mextraMsg:" + map);
            callLoadSucceed(dDoubleValue, map);
        } else if (i == 1008) {
            C8651a.m40000a(MediationConstant.TAG, "Adn custom interstitial loader : callInterstitialShow");
            callInterstitialShow();
        } else if (i == 1009) {
            C8651a.m40000a(MediationConstant.TAG, "Adn custom interstitial loader : callInterstitialAdClick");
            callInterstitialAdClick();
        } else if (i == 1014) {
            C8651a.m40000a(MediationConstant.TAG, "Adn custom interstitial loader : callInterstitialClosed");
            callInterstitialClosed();
        } else if (i == 1015) {
            C8651a.m40000a(MediationConstant.TAG, "Adn custom interstitial loader : callInterstitialAdOpened");
            callInterstitialAdOpened();
        } else if (i == 1016) {
            C8651a.m40000a(MediationConstant.TAG, "Adn custom interstitial loader : callInterstitialAdLeftApplication");
            callInterstitialAdLeftApplication();
        }
        return null;
    }
}
