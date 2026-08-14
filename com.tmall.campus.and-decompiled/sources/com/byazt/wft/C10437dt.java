package com.byazt.wft;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.wft.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 832, 71})
public class C10437dt implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    public static volatile C10437dt f47464vf;

    private C10437dt() {
    }

    public static C10437dt create() {
        if (f47464vf == null) {
            f47464vf = new C10437dt();
        }
        return f47464vf;
    }

    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        PluginValueSet pluginValueSetM33673a = C7715vf.m33671vf(sparseArray).m33673a();
        int iIntValue = pluginValueSetM33673a.intValue(-99999987);
        if (iIntValue == 10001) {
            C9420y.m44864qa().m44973z(pluginValueSetM33673a.booleanValue(1));
        } else {
            if (iIntValue == 10002) {
                return Boolean.valueOf(C9420y.m44864qa().m44936tc());
            }
            if (iIntValue == 10003) {
                C9390c.m44358vf().mo44463vf((Function<SparseArray<Object>, Object>) pluginValueSetM33673a.objectValue(0, Function.class));
            } else if (iIntValue == 10004) {
                Function<SparseArray<Object>, Object> function = (Function) pluginValueSetM33673a.objectValue(0, Function.class);
                String str = (String) pluginValueSetM33673a.objectValue(1, String.class);
                String str2 = (String) pluginValueSetM33673a.objectValue(2, String.class);
                String str3 = (String) pluginValueSetM33673a.objectValue(3, String.class);
                String str4 = (String) pluginValueSetM33673a.objectValue(4, String.class);
                HashMap map = new HashMap();
                map.put("adtype", str2);
                map.put("rit", str);
                map.put("image_mode", str3);
                map.put("preview_extra", str4);
                C9390c.m44358vf().mo44462vf(map, function);
            } else {
                if (iIntValue == 10005) {
                    C7715vf c7715vfM33669vf = C7715vf.m33669vf();
                    c7715vfM33669vf.m33678vf(0, C9420y.m44864qa().m44913ls());
                    c7715vfM33669vf.m33678vf(1, C9420y.m44864qa().m44963x());
                    c7715vfM33669vf.m33678vf(2, C9420y.m44864qa().m44969yf());
                    c7715vfM33669vf.m33678vf(3, C9420y.m44864qa().m44881d());
                    c7715vfM33669vf.m33678vf(4, C9420y.m44864qa().m44924or());
                    return c7715vfM33669vf.m33673a().sparseArray();
                }
                if (iIntValue == 10006) {
                    C9390c.m44358vf().mo44462vf((Map<String, Object>) pluginValueSetM33673a.objectValue(0, Map.class), (Function<SparseArray<Object>, Object>) pluginValueSetM33673a.objectValue(1, Function.class));
                } else if (iIntValue == 10007) {
                    C9420y.m44864qa().m44946vf((C9420y.t) null);
                } else if (iIntValue == 10008) {
                    return Boolean.valueOf(C9420y.m44864qa().m44920mp());
                }
            }
        }
        return null;
    }
}
