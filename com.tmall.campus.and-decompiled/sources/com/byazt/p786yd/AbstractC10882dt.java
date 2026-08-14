package com.byazt.p786yd;

import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p310cs.C7418dt;
import com.byazt.p310cs.C7419t;
import com.byazt.p310cs.C7420vf;
import com.byazt.p364fe.C7763dt;
import com.byazt.p423hv.C8169t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.yd.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1375, 71})
public abstract class AbstractC10882dt implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    public PluginValueSet f49480vf;

    public abstract Map<String, Object> getMediationExtraInfo();

    public abstract void loadDrawToken(Context context, C10885vf c10885vf, C7420vf c7420vf, Function<SparseArray<Object>, Object> function);

    public abstract void loadNativeToken(Context context, C10885vf c10885vf, C7419t c7419t, Function<SparseArray<Object>, Object> function);

    public abstract Object mtool(int i, PluginValueSet pluginValueSet);

    public abstract void preload(Activity activity, List<C10883i> list, int i, int i2, Function<SparseArray<Object>, Object> function);

    public abstract void requestPermissionIfNecessary(Context context);

    public abstract void requestPermissionIfNecessary(Context context, int[] iArr);

    public abstract void setPulisherDid(String str);

    public abstract void setThemeStatus(int i);

    public abstract void setUserInfoForSegment(C8169t c8169t);

    public abstract int showOpenOrInstallAppDialog(C7418dt c7418dt);

    public abstract void updateLocalExtra(Map<String, Object> map);

    public abstract void updatePrivacyConfig(C7763dt c7763dt);

    public PluginValueSet values() {
        PluginValueSet pluginValueSet = this.f49480vf;
        if (pluginValueSet != null) {
            return pluginValueSet;
        }
        PluginValueSet pluginValueSetM53096vf = m53096vf();
        this.f49480vf = pluginValueSetM53096vf;
        return pluginValueSetM53096vf;
    }

    /* JADX INFO: renamed from: vf */
    private PluginValueSet m53096vf() {
        return C7715vf.m33669vf().m33673a();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet pluginValueSetM33673a = C7715vf.m33671vf(sparseArray).m33673a();
        int iIntValue = pluginValueSetM33673a.intValue(-99999987);
        pluginValueSetM33673a.objectValue(-99999985, Class.class);
        switch (iIntValue) {
            case -99999986:
                return values().sparseArray();
            case 270024:
                return getMediationExtraInfo();
            case 271043:
                return mtool(pluginValueSetM33673a.intValue(0), C7715vf.m33671vf((SparseArray<Object>) pluginValueSetM33673a.objectValue(1, SparseArray.class)).m33673a());
            case 271050:
                updateLocalExtra((Map) pluginValueSetM33673a.objectValue(0, Map.class));
                return null;
            default:
                switch (iIntValue) {
                    case 270013:
                        Activity activity = (Activity) pluginValueSetM33673a.objectValue(0, Activity.class);
                        List arrayList = (List) pluginValueSetM33673a.objectValue(1, List.class);
                        if (arrayList == null) {
                            arrayList = new ArrayList(0);
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(new C10883i((Function) it.next()));
                        }
                        preload(activity, arrayList2, pluginValueSetM33673a.intValue(2), pluginValueSetM33673a.intValue(3), (Function) pluginValueSetM33673a.objectValue(4, Function.class));
                        return null;
                    case 270014:
                        setUserInfoForSegment(new C8169t((SparseArray) pluginValueSetM33673a.objectValue(0, SparseArray.class)));
                        return null;
                    case 270015:
                        setPulisherDid((String) pluginValueSetM33673a.objectValue(0, String.class));
                        return null;
                    case 270016:
                        updatePrivacyConfig(new C7763dt((SparseArray) pluginValueSetM33673a.objectValue(0, SparseArray.class)));
                        return null;
                    case 270017:
                        requestPermissionIfNecessary((Context) pluginValueSetM33673a.objectValue(0, Context.class));
                        return null;
                    case 270018:
                        requestPermissionIfNecessary((Context) pluginValueSetM33673a.objectValue(0, Context.class), (int[]) pluginValueSetM33673a.objectValue(1, int[].class));
                        return null;
                    case 270019:
                        setThemeStatus(pluginValueSetM33673a.intValue(0));
                        return null;
                    case 270020:
                        return Integer.class.cast(Integer.valueOf(showOpenOrInstallAppDialog(new C7418dt((Function) pluginValueSetM33673a.objectValue(0, Function.class)))));
                    case 270021:
                        Context context = (Context) pluginValueSetM33673a.objectValue(0, Context.class);
                        Function<SparseArray<Object>, Object> function = (Function) pluginValueSetM33673a.objectValue(3, Function.class);
                        loadNativeToken(context, new C10885vf((SparseArray) pluginValueSetM33673a.objectValue(1, SparseArray.class), null), new C7419t((Function) pluginValueSetM33673a.objectValue(2, Function.class)), function);
                        return null;
                    case 270022:
                        Context context2 = (Context) pluginValueSetM33673a.objectValue(0, Context.class);
                        Function<SparseArray<Object>, Object> function2 = (Function) pluginValueSetM33673a.objectValue(3, Function.class);
                        loadDrawToken(context2, new C10885vf((SparseArray) pluginValueSetM33673a.objectValue(1, SparseArray.class), null), new C7420vf((Function) pluginValueSetM33673a.objectValue(2, Function.class)), function2);
                        return null;
                    default:
                        return null;
                }
        }
    }
}
