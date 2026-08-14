package com.byazt.p685tt;

import android.app.Activity;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.byazt.p284bn.C7253a;
import com.byazt.p288bt.InterfaceC7273a;
import com.byazt.p291bw.C7303vf;
import com.byazt.p315cx.C7453l;
import com.byazt.p438ik.InterfaceC8368vf;
import com.byazt.p507lq.InterfaceC8849vf;
import com.byazt.p627rh.AbstractC9762w;
import com.byazt.p649se.AbstractC9903lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p746wm.C10473a;
import com.byazt.p746wm.C10474vf;
import com.byazt.xzp.C10868dt;
import com.byazt.xzp.C10870vf;
import com.byazt.zjs.C11074a;
import com.byazt.zjs.C11075t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: renamed from: com.byazt.tt.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_AVPH_STREAM_INFO, 16})
public class C10154vf extends AbstractC9903lg {

    /* JADX INFO: renamed from: a */
    public C10474vf f45895a;

    /* JADX INFO: renamed from: vf */
    public C7453l f45896vf;

    @Override // com.byazt.p649se.AbstractC9903lg
    public long getExpirationTimestamp() {
        return LongCompanionObject.MAX_VALUE;
    }

    @Override // com.byazt.p649se.AbstractC9903lg
    public int getRewardVideoAdType() {
        return 0;
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void loss(Double d, String str, String str2) {
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void setPrice(Double d) {
    }

    @Override // com.byazt.p649se.AbstractC9903lg
    public void setRewardPlayAgainController(C10473a c10473a) {
    }

    @Override // com.byazt.p649se.AbstractC9903lg
    public void setRewardPlayAgainInteractionListener(C10474vf c10474vf) {
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void win(Double d) {
    }

    public C10154vf(C7453l c7453l) {
        this.f45896vf = c7453l;
        m49497vf();
    }

    /* JADX INFO: renamed from: vf */
    private void m49497vf() {
        C7453l c7453l = this.f45896vf;
        if (c7453l == null) {
            return;
        }
        c7453l.m31512vf(new InterfaceC8849vf() { // from class: com.byazt.tt.vf.1
            @Override // com.byazt.p507lq.InterfaceC8849vf
            /* JADX INFO: renamed from: vf */
            public void mo31510vf(C7303vf c7303vf) {
            }

            @Override // com.byazt.p507lq.InterfaceC8849vf
            /* JADX INFO: renamed from: vf */
            public void mo31507vf() {
                if (C10154vf.this.f45895a != null) {
                    C10154vf.this.f45895a.mo32172vf(null);
                }
            }

            @Override // com.byazt.p507lq.InterfaceC8849vf
            /* JADX INFO: renamed from: i_ */
            public void mo31505i_() {
                if (C10154vf.this.f45895a != null) {
                    C10154vf.this.f45895a.mo32171vf();
                }
            }

            @Override // com.byazt.p507lq.InterfaceC8849vf
            /* JADX INFO: renamed from: j_ */
            public void mo31506j_() {
                if (C10154vf.this.f45895a != null) {
                    C10154vf.this.f45895a.mo32167a();
                }
            }

            @Override // com.byazt.p507lq.InterfaceC8849vf
            /* JADX INFO: renamed from: dt */
            public void mo31503dt() {
                if (C10154vf.this.f45895a != null) {
                    C10154vf.this.f45895a.mo32170t();
                }
            }

            @Override // com.byazt.p507lq.InterfaceC8849vf
            /* JADX INFO: renamed from: i */
            public void mo31504i() {
                if (C10154vf.this.f45895a != null) {
                    C10154vf.this.f45895a.mo32168dt();
                }
            }

            @Override // com.byazt.p507lq.InterfaceC8849vf
            /* JADX INFO: renamed from: vf */
            public void mo31511vf(InterfaceC8368vf interfaceC8368vf) {
                C10154vf c10154vf = C10154vf.this;
                c10154vf.m49498vf(interfaceC8368vf, c10154vf.f45895a, "CSJMRewardAd normal");
            }

            @Override // com.byazt.p507lq.InterfaceC8849vf
            /* JADX INFO: renamed from: w */
            public void mo31514w() {
                if (C10154vf.this.f45895a != null) {
                    C10154vf.this.f45895a.mo32169i();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m49498vf(InterfaceC8368vf interfaceC8368vf, C10474vf c10474vf, String str) {
        Bundle bundle;
        String str2;
        C10868dt.m53033vf(interfaceC8368vf, str);
        if (c10474vf == null || interfaceC8368vf == null) {
            return;
        }
        boolean zMo31518vf = interfaceC8368vf.mo31518vf();
        float fMo31515a = interfaceC8368vf.mo31515a();
        String strMo31517t = interfaceC8368vf.mo31517t();
        Map<String, Object> mapMo31516dt = interfaceC8368vf.mo31516dt();
        if (mapMo31516dt == null) {
            mapMo31516dt = new HashMap<>();
        }
        Object obj = mapMo31516dt.get(MediationConstant.KEY_REWARD_TYPE);
        int iIntValue = 0;
        int iIntValue2 = obj instanceof Integer ? ((Integer) obj).intValue() : 0;
        Object obj2 = mapMo31516dt.get(MediationConstant.KEY_EXTRA_INFO);
        if (obj2 instanceof Bundle) {
            bundle = (Bundle) obj2;
        } else {
            bundle = new Bundle();
        }
        bundle.putString("reward_extra_key_reward_name", strMo31517t);
        bundle.putFloat("reward_extra_key_reward_amount", fMo31515a);
        Object obj3 = mapMo31516dt.get(MediationConstant.KEY_IS_GROMORE_SERVER_SIDE_VERIFY);
        if (obj3 instanceof Boolean) {
            bundle.putBoolean(MediationConstant.KEY_IS_GROMORE_SERVER_SIDE_VERIFY, ((Boolean) obj3).booleanValue());
        }
        Object obj4 = mapMo31516dt.get("transId");
        if (obj4 instanceof String) {
            bundle.putString("transId", (String) obj4);
        }
        Object obj5 = mapMo31516dt.get("reason");
        if (obj5 instanceof Integer) {
            bundle.putInt("reason", ((Integer) obj5).intValue());
        }
        Object obj6 = mapMo31516dt.get("gromoreExtra");
        if (obj6 instanceof String) {
            bundle.putString("gromoreExtra", (String) obj6);
        }
        Object obj7 = mapMo31516dt.get("errorCode");
        if (obj7 instanceof Integer) {
            Integer num = (Integer) obj7;
            iIntValue = num.intValue();
            bundle.putInt("errorCode", num.intValue());
        }
        Object obj8 = mapMo31516dt.get(MediationConstant.KEY_ERROR_MSG);
        if (obj8 instanceof String) {
            String str3 = (String) obj8;
            bundle.putString(MediationConstant.KEY_ERROR_MSG, str3);
            str2 = str3;
        } else {
            str2 = "";
        }
        Object obj9 = mapMo31516dt.get(MediationConstant.KEY_ADN_NAME);
        if (obj9 instanceof String) {
            bundle.putString(MediationConstant.KEY_ADN_NAME, (String) obj9);
        }
        Object obj10 = mapMo31516dt.get("ecpm");
        if (obj10 instanceof String) {
            bundle.putString("ecpm", (String) obj10);
        }
        Object obj11 = mapMo31516dt.get("reward_type");
        if (obj11 instanceof Integer) {
            bundle.putInt("reward_type", ((Integer) obj11).intValue());
        }
        c10474vf.mo32173vf(zMo31518vf, iIntValue2, bundle);
        if (C7253a.m30012vf("6.4.0.0")) {
            c10474vf.mo32174vf(zMo31518vf, (int) fMo31515a, strMo31517t != null ? strMo31517t : "", iIntValue, str2);
        }
    }

    @Override // com.byazt.p649se.AbstractC9903lg
    public void setRewardAdInteractionListener(C10474vf c10474vf) {
        this.f45895a = c10474vf;
    }

    @Override // com.byazt.p649se.AbstractC9903lg
    public void setDownloadListener(final C11075t c11075t) {
        C7453l c7453l = this.f45896vf;
        if (c7453l != null) {
            c7453l.m31406vf(new InterfaceC7273a() { // from class: com.byazt.tt.vf.2
                @Override // com.byazt.p288bt.InterfaceC7273a
                /* JADX INFO: renamed from: a */
                public void mo27521a() {
                }

                @Override // com.byazt.p288bt.InterfaceC7273a
                /* JADX INFO: renamed from: vf */
                public void mo27523vf() {
                    C11075t c11075t2 = c11075t;
                    if (c11075t2 != null) {
                        c11075t2.mo39213vf();
                    }
                }

                @Override // com.byazt.p288bt.InterfaceC7273a
                /* JADX INFO: renamed from: vf */
                public void mo27524vf(long j, long j2, int i, int i2, @Nullable String str, @Nullable String str2) {
                    C11075t c11075t2 = c11075t;
                    if (c11075t2 != null) {
                        c11075t2.mo39214vf(j, j2, str, str2);
                    }
                }

                @Override // com.byazt.p288bt.InterfaceC7273a
                /* JADX INFO: renamed from: vf */
                public void mo27525vf(long j, long j2, @Nullable String str, @Nullable String str2) {
                    C11075t c11075t2 = c11075t;
                    if (c11075t2 != null) {
                        c11075t2.mo39211a(j, j2, str, str2);
                    }
                }

                @Override // com.byazt.p288bt.InterfaceC7273a
                /* JADX INFO: renamed from: a */
                public void mo27522a(long j, long j2, @Nullable String str, @Nullable String str2) {
                    C11075t c11075t2 = c11075t;
                    if (c11075t2 != null) {
                        c11075t2.mo39212t(j, j2, str, str2);
                    }
                }

                @Override // com.byazt.p288bt.InterfaceC7273a
                /* JADX INFO: renamed from: vf */
                public void mo27526vf(long j, @Nullable String str, @Nullable String str2) {
                    C11075t c11075t2 = c11075t;
                    if (c11075t2 != null) {
                        c11075t2.mo39215vf(j, str, str2);
                    }
                }

                @Override // com.byazt.p288bt.InterfaceC7273a
                /* JADX INFO: renamed from: vf */
                public void mo27527vf(@Nullable String str, @Nullable String str2) {
                    C11075t c11075t2 = c11075t;
                    if (c11075t2 != null) {
                        c11075t2.mo39216vf(str, str2);
                    }
                }
            });
        }
    }

    @Override // com.byazt.p649se.AbstractC9903lg
    public void showRewardVideoAd(Activity activity) {
        C7453l c7453l = this.f45896vf;
        if (c7453l != null) {
            c7453l.m31508vf(activity);
        }
    }

    @Override // com.byazt.p649se.AbstractC9903lg
    public void showRewardVideoAd(Activity activity, Object obj, String str) {
        C7453l c7453l = this.f45896vf;
        if (c7453l != null) {
            c7453l.m31509vf(activity, obj, str);
        }
    }

    @Override // com.byazt.p649se.AbstractC9903lg
    public int getInteractionType() {
        C7453l c7453l = this.f45896vf;
        if (c7453l != null) {
            return c7453l.m31403qa();
        }
        return -1;
    }

    @Override // com.byazt.p649se.AbstractC9903lg
    public Map<String, Object> getMediaExtraInfo() {
        C7453l c7453l = this.f45896vf;
        if (c7453l != null) {
            return c7453l.m31393cz();
        }
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9903lg
    public AbstractC9762w getMediationManager() {
        return new C10870vf(new C10152a(this.f45896vf));
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void setAdInteractionListener(C11074a c11074a) {
        C7453l c7453l = this.f45896vf;
        if (c7453l != null) {
            c7453l.m31410vf(c11074a);
        }
    }
}
