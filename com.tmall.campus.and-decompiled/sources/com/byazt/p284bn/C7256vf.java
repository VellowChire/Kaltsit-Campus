package com.byazt.p284bn;

import android.content.Context;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.byazt.aka.C6997a;
import com.byazt.p364fe.C7762a;
import com.byazt.p420hs.C8157vf;
import com.byazt.p483kk.C8656w;
import com.byazt.p540nf.C9136vf;
import com.byazt.p540nf.InterfaceC9133dt;
import com.byazt.p540nf.InterfaceC9135t;
import com.byazt.p575oy.C9390c;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p688tw.C10163h;
import com.byazt.p688tw.InterfaceC10170t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.bn.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1231, 16})
public class C7256vf implements InterfaceC9133dt {
    @Override // com.byazt.p540nf.InterfaceC9133dt
    public void checkVersion() {
    }

    @Override // com.byazt.p540nf.InterfaceC9133dt
    public void clearInitStatus() {
    }

    @Override // com.byazt.p540nf.InterfaceC9133dt
    public Map<String, Object> getBiddingTokenMap(Context context, Map<String, Object> map) {
        return null;
    }

    @Override // com.byazt.p540nf.InterfaceC9133dt
    public long initDuration() {
        return 0L;
    }

    @Override // com.byazt.p540nf.InterfaceC9133dt
    public int initStatus() {
        return 0;
    }

    @Override // com.byazt.p540nf.InterfaceC9133dt
    public int showOpenOrInstallAppDialog(InterfaceC10170t interfaceC10170t) {
        return 0;
    }

    @Override // com.byazt.p540nf.InterfaceC9133dt
    public String getAdapterVersion() {
        return getNetworkSdkVersion() + ".0";
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006c  */
    @Override // com.byazt.p540nf.InterfaceC9133dt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String getBiddingToken(Context context, Map<String, Object> map) {
        if (!C6997a.m26887i()) {
            return "";
        }
        if (map != null) {
            Object obj = map.get(C9136vf.f40530vf);
            Object obj2 = map.get(C9136vf.f40527dt);
            String str = obj2 instanceof String ? (String) obj2 : null;
            Object obj3 = map.get(C9136vf.f40531w);
            String str2 = obj3 instanceof String ? (String) obj3 : null;
            Object obj4 = map.get(C9136vf.f40529t);
            int iIntValue = obj4 instanceof Integer ? ((Integer) obj4).intValue() : 0;
            if (obj instanceof C10105a) {
                C10105a c10105a = (C10105a) obj;
                int iMo49221tn = c10105a.mo49221tn();
                if (iMo49221tn == 10) {
                    if (iIntValue == 1) {
                        iMo49221tn = 2;
                    } else if (iIntValue == 2) {
                        iMo49221tn = 8;
                    }
                } else if (iMo49221tn == 1) {
                    if (iIntValue == 3) {
                        iMo49221tn = 1;
                    } else if (iIntValue == 4) {
                        iMo49221tn = 5;
                    }
                } else if (iMo49221tn == 7) {
                    if (iIntValue == 6) {
                        iMo49221tn = 7;
                    } else if (iIntValue == 7 || iIntValue == 8) {
                    }
                } else if (iMo49221tn == 5) {
                    if (iIntValue != 4) {
                        if (iIntValue == 5) {
                            iMo49221tn = 9;
                        } else if (iIntValue == 3) {
                        }
                    }
                }
                C7762a.vf vfVarM30005vf = C7253a.m30005vf(c10105a, c10105a.mo49178c(), str, str2, null, true);
                vfVarM30005vf.m34129mj(iMo49221tn).m34122dt(c10105a.mo49190gn()).m34143w(c10105a.mo49202mg()).m34128i(c10105a.mo49236yz());
                Integer num = (Integer) map.get(C9136vf.f40526a);
                int iIntValue2 = num == null ? 0 : num.intValue();
                if (iMo49221tn == 3 || iMo49221tn == 7 || iMo49221tn == 8) {
                    if (c10105a.mo49197ju() <= 0.0f || c10105a.mo49191h() <= 0.0f) {
                        vfVarM30005vf.m34134vf(C8656w.m40044vf(context, 1080.0f)).m34118a(C8656w.m40044vf(context, 1920.0f));
                    } else {
                        vfVarM30005vf.m34134vf(c10105a.mo49197ju()).m34118a(c10105a.mo49191h());
                    }
                    if (c10105a.mo49179cp() <= 0 || c10105a.mo49210p() <= 0) {
                        vfVarM30005vf.m34135vf(1080).m34119a(1920);
                    } else {
                        vfVarM30005vf.m34135vf(c10105a.mo49179cp()).m34119a(c10105a.mo49210p());
                    }
                } else if (iMo49221tn == 1 || iMo49221tn == 2) {
                    if (c10105a.mo49197ju() > 0.0f && c10105a.mo49191h() <= 0.0f) {
                        vfVarM30005vf.m34134vf(c10105a.mo49197ju()).m34118a(0.0f);
                    } else if (c10105a.mo49197ju() > 0.0f && c10105a.mo49191h() > 0.0f) {
                        vfVarM30005vf.m34134vf(c10105a.mo49197ju()).m34118a(c10105a.mo49191h());
                    } else {
                        vfVarM30005vf.m34134vf(C8656w.m40044vf(context, 1080.0f)).m34118a(C8656w.m40044vf(context, 600.0f));
                    }
                    if (c10105a.mo49179cp() <= 0 || c10105a.mo49210p() <= 0) {
                        vfVarM30005vf.m34135vf(640).m34119a(MediaPlayer.MEDIA_PLAYER_OPTION_NEED_CHECK_DROP_AUDIO);
                    } else {
                        vfVarM30005vf.m34135vf(c10105a.mo49179cp()).m34119a(c10105a.mo49210p());
                    }
                } else if (iMo49221tn == 5 || iMo49221tn == 9) {
                    vfVarM30005vf.m34131t(c10105a.mo49184e());
                    if (c10105a.mo49197ju() > 0.0f && c10105a.mo49191h() <= 0.0f) {
                        vfVarM30005vf.m34134vf(c10105a.mo49197ju()).m34118a(0.0f);
                    } else if (c10105a.mo49197ju() > 0.0f && c10105a.mo49191h() > 0.0f) {
                        vfVarM30005vf.m34134vf(c10105a.mo49197ju()).m34118a(c10105a.mo49191h());
                    } else {
                        vfVarM30005vf.m34134vf(C8656w.m40044vf(context, 1080.0f)).m34118a(C8656w.m40044vf(context, 750.0f));
                    }
                    if (c10105a.mo49210p() <= 0 || c10105a.mo49179cp() <= 0) {
                        vfVarM30005vf.m34135vf(640).m34119a(MediaPlayer.MEDIA_PLAYER_OPTION_NEED_CHECK_DROP_AUDIO);
                    } else {
                        vfVarM30005vf.m34135vf(c10105a.mo49179cp()).m34119a(c10105a.mo49210p());
                    }
                } else {
                    vfVarM30005vf.m34135vf(MediaPlayer.MEDIA_PLAYER_OPTION_NEED_CHECK_DROP_AUDIO).m34119a(640);
                    vfVarM30005vf.m34134vf(340.0f).m34118a(640.0f);
                }
                if (iIntValue2 != 0 && iIntValue2 == 1 && iMo49221tn == 5) {
                    vfVarM30005vf.m34127i(iMo49221tn);
                }
                if (iMo49221tn == 1 || iMo49221tn == 2) {
                    vfVarM30005vf.m34127i(iMo49221tn);
                }
                return C9390c.m44358vf().mo44454vf(vfVarM30005vf.m34141vf(), false, -1);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    private void m30069vf() {
        m30068a();
    }

    @Override // com.byazt.p540nf.InterfaceC9133dt
    public String getNetworkSdkVersion() {
        return C6997a.m26888t();
    }

    @Override // com.byazt.p540nf.InterfaceC9133dt
    public String getNetworkSdkPluginVersion() {
        return C6997a.m26886dt();
    }

    /* JADX INFO: renamed from: a */
    private void m30068a() {
        C7253a.m29998a(C7253a.m30007vf(C7253a.m30006vf(), "personal_ads_type", C8157vf.m36867l().m36869a().m30045mj() ? "0" : "1"));
    }

    @Override // com.byazt.p540nf.InterfaceC9133dt
    public void setThemeStatus(Map<String, Object> map) {
        if (map == null) {
            return;
        }
        Object obj = map.get(C9136vf.f40528i);
        int iIntValue = obj instanceof Integer ? ((Integer) obj).intValue() : 0;
        if (iIntValue == 0 || iIntValue == 1) {
            C6997a.m26890vf(iIntValue);
        }
    }

    @Override // com.byazt.p540nf.InterfaceC9133dt
    public void setPrivacyConfig(C10163h c10163h, SparseArray<Object> sparseArray) {
        C8157vf.m36867l().m36869a().m30023a(sparseArray);
        m30069vf();
    }

    @Override // com.byazt.p540nf.InterfaceC9132a
    public void initAdn(@NonNull Context context, @NonNull Map<String, Object> map, @NonNull InterfaceC9135t interfaceC9135t) {
        m30068a();
        interfaceC9135t.mo35061vf();
    }
}
