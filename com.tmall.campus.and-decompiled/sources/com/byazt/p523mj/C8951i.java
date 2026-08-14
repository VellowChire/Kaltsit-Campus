package com.byazt.p523mj;

import com.byazt.p291bw.C7303vf;
import com.byazt.p305cl.C7407vf;
import com.byazt.p431id.AbstractC8268vf;
import com.byazt.p438ik.InterfaceC8368vf;
import com.byazt.p467jr.AbstractC8562t;
import com.byazt.p467jr.C8564w;
import com.byazt.p483kk.C8651a;
import com.byazt.p511lx.InterfaceC8867a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p776xs.InterfaceC10828vf;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.mj.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 120, 73})
public class C8951i extends AbstractC8949a {

    /* JADX INFO: renamed from: g */
    public volatile AbstractC8562t f39743g;

    public C8951i(String str, InterfaceC8867a interfaceC8867a) {
        super(str, interfaceC8867a);
    }

    public void callLoadSucceed(double d, Map<String, Object> map) {
        if (!hasNotifySuccess()) {
            C8651a.m40003dt(MediationConstant.TAG, "自定义Adapter callLoadSuccess");
            if (this.f39743g == null) {
                this.f39743g = new C8564w(this, ((AbstractC8949a) this).f39739t);
            }
            m41938vf(this.f39743g, d, map);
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

    public void callAdVideoCache() {
        if (this.f39743g == null) {
            this.f39743g = new C8564w(this, ((AbstractC8949a) this).f39739t);
        }
        notifyVideoCache(this.f39743g, (C7303vf) null);
    }

    public void callFullVideoAdShow() {
        if (this.f39743g != null) {
            checkLoadSuccess(new AbstractC8268vf.vf() { // from class: com.byazt.mj.i.1
                @Override // com.byazt.p431id.AbstractC8268vf.vf
                /* JADX INFO: renamed from: vf */
                public void mo37711vf() {
                    C8951i.this.checkShow(new AbstractC8268vf.vf() { // from class: com.byazt.mj.i.1.1
                        @Override // com.byazt.p431id.AbstractC8268vf.vf
                        /* JADX INFO: renamed from: vf */
                        public void mo37711vf() {
                            InterfaceC10828vf interfaceC10828vf = (InterfaceC10828vf) C8951i.this.f39743g.getTTAdatperCallback();
                            if (interfaceC10828vf != null) {
                                interfaceC10828vf.mo31534vf();
                            }
                        }
                    });
                }
            });
        }
    }

    public void callFullVideoAdClick() {
        if (this.f39743g != null) {
            checkLoadSuccess(new AbstractC8268vf.vf() { // from class: com.byazt.mj.i.2
                @Override // com.byazt.p431id.AbstractC8268vf.vf
                /* JADX INFO: renamed from: vf */
                public void mo37711vf() {
                    C8951i.this.checkClick(new AbstractC8268vf.vf() { // from class: com.byazt.mj.i.2.1
                        @Override // com.byazt.p431id.AbstractC8268vf.vf
                        /* JADX INFO: renamed from: vf */
                        public void mo37711vf() {
                            InterfaceC10828vf interfaceC10828vf = (InterfaceC10828vf) C8951i.this.f39743g.getTTAdatperCallback();
                            if (interfaceC10828vf != null) {
                                interfaceC10828vf.mo31530g_();
                            }
                        }
                    });
                }
            });
        }
    }

    public void callFullVideoAdClosed() {
        if (this.f39743g != null) {
            checkLoadSuccess(new AbstractC8268vf.vf() { // from class: com.byazt.mj.i.3
                @Override // com.byazt.p431id.AbstractC8268vf.vf
                /* JADX INFO: renamed from: vf */
                public void mo37711vf() {
                    InterfaceC10828vf interfaceC10828vf = (InterfaceC10828vf) C8951i.this.f39743g.getTTAdatperCallback();
                    if (interfaceC10828vf != null) {
                        interfaceC10828vf.mo31531h_();
                    }
                }
            });
        }
    }

    public void callFullVideoComplete() {
        if (this.f39743g != null) {
            checkLoadSuccess(new AbstractC8268vf.vf() { // from class: com.byazt.mj.i.4
                @Override // com.byazt.p431id.AbstractC8268vf.vf
                /* JADX INFO: renamed from: vf */
                public void mo37711vf() {
                    InterfaceC10828vf interfaceC10828vf = (InterfaceC10828vf) C8951i.this.f39743g.getTTAdatperCallback();
                    if (interfaceC10828vf != null) {
                        interfaceC10828vf.mo31529dt();
                    }
                }
            });
        }
    }

    public void callFullVideoError() {
        if (this.f39743g != null) {
            checkLoadSuccess(new AbstractC8268vf.vf() { // from class: com.byazt.mj.i.5
                @Override // com.byazt.p431id.AbstractC8268vf.vf
                /* JADX INFO: renamed from: vf */
                public void mo37711vf() {
                    InterfaceC10828vf interfaceC10828vf = (InterfaceC10828vf) C8951i.this.f39743g.getTTAdatperCallback();
                    if (interfaceC10828vf != null) {
                        interfaceC10828vf.mo31532i();
                    }
                }
            });
        }
    }

    public void callFullVideoSkippedVideo() {
        if (this.f39743g != null) {
            checkLoadSuccess(new AbstractC8268vf.vf() { // from class: com.byazt.mj.i.6
                @Override // com.byazt.p431id.AbstractC8268vf.vf
                /* JADX INFO: renamed from: vf */
                public void mo37711vf() {
                    InterfaceC10828vf interfaceC10828vf = (InterfaceC10828vf) C8951i.this.f39743g.getTTAdatperCallback();
                    if (interfaceC10828vf != null) {
                        interfaceC10828vf.mo31537w();
                    }
                }
            });
        }
    }

    public void callFullVideoRewardVerify(final InterfaceC8368vf interfaceC8368vf) {
        if (interfaceC8368vf == null || this.f39743g == null) {
            return;
        }
        checkLoadSuccess(new AbstractC8268vf.vf() { // from class: com.byazt.mj.i.7
            @Override // com.byazt.p431id.AbstractC8268vf.vf
            /* JADX INFO: renamed from: vf */
            public void mo37711vf() {
                InterfaceC10828vf interfaceC10828vf = (InterfaceC10828vf) C8951i.this.f39743g.getTTAdatperCallback();
                if (interfaceC10828vf != null) {
                    interfaceC10828vf.mo31536vf(interfaceC8368vf);
                }
            }
        });
    }

    @Override // com.byazt.p523mj.AbstractC8949a
    public <T> T callManager(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        double dDoubleValue;
        Map<String, Object> map;
        if (i == 8123) {
            int iIntValue = pluginValueSet.intValue(8014);
            String strStringValue = pluginValueSet.stringValue(8015);
            C8651a.m40000a(MediationConstant.TAG, "Adn custom full loader : callLoaderFail  code:" + iIntValue + " msg:" + strStringValue);
            callLoaderFail(iIntValue, strStringValue);
        } else if (i == 8107) {
            if (pluginValueSet != null) {
                dDoubleValue = pluginValueSet.doubleValue(8409);
                map = (Map) pluginValueSet.objectValue(8075, Map.class);
            } else {
                dDoubleValue = 0.0d;
                map = null;
            }
            C8651a.m40000a(MediationConstant.TAG, "Adn custom full loader : callLoadSucceed price:" + dDoubleValue + " mextraMsg:" + map);
            callLoadSucceed(dDoubleValue, map);
        } else if (i == 8112) {
            C8651a.m40000a(MediationConstant.TAG, "Adn custom full loader : callAdVideoCache");
            callAdVideoCache();
        } else if (i == 1008) {
            C8651a.m40000a(MediationConstant.TAG, "Adn custom full loader : callFullVideoAdShow");
            callFullVideoAdShow();
        } else if (i == 1009) {
            C8651a.m40000a(MediationConstant.TAG, "Adn custom full loader : callFullVideoAdClick");
            callFullVideoAdClick();
        } else if (i == 1014) {
            C8651a.m40000a(MediationConstant.TAG, "Adn custom full loader : callFullVideoAdClosed");
            callFullVideoAdClosed();
        } else if (i == 1026) {
            C8651a.m40000a(MediationConstant.TAG, "Adn custom full loader : callFullVideoComplete");
            callFullVideoComplete();
        } else if (i == 1021) {
            C8651a.m40000a(MediationConstant.TAG, "Adn custom full loader : callFullVideoError");
            callFullVideoError();
        } else if (i == 1037) {
            C8651a.m40000a(MediationConstant.TAG, "Adn custom full loader : callFullVideoSkippedVideo");
            callFullVideoSkippedVideo();
        } else if (i == 1018 && pluginValueSet != null) {
            final boolean zBooleanValue = pluginValueSet.booleanValue(8017);
            final float fFloatValue = pluginValueSet.floatValue(8018);
            final String strStringValue2 = pluginValueSet.stringValue(8019);
            final Map map2 = (Map) pluginValueSet.objectValue(8075, Map.class);
            C8651a.m40000a(MediationConstant.TAG, "Adn custom full loader : callFullVideoRewardVerify rewardVerify:" + zBooleanValue + " amount:" + fFloatValue + " name:" + strStringValue2 + " map:" + map2);
            callFullVideoRewardVerify(new InterfaceC8368vf() { // from class: com.byazt.mj.i.8
                @Override // com.byazt.p438ik.InterfaceC8368vf
                /* JADX INFO: renamed from: vf */
                public boolean mo31518vf() {
                    return zBooleanValue;
                }

                @Override // com.byazt.p438ik.InterfaceC8368vf
                /* JADX INFO: renamed from: a */
                public float mo31515a() {
                    return fFloatValue;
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
            });
        }
        return null;
    }
}
