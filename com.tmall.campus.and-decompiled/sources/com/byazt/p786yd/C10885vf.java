package com.byazt.p786yd;

import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.odb.C9276vf;
import com.byazt.p364fe.C7762a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p801yy.C11025t;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationAdSlot;
import com.taobao.android.dinamicx.DXError;
import java.lang.reflect.Field;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.yd.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1375, 16})
public class C10885vf extends C7762a {

    /* JADX INFO: renamed from: a */
    public final PluginValueSet f49483a;

    public C10885vf(SparseArray<Object> sparseArray, String str) {
        super(sparseArray, str);
        this.f49483a = C7715vf.m33671vf(sparseArray).m33673a();
    }

    /* JADX INFO: renamed from: td */
    public boolean m53108td() {
        PluginValueSet pluginValueSet = this.f49483a;
        if (pluginValueSet == null) {
            return false;
        }
        return pluginValueSet.booleanValue(8260030);
    }

    /* JADX INFO: renamed from: vf */
    private static Function<SparseArray<Object>, Object> m53104vf(PluginValueSet pluginValueSet) {
        Object objObjectValue;
        if (pluginValueSet != null) {
            objObjectValue = pluginValueSet.objectValue(8260028, Object.class);
            if (objObjectValue == null) {
                try {
                    objObjectValue = pluginValueSet.objectValue(260026, Function.class);
                } catch (Throwable unused) {
                }
            }
        } else {
            objObjectValue = null;
        }
        return C11025t.m53818vf(objObjectValue);
    }

    /* JADX INFO: renamed from: yz */
    public C10881a m53109yz() {
        Function<SparseArray<Object>, Object> functionM53104vf = m53104vf(this.f49483a);
        if (functionM53104vf != null) {
            return new C10881a(functionM53104vf);
        }
        return null;
    }

    /* JADX INFO: renamed from: mg */
    public String m53106mg() {
        PluginValueSet pluginValueSet = this.f49483a;
        if (pluginValueSet == null) {
            return null;
        }
        return (String) pluginValueSet.objectValue(8260029, String.class);
    }

    /* JADX INFO: renamed from: gn */
    public Map m53105gn() {
        PluginValueSet pluginValueSet = this.f49483a;
        if (pluginValueSet == null) {
            return null;
        }
        return (Map) pluginValueSet.objectValue(8260032, Map.class);
    }

    /* JADX INFO: renamed from: vf */
    public static final PluginValueSet m53101vf(C7762a c7762a) {
        return m53102vf(c7762a, null, false);
    }

    /* JADX INFO: renamed from: vf */
    public static final PluginValueSet m53102vf(C7762a c7762a, String str, boolean z) {
        C7715vf c7715vfM33669vf = C7715vf.m33669vf();
        if (c7762a == null) {
            return c7715vfM33669vf.m33673a();
        }
        c7715vfM33669vf.m33678vf(DXError.DX_LOW_MEMORY_MONITOR, c7762a.mo28827vf());
        c7715vfM33669vf.m33678vf(260002, c7762a.mo28806a());
        c7715vfM33669vf.m33678vf(260003, c7762a.mo28825t());
        c7715vfM33669vf.m33678vf(260004, c7762a.mo28810dt());
        c7715vfM33669vf.m33679vf(260005, c7762a.mo28815i());
        c7715vfM33669vf.m33676vf(260006, c7762a.mo28828w());
        c7715vfM33669vf.m33676vf(260007, c7762a.mo28820mj());
        c7715vfM33669vf.m33676vf(7, c7762a.mo28828w());
        c7715vfM33669vf.m33676vf(8, c7762a.mo28820mj());
        c7715vfM33669vf.m33675vf(260008, c7762a.mo28830y());
        c7715vfM33669vf.m33675vf(260009, c7762a.mo28813g());
        c7715vfM33669vf.m33675vf(10, c7762a.mo28830y());
        c7715vfM33669vf.m33675vf(9, c7762a.mo28813g());
        c7715vfM33669vf.m33679vf(260010, c7762a.mo28812fo());
        c7715vfM33669vf.m33679vf(260011, c7762a.mo28831z());
        c7715vfM33669vf.m33676vf(2600012, c7762a.mo28818l());
        c7715vfM33669vf.m33678vf(260013, c7762a.mo28817ju());
        c7715vfM33669vf.m33678vf(260014, c7762a.mo28814h());
        c7715vfM33669vf.m33676vf(260015, c7762a.mo28819lg());
        c7715vfM33669vf.m33676vf(260016, c7762a.mo28824qa());
        c7715vfM33669vf.m33677vf(260017, c7762a.mo28809cz());
        c7715vfM33669vf.m33676vf(260018, c7762a.mo28816jq());
        c7715vfM33669vf.m33678vf(260019, c7762a.mo28826tn());
        c7715vfM33669vf.m33676vf(260020, c7762a.mo28807c());
        c7715vfM33669vf.m33678vf(260021, c7762a.mo28821ot());
        c7715vfM33669vf.m33678vf(260022, c7762a.mo28808cp());
        c7715vfM33669vf.m33677vf(260023, c7762a.mo28822p());
        c7715vfM33669vf.m33677vf(8260032, c7762a.m34115r());
        PluginValueSet pluginValueSet = null;
        try {
            for (Field field : c7762a.getClass().getDeclaredFields()) {
                field.setAccessible(true);
                if (field.get(c7762a) instanceof PluginValueSet) {
                    pluginValueSet = (PluginValueSet) field.get(c7762a);
                }
                field.setAccessible(false);
            }
        } catch (Exception unused) {
        }
        if (pluginValueSet != null) {
            c7715vfM33669vf.m33677vf(8260028, m53104vf(pluginValueSet));
            if (C9276vf.m43836vf().m43837a() < 7400) {
                c7715vfM33669vf.m33677vf(260027, pluginValueSet.objectValue(260027, IMediationAdSlot.class));
            }
        }
        c7715vfM33669vf.m33678vf(260024, c7762a.mo28811e());
        c7715vfM33669vf.m33676vf(260025, c7762a.mo28823pw());
        c7715vfM33669vf.m33675vf(260008, c7762a.mo28830y());
        if (!TextUtils.isEmpty(str)) {
            c7715vfM33669vf.m33678vf(8260029, str);
            c7715vfM33669vf.m33679vf(8260030, z);
        }
        return c7715vfM33669vf.m33673a();
    }

    /* JADX INFO: renamed from: n */
    public PluginValueSet m53107n() {
        return this.f49483a;
    }

    /* JADX INFO: renamed from: vf */
    public static PluginValueSet m53103vf(PluginValueSet pluginValueSet, String str) {
        C7715vf c7715vfM33672vf = C7715vf.m33672vf(pluginValueSet);
        c7715vfM33672vf.m33678vf(260022, str);
        return c7715vfM33672vf.m33673a();
    }
}
