package com.byazt.p523mj;

import android.util.SparseArray;
import com.byazt.p291bw.C7303vf;
import com.byazt.p305cl.C7407vf;
import com.byazt.p467jr.C8560i;
import com.byazt.p483kk.C8651a;
import com.byazt.p511lx.InterfaceC8867a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p740wg.C10441t;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.mj.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 120, 71})
public class C8950dt extends AbstractC8949a {
    public C8950dt(String str, InterfaceC8867a interfaceC8867a) {
        super(str, interfaceC8867a);
    }

    public void callLoadSucceed(List<Function<SparseArray<Object>, Object>> list) {
        if (list != null) {
            if (!hasNotifySuccess()) {
                ArrayList arrayList = new ArrayList(list.size());
                Iterator<Function<SparseArray<Object>, Object>> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new C8560i(this, it.next()));
                }
                notifyLoadSuccess(arrayList);
                return;
            }
            C8651a.m40003dt(MediationConstant.TAG, "自定义Adapter 加载成功或者失败回调只能调用一次");
            return;
        }
        callLoadFail(new C7407vf(49010, "list is null"));
    }

    public void callLoadFail(C7407vf c7407vf) {
        if (!hasNotifyFail()) {
            notifyLoadFail(new C7303vf(49010, C7303vf.m30599vf(49010), c7407vf == null ? -1 : c7407vf.m31189vf(), c7407vf == null ? "" : c7407vf.m31188a()));
        } else {
            C8651a.m40003dt(MediationConstant.TAG, "自定义Adapter 加载成功或者失败回调只能调用一次");
        }
    }

    public boolean isExpressRender() {
        C10441t c10441t = ((AbstractC8949a) this).f39733a;
        return c10441t != null && c10441t.m50975a() == 1;
    }

    public boolean isNativeAd() {
        C10441t c10441t = ((AbstractC8949a) this).f39733a;
        return c10441t != null && c10441t.m50975a() == 2;
    }

    @Override // com.byazt.p523mj.AbstractC8949a
    public <T> T callManager(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        if (i == 8222) {
            boolean zIsExpressRender = isExpressRender();
            C8651a.m40000a(MediationConstant.TAG, "Adn custom feed loader : isExpressRender: " + zIsExpressRender);
            return (T) Boolean.valueOf(zIsExpressRender);
        }
        if (i == 8223) {
            boolean zIsNativeAd = isNativeAd();
            C8651a.m40000a(MediationConstant.TAG, "Adn custom feed loader : isNativeAd: " + zIsNativeAd);
            return (T) Boolean.valueOf(zIsNativeAd);
        }
        if (i != 8123) {
            if (i != 8107) {
                return null;
            }
            List<Function<SparseArray<Object>, Object>> list = (List) pluginValueSet.objectValue(8303, List.class);
            StringBuilder sb = new StringBuilder("Adn custom feed loader : callLoadSucceed  list size:");
            sb.append(list != null ? list.size() : 0);
            C8651a.m40000a(MediationConstant.TAG, sb.toString());
            callLoadSucceed(list);
            return null;
        }
        int iIntValue = pluginValueSet.intValue(8014);
        String strStringValue = pluginValueSet.stringValue(8015);
        C8651a.m40000a(MediationConstant.TAG, "Adn custom feed loader : callLoaderFail  code:" + iIntValue + " msg:" + strStringValue);
        callLoaderFail(iIntValue, strStringValue);
        return null;
    }
}
