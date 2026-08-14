package com.byazt.p332dr;

import android.content.Context;
import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p291bw.C7303vf;
import com.byazt.p511lx.C8869g;
import com.byazt.p511lx.C8870i;
import com.byazt.p511lx.C8871mj;
import com.byazt.p511lx.C8872t;
import com.byazt.p511lx.C8874w;
import com.byazt.p511lx.C8875y;
import com.byazt.p562oh.C9289dt;
import com.byazt.p622rc.C9711fo;
import com.byazt.p647sb.C9885a;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p813zj.C11071vf;
import com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.dr.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SIDX_VIDEO_WINDOW_SIZE, 16})
public class C7549vf implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: a */
    public int f31966a;

    /* JADX INFO: renamed from: dt */
    public Function<SparseArray<Object>, Object> f31967dt;

    /* JADX INFO: renamed from: i */
    public C9885a f31968i;

    /* JADX INFO: renamed from: mj */
    public C9711fo f31969mj;

    /* JADX INFO: renamed from: t */
    public int f31970t;

    /* JADX INFO: renamed from: vf */
    public C7548t f31971vf;

    /* JADX INFO: renamed from: w */
    public C10105a f31972w;

    public C7549vf(C10105a c10105a, C9885a c9885a, C7548t c7548t) {
        this.f31966a = c10105a.mo49221tn();
        this.f31972w = c10105a;
        this.f31970t = c9885a.m47765lg();
        this.f31968i = c9885a;
        this.f31971vf = c7548t;
        this.f31969mj = c9885a.m47790y();
    }

    public String getBiddingToken(Context context, String str, Object obj) {
        if (this.f31967dt != null) {
            Object objApply = this.f31967dt.apply(C9289dt.m43885vf().m43888vf(8139).m43889vf(AVMDLDataLoader.KeyIsLiveWaitP2pReadyThreshold, context).m43889vf(AVMDLDataLoader.KeyIsLiveCacheThresholdP2pToHttp, str).m43889vf(8044, obj).m43890vf(String.class).m43887a());
            if (objApply instanceof String) {
                return objApply.toString();
            }
        }
        return null;
    }

    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet pluginValueSetM33673a = C7715vf.m33671vf(sparseArray).m33673a();
        int iIntValue = pluginValueSetM33673a.intValue(-99999987);
        Class cls = (Class) pluginValueSetM33673a.objectValue(-99999985, Class.class);
        if (iIntValue == 8108) {
            this.f31971vf.notifyLoadFail(new C7303vf(pluginValueSetM33673a.intValue(8014), pluginValueSetM33673a.stringValue(8015)));
        } else if (iIntValue == 8112) {
            Function function = (Function) pluginValueSetM33673a.objectValue(8303, Function.class);
            int iIntValue2 = pluginValueSetM33673a.intValue(8014);
            String strStringValue = pluginValueSetM33673a.stringValue(8015);
            ArrayList arrayList = new ArrayList(1);
            if (function instanceof AbstractC10288t) {
                arrayList.add((AbstractC10288t) function);
            } else if (function instanceof Function) {
                Object objApply = function.apply(C9289dt.m43885vf().m43888vf(-99999977).m43887a());
                if (objApply instanceof AbstractC10288t) {
                    arrayList.add((AbstractC10288t) objApply);
                }
            }
            this.f31971vf.notifyVideoCache(arrayList, new C7303vf(iIntValue2, strStringValue));
        } else if (iIntValue == 8107) {
            List list = (List) pluginValueSetM33673a.objectValue(8303, List.class);
            ArrayList arrayList2 = new ArrayList();
            if (list != null && !list.isEmpty()) {
                for (Object obj : list) {
                    if (obj instanceof AbstractC10288t) {
                        arrayList2.add((AbstractC10288t) obj);
                    } else if (obj instanceof Function) {
                        Object objApply2 = ((Function) obj).apply(C9289dt.m43885vf().m43888vf(-99999977).m43887a());
                        if (objApply2 instanceof AbstractC10288t) {
                            arrayList2.add((AbstractC10288t) objApply2);
                        }
                    }
                }
            }
            this.f31971vf.notifyLoadSuccess(arrayList2);
        } else {
            if (iIntValue == 8127) {
                return m32233vf();
            }
            if (iIntValue == 8110) {
                return Boolean.valueOf(this.f31968i.mo47786vf());
            }
            if (iIntValue == 8136) {
                return Boolean.valueOf(this.f31968i.m47770p());
            }
            if (iIntValue == 8141) {
                return Boolean.valueOf(this.f31968i.m47755e());
            }
            if (iIntValue == 8137) {
                return this.f31968i.m47772pw();
            }
            if (iIntValue == 8226) {
                return Integer.valueOf(this.f31968i.m47779tn());
            }
            if (iIntValue == 8138) {
                this.f31967dt = (Function) pluginValueSetM33673a.objectValue(8043, Function.class);
            } else if (iIntValue == 8210) {
                return Boolean.valueOf(this.f31971vf.hasNotifyFail());
            }
        }
        return C11071vf.m54014vf(cls);
    }

    /* JADX INFO: renamed from: vf */
    private AbstractC10288t m32233vf() {
        switch (this.f31966a) {
            case 1:
                return new C8872t(this.f31968i);
            case 2:
                return new C8874w(this.f31968i);
            case 3:
                return new C8869g(this.f31968i);
            case 4:
            case 6:
            default:
                return null;
            case 5:
                int i = this.f31970t;
                if (i == 4) {
                    return new C8871mj(this.f31968i, this.f31971vf);
                }
                if (i == 3) {
                    return new C8872t(this.f31968i);
                }
                if (i == 5) {
                    return new C8871mj(this.f31968i, this.f31971vf);
                }
                return new C8871mj(this.f31968i, this.f31971vf);
            case 7:
                int i2 = this.f31970t;
                if (i2 == 6) {
                    return new C8875y(this.f31968i);
                }
                if (i2 == 7) {
                    return new C8870i(this.f31968i);
                }
                if (i2 == 8) {
                    return new C8874w(this.f31968i);
                }
                return new C8875y(this.f31968i);
            case 8:
                return new C8870i(this.f31968i);
            case 9:
                return new C8871mj(this.f31968i, this.f31971vf);
            case 10:
                int i3 = this.f31970t;
                if (i3 == 1) {
                    return new C8874w(this.f31968i);
                }
                if (i3 == 2) {
                    return new C8870i(this.f31968i);
                }
                return null;
        }
    }
}
