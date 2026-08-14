package com.byazt.p481ki;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.ezw.AbstractC7729dt;
import com.byazt.p505ln.C8826qa;
import com.byazt.p508lr.C8851t;
import com.byazt.p530mv.C8998vf;
import com.byazt.p575oy.C9390c;
import com.byazt.p616qu.C9669vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11128lg;
import com.byazt.p817zn.C11136po;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.UUID;
import java.util.function.LongSupplier;
import org.json.JSONObject;
import p007cj.mobile.utils.Common;

/* JADX INFO: renamed from: com.byazt.ki.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_IGNORE_BACKGROUND_RENDERSTALL, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public abstract class AbstractC8627y extends AbstractC7729dt implements LongSupplier {
    @Override // java.util.function.LongSupplier
    public long getAsLong() {
        return -99999981L;
    }

    /* JADX INFO: renamed from: t */
    public PluginValueSet mo39962t(int i, SparseArray<Object> sparseArray) {
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public PluginValueSet m39983vf(int i, SparseArray<Object> sparseArray) {
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public PluginValueSet mo31226vf(int i, C8619g c8619g) {
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public PluginValueSet mo39979vf(int i, C8620i c8620i) {
        return null;
    }

    @Override // com.byazt.ezw.AbstractC7729dt
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        PluginValueSet pluginValueSetOnEvent = onEvent(i, pluginValueSet.sparseArray());
        if (pluginValueSetOnEvent == null) {
            return null;
        }
        T t = (T) pluginValueSetOnEvent.sparseArray();
        if (cls == null || cls.isInstance(t)) {
            return t;
        }
        return null;
    }

    public PluginValueSet onEvent(int i, SparseArray<Object> sparseArray) {
        SparseArray<Object> sparseArrayM39981vf = m39981vf(sparseArray);
        switch (i) {
            case 1:
                return provideDid();
            case 2:
                return m39983vf(i, sparseArrayM39981vf);
            case 3:
                return onSettingsCallback();
            case 4:
                return provideUid();
            case 5:
                return onFilterCallback();
            case 6:
                return mo39979vf(i, new C8620i(sparseArrayM39981vf, i));
            case 7:
            default:
                return null;
            case 8:
                return mo31226vf(i, new C8619g(sparseArrayM39981vf, i));
            case 9:
                return mo39962t(i, sparseArrayM39981vf);
            case 10:
                m39980a(sparseArrayM39981vf);
                return null;
            case 11:
                return m39982a(i, sparseArrayM39981vf);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public PluginValueSet onFilterCallback() {
        JSONObject jSONObjectM52425xz = C9390c.m44357a().m52425xz();
        JSONObject jSONObject = null;
        if (jSONObjectM52425xz != null) {
            JSONObject jSONObjectOptJSONObject = jSONObjectM52425xz.optJSONObject(AtomString.ATOM_EXT_filter);
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = jSONObjectM52425xz.optJSONObject("pitaya_filter");
            }
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = jSONObjectM52425xz.optJSONObject("init_filter");
            }
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = jSONObjectM52425xz.optJSONObject("filter_config");
            }
            if (jSONObjectOptJSONObject != null) {
                jSONObject = jSONObjectOptJSONObject;
            } else {
                String strOptString = jSONObjectM52425xz.optString(AtomString.ATOM_EXT_filter, null);
                if (strOptString == null || strOptString.length() == 0) {
                    strOptString = jSONObjectM52425xz.optString("pitaya_filter", null);
                }
                if (strOptString != null && strOptString.length() != 0) {
                    try {
                        jSONObject = new JSONObject(strOptString);
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        return C7715vf.m33669vf().m33677vf(34, jSONObject).m33673a();
    }

    /* JADX INFO: renamed from: a */
    public PluginValueSet m39982a(int i, SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet pluginValueSetM33673a = C7715vf.m33671vf(sparseArray).m33673a();
        pluginValueSetM33673a.intValue(9, 0);
        if (pluginValueSetM33673a.containsKey(8)) {
            pluginValueSetM33673a.longValue(8);
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    private SparseArray<Object> m39981vf(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        Object obj = sparseArray.get(-99999979);
        return obj instanceof SparseArray ? (SparseArray) obj : sparseArray;
    }

    /* JADX INFO: renamed from: a */
    private void m39980a(SparseArray<Object> sparseArray) {
        if (sparseArray != null) {
            try {
                PluginValueSet pluginValueSetM33673a = C7715vf.m33671vf(sparseArray).m33673a();
                SparseArray sparseArray2 = (SparseArray) pluginValueSetM33673a.objectValue(-999902, SparseArray.class);
                if (sparseArray2 != null) {
                    pluginValueSetM33673a = C7715vf.m33671vf((SparseArray<Object>) sparseArray2).m33673a();
                }
                String strStringValue = pluginValueSetM33673a.stringValue(6);
                JSONObject jSONObjectM39941vf = C8618fo.m39941vf(pluginValueSetM33673a, 7);
                if (jSONObjectM39941vf == null) {
                    jSONObjectM39941vf = new JSONObject();
                }
                if (strStringValue != null) {
                    jSONObjectM39941vf.put("label", strStringValue);
                }
                C9669vf c9669vf = new C9669vf(UUID.randomUUID().toString(), jSONObjectM39941vf);
                c9669vf.mo34753vf((byte) 0);
                c9669vf.mo34741a((byte) 2);
                C8851t.reportEvent(c9669vf);
                C8998vf.m42109vf(c9669vf, Common.csjStr);
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }
    }

    public PluginValueSet provideDid() {
        String strM54407vf = C11128lg.m54407vf();
        if (strM54407vf == null) {
            strM54407vf = "";
        }
        return C7715vf.m33669vf().m33678vf(31, strM54407vf).m33673a();
    }

    public PluginValueSet provideUid() {
        return C7715vf.m33669vf().m33678vf(32, String.valueOf(C11136po.m54505i())).m33673a();
    }

    public PluginValueSet onSettingsCallback() {
        JSONObject jSONObjectM52425xz = C9390c.m44357a().m52425xz();
        if (jSONObjectM52425xz != null) {
            return C7715vf.m33669vf().m33677vf(33, jSONObjectM52425xz).m33673a();
        }
        return null;
    }
}
