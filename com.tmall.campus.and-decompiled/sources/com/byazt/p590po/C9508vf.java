package com.byazt.p590po;

import android.content.Context;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.byazt.ezw.AbstractC7729dt;
import com.byazt.p420hs.C8157vf;
import com.byazt.p562oh.C9289dt;
import com.byazt.p567om.C9315i;
import com.byazt.p567om.C9317t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p740wg.C10440a;
import com.byazt.p813zj.C11071vf;
import com.byazt.zsh.C11189dt;
import com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.po.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1459, 16})
public class C9508vf extends AbstractC7729dt {

    /* JADX INFO: renamed from: t */
    public static final String f42515t = "TTMediationSDK_" + C9508vf.class.getSimpleName();

    /* JADX INFO: renamed from: dt */
    public C10440a f42517dt;

    /* JADX INFO: renamed from: mj */
    public Function<SparseArray<Object>, Object> f42519mj;

    /* JADX INFO: renamed from: i */
    public final AtomicBoolean f42518i = new AtomicBoolean(false);

    /* JADX INFO: renamed from: vf */
    public long f42520vf = 0;

    /* JADX INFO: renamed from: a */
    public int f42516a = 0;

    /* JADX INFO: renamed from: w */
    public final Function<SparseArray<Object>, Object> f42521w = C9317t.m44016vf(C8157vf.m36867l().m36931xj()).m44017vf();

    public final void callInitSuccess() {
        this.f42518i.set(true);
    }

    public final boolean isInit() {
        return this.f42518i.get();
    }

    public final void initializeInnerADN(Context context, C10440a c10440a, Map<String, Object> map) {
        this.f42518i.set(false);
        this.f42517dt = c10440a;
        initializeADN(context, c10440a, map);
    }

    public void initializeADN(Context context, C10440a c10440a, Map<String, Object> map) {
        if (c10440a != null) {
            C9289dt c9289dtM43889vf = C9289dt.m43885vf().m43888vf(8100).m43890vf(Void.class).m43889vf(8089, C8157vf.m36867l().m36931xj().sparseArray()).m43889vf(8545, C11189dt.m54924vf(c10440a.m50973vf())).m43889vf(8400, map).m43889vf(8401, this).m43889vf(8098, Boolean.TRUE);
            C9315i.m44013vf(c9289dtM43889vf);
            this.f42521w.apply(c9289dtM43889vf.m43887a());
        }
    }

    public String getNetworkSdkVersion() {
        if (this.f42519mj == null) {
            return null;
        }
        Object objApply = this.f42519mj.apply(C9289dt.m43885vf().m43888vf(AVMDLDataLoader.KeyIsLoaderFactoryP2PStragetyLevel).m43890vf(String.class).m43887a());
        return objApply instanceof String ? (String) objApply : "";
    }

    public String getAdapterSdkVersion() {
        return "0.0";
    }

    @Nullable
    public String getBiddingToken(Context context, Map<String, Object> map) {
        if (this.f42519mj == null) {
            return null;
        }
        Object objApply = this.f42519mj.apply(C9289dt.m43885vf().m43888vf(8139).m43890vf(String.class).m43889vf(AVMDLDataLoader.KeyIsLiveWaitP2pReadyThreshold, context).m43889vf(8075, map).m43887a());
        return objApply instanceof String ? (String) objApply : "";
    }

    @Nullable
    public String getSdkInfo(Context context, Map<String, Object> map) {
        if (this.f42519mj == null) {
            return null;
        }
        Object objApply = this.f42519mj.apply(C9289dt.m43885vf().m43888vf(AVMDLDataLoader.KeyIsLoaderFactoryXYLibValue).m43890vf(String.class).m43889vf(AVMDLDataLoader.KeyIsLiveWaitP2pReadyThreshold, context).m43889vf(8075, map).m43887a());
        return objApply instanceof String ? (String) objApply : "";
    }

    public long initDuration() {
        return this.f42520vf;
    }

    public int initStatus() {
        return this.f42516a;
    }

    public void clearInitStatus() {
        this.f42516a = 0;
        this.f42520vf = 0L;
    }

    @Override // com.byazt.ezw.AbstractC7729dt
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        if (i == 8216) {
            this.f42519mj = (Function) pluginValueSet.objectValue(8402, Function.class);
        } else if (i == 8219) {
            callInitSuccess();
        } else {
            if (i == 8220) {
                return (T) Boolean.valueOf(isInit());
            }
            if (i == 8270) {
                long jLongValue = pluginValueSet.longValue(8073);
                this.f42516a = pluginValueSet.intValue(8557);
                this.f42520vf = jLongValue;
            }
        }
        return (T) C11071vf.m54014vf(cls);
    }
}
