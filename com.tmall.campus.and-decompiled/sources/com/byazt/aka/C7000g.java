package com.byazt.aka;

import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import com.byazt.ive.C8452vf;
import com.byazt.p288bt.C7277vf;
import com.byazt.p288bt.InterfaceC7276t;
import com.byazt.p291bw.C7303vf;
import com.byazt.p310cs.C7418dt;
import com.byazt.p310cs.C7419t;
import com.byazt.p310cs.C7420vf;
import com.byazt.p315cx.C7450g;
import com.byazt.p315cx.C7454mj;
import com.byazt.p355er.C7691dt;
import com.byazt.p364fe.C7763dt;
import com.byazt.p420hs.C8157vf;
import com.byazt.p423hv.C8169t;
import com.byazt.p483kk.C8651a;
import com.byazt.p540nf.InterfaceC9133dt;
import com.byazt.p590po.C9508vf;
import com.byazt.p668sz.C10077vf;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p688tw.C10161fo;
import com.byazt.p688tw.C10165ju;
import com.byazt.p688tw.InterfaceC10170t;
import com.byazt.p786yd.AbstractC10882dt;
import com.byazt.p786yd.C10883i;
import com.byazt.p786yd.C10885vf;
import com.byazt.xjb.C10735vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.aka.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 524, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C7000g extends AbstractC10882dt {
    @Override // com.byazt.p786yd.AbstractC10882dt
    public void preload(Activity activity, List<C10883i> list, int i, int i2, Function<SparseArray<Object>, Object> function) {
        C10105a c10105aM30208vf;
        C8651a.m40000a("TMe", "mediationManager preload activity = " + activity + " list = " + list + " parallelNum = " + i + " requestIntervalS = " + i2 + " classLoader = " + function);
        if (list != null && list.size() != 0) {
            ArrayList arrayList = new ArrayList();
            for (C10883i c10883i : list) {
                if (c10883i != null && (c10105aM30208vf = C7277vf.m30208vf(c10883i.m53098vf(), c10883i.m53099vf(C10735vf.m52725a()), function)) != null) {
                    arrayList.add(new C10165ju(c10105aM30208vf, c10883i.m53097a()));
                }
            }
            if (arrayList.size() > 0) {
                C10161fo.m49535vf(activity, arrayList, i, i2);
                return;
            } else {
                C8651a.m40003dt("TMe", "参数错误");
                return;
            }
        }
        C8651a.m40003dt("TMe", "参数错误");
    }

    @Override // com.byazt.p786yd.AbstractC10882dt
    public void setPulisherDid(String str) {
        C8651a.m40000a("TMe", "mediationManager setPulisherDid configUserInfoForSegment = ".concat(String.valueOf(str)));
        C10161fo.m49544vf(str);
    }

    @Override // com.byazt.p786yd.AbstractC10882dt
    public void requestPermissionIfNecessary(Context context) {
        C8651a.m40000a("TMe", "mediationManager requestPermissionIfNecessary context = ".concat(String.valueOf(context)));
        C10161fo.m49536vf(context);
    }

    @Override // com.byazt.p786yd.AbstractC10882dt
    public void requestPermissionIfNecessary(Context context, int[] iArr) {
        C8651a.m40000a("TMe", "mediationManager requestPermissionIfNecessary context = " + context + " permissions = " + iArr);
        C10161fo.m49539vf(context, iArr);
    }

    @Override // com.byazt.p786yd.AbstractC10882dt
    public void setThemeStatus(int i) {
        C8651a.m40000a("TMe", "mediationManager setThemeStatus themeStatus = ".concat(String.valueOf(i)));
        C10161fo.m49534vf(i);
    }

    @Override // com.byazt.p786yd.AbstractC10882dt
    public int showOpenOrInstallAppDialog(final C7418dt c7418dt) {
        C8651a.m40000a("TMe", "mediationManager showOpenOrInstallAppDialog");
        return C10161fo.m49533vf(new InterfaceC10170t() { // from class: com.byazt.aka.g.1
            @Override // com.byazt.p688tw.InterfaceC10170t
            /* JADX INFO: renamed from: vf */
            public void mo26906vf(int i) {
                C7418dt c7418dt2 = c7418dt;
                if (c7418dt2 != null) {
                    c7418dt2.m31234vf(i);
                }
            }
        });
    }

    @Override // com.byazt.p786yd.AbstractC10882dt
    public void setUserInfoForSegment(C8169t c8169t) {
        C10161fo.m49542vf(C7004t.m26928vf(c8169t));
    }

    @Override // com.byazt.p786yd.AbstractC10882dt
    public void updatePrivacyConfig(C7763dt c7763dt) {
        C8651a.m40000a("TMe", "mediationManager updatePrivacyConfig customController = ".concat(String.valueOf(c7763dt)));
        C10161fo.m49540vf(c7763dt);
    }

    @Override // com.byazt.p786yd.AbstractC10882dt
    public void updateLocalExtra(Map<String, Object> map) {
        C8651a.m40000a("TMe", "mediationManager updateLocalExtra map = ".concat(String.valueOf(map)) == null ? "null" : map.toString());
        C8157vf.m36867l().m36872a(map);
    }

    @Override // com.byazt.p786yd.AbstractC10882dt
    public void loadNativeToken(Context context, C10885vf c10885vf, final C7419t c7419t, Function<SparseArray<Object>, Object> function) {
        if (context == null || c10885vf == null) {
            C8651a.m40003dt("TMe", "参数错误");
            return;
        }
        C8651a.m40000a("TMe", "mediationManager loadNativeToken context = " + context + " adSlot = " + c10885vf + " pluginIMediationNativeAdTokenCallback = " + c7419t + " classLoader = " + function);
        c10885vf.m34117vf(C10735vf.m52725a());
        C10105a c10105aM30208vf = C7277vf.m30208vf(5, c10885vf, function);
        if (c10105aM30208vf != null) {
            final C7450g c7450g = new C7450g(context);
            c7450g.m31467vf(c10105aM30208vf, new InterfaceC7276t() { // from class: com.byazt.aka.g.2
                @Override // com.byazt.p288bt.InterfaceC7276t
                /* JADX INFO: renamed from: vf */
                public void mo26908vf(String str) {
                    C7419t c7419t2 = c7419t;
                    if (c7419t2 != null) {
                        c7419t2.m31236vf(str, new C8452vf(c7450g));
                    }
                }

                @Override // com.byazt.p288bt.InterfaceC7276t
                /* JADX INFO: renamed from: vf */
                public void mo26907vf(C7303vf c7303vf) {
                    C7419t c7419t2;
                    if (c7303vf == null || (c7419t2 = c7419t) == null) {
                        return;
                    }
                    c7419t2.m31235vf(c7303vf.f30746vf, c7303vf.f30742a);
                }
            });
        }
    }

    @Override // com.byazt.p786yd.AbstractC10882dt
    public void loadDrawToken(Context context, C10885vf c10885vf, final C7420vf c7420vf, Function<SparseArray<Object>, Object> function) {
        if (context == null || c10885vf == null) {
            C8651a.m40003dt("TMe", "参数错误");
            return;
        }
        C8651a.m40000a("TMe", "mediationManager loadDrawToken context = " + context + " adSlot = " + c10885vf + " pluginIMediationDrawAdTokenCallback = " + c7420vf + " classLoader = " + function);
        c10885vf.m34117vf(C10735vf.m52725a());
        C10105a c10105aM30208vf = C7277vf.m30208vf(9, c10885vf, function);
        if (c10105aM30208vf != null) {
            final C7454mj c7454mj = new C7454mj(context);
            c7454mj.m31544vf(c10105aM30208vf, new InterfaceC7276t() { // from class: com.byazt.aka.g.3
                @Override // com.byazt.p288bt.InterfaceC7276t
                /* JADX INFO: renamed from: vf */
                public void mo26908vf(String str) {
                    C7420vf c7420vf2 = c7420vf;
                    if (c7420vf2 != null) {
                        c7420vf2.m31238vf(str, new C7691dt(c7454mj));
                    }
                }

                @Override // com.byazt.p288bt.InterfaceC7276t
                /* JADX INFO: renamed from: vf */
                public void mo26907vf(C7303vf c7303vf) {
                    C7420vf c7420vf2;
                    if (c7303vf == null || (c7420vf2 = c7420vf) == null) {
                        return;
                    }
                    c7420vf2.m31237vf(c7303vf.f30746vf, c7303vf.f30742a);
                }
            });
        }
    }

    @Override // com.byazt.p786yd.AbstractC10882dt
    public Map<String, Object> getMediationExtraInfo() {
        C8651a.m40000a("TMe", "getMediationExtraInfo");
        return C10161fo.m49528ju();
    }

    @Override // com.byazt.p786yd.AbstractC10882dt
    public Object mtool(int i, PluginValueSet pluginValueSet) {
        String networkSdkVersion;
        String adapterVersion;
        if (i == 8259) {
            return getMediationExtraInfo();
        }
        if (i == 1001) {
            return Boolean.valueOf(C10161fo.m49546vf());
        }
        if (i == 1002) {
            return Boolean.valueOf(C10161fo.m49547vf(pluginValueSet.stringValue(1001), pluginValueSet.stringValue(1002)));
        }
        if (i == 1003) {
            return Boolean.valueOf(C10161fo.m49521a(pluginValueSet.stringValue(1001), pluginValueSet.stringValue(1003)));
        }
        if (i == 1004) {
            return C10161fo.m49522dt();
        }
        if (i == 1005) {
            return C10161fo.m49524fo();
        }
        if (i == 1006) {
            return C10161fo.m49525g();
        }
        if (i == 1007) {
            return C10161fo.m49551z();
        }
        if (i == 1008) {
            C10161fo.m49519a(2);
        } else if (i == 1009) {
            C10161fo.m49529l();
        } else {
            if (i == 1010) {
                return Boolean.valueOf(C10161fo.m49523dt(pluginValueSet.stringValue(1001)));
            }
            if (i == 1011) {
                String strStringValue = pluginValueSet.stringValue(1001);
                C9508vf c9508vfM49526i = C10161fo.m49526i(strStringValue);
                InterfaceC9133dt interfaceC9133dtM49548w = C10161fo.m49548w(strStringValue);
                if (c9508vfM49526i != null) {
                    networkSdkVersion = c9508vfM49526i.getNetworkSdkVersion();
                    adapterVersion = c9508vfM49526i.getAdapterSdkVersion();
                } else if (interfaceC9133dtM49548w == null) {
                    networkSdkVersion = "";
                    adapterVersion = "";
                } else {
                    String networkSdkVersion2 = interfaceC9133dtM49548w.getNetworkSdkVersion();
                    adapterVersion = interfaceC9133dtM49548w.getAdapterVersion();
                    networkSdkVersion = networkSdkVersion2;
                }
                HashMap map = new HashMap(2);
                map.put("networdSdkVersion", networkSdkVersion);
                map.put("adapterSdkVersion", adapterVersion);
                return map;
            }
            if (i == 2001) {
                if (pluginValueSet == null) {
                    return null;
                }
                C10077vf.init((Function) pluginValueSet.objectValue(2002, Function.class));
                return C10077vf.getInstance();
            }
            if (i == 1012) {
                return Boolean.valueOf(C8157vf.m36867l().m36875cp().mo49556t());
            }
        }
        return null;
    }
}
