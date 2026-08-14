package com.byazt.p481ki;

import android.util.SparseArray;
import com.byazt.ezw.AbstractC7729dt;
import com.byazt.p562oh.C9289dt;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9406n;
import com.byazt.p575oy.C9420y;
import com.byazt.p610qo.C9619dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ki.fo */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_IGNORE_BACKGROUND_RENDERSTALL, 88})
public class C8618fo {
    /* JADX INFO: renamed from: vf */
    public static JSONObject m39941vf(PluginValueSet pluginValueSet, int i) {
        if (pluginValueSet == null) {
            return null;
        }
        JSONObject jSONObject = (JSONObject) pluginValueSet.objectValue(i, JSONObject.class);
        if (jSONObject != null) {
            return jSONObject;
        }
        String strStringValue = pluginValueSet.stringValue(i, null);
        if (strStringValue != null && strStringValue.length() != 0) {
            try {
                return new JSONObject(strStringValue);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m39943vf() {
        JSONObject jSONObjectM52397ud = C9390c.m44357a().m52397ud();
        return jSONObjectM52397ud != null && jSONObjectM52397ud.optInt("video_cache", 0) == 1;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m39940a() {
        JSONObject jSONObjectM52397ud = C9390c.m44357a().m52397ud();
        return jSONObjectM52397ud != null && jSONObjectM52397ud.optInt("pre_drop", 0) == 1;
    }

    /* JADX INFO: renamed from: vf */
    public static void m39942vf(final Function<SparseArray<Object>, Object> function) {
        Object objApply;
        InterfaceC8624t interfaceC8624t;
        Function<SparseArray<Object>, Object> functionM44907jr = C9420y.m44864qa().m44907jr();
        if (C9390c.m44357a().m52217ab() && (objApply = functionM44907jr.apply(C9289dt.m43885vf().m43888vf(6).m43890vf(Boolean.class).m43889vf(0, "com.byted.csj.ext").m43887a())) != null && ((Boolean) objApply).booleanValue()) {
            Object objApply2 = functionM44907jr.apply(C9289dt.m43885vf().m43888vf(7).m43890vf(Boolean.class).m43889vf(0, "com.byted.csj.ext").m43887a());
            if (((objApply2 == null || !((Boolean) objApply2).booleanValue()) && !C9406n.m44688vf().m44694vf(functionM44907jr, false)) || (interfaceC8624t = (InterfaceC8624t) C9619dt.getService("pitaya")) == null) {
                return;
            }
            interfaceC8624t.init(C9390c.getContext(), new AbstractC7729dt() { // from class: com.byazt.ki.fo.1
                @Override // com.byazt.ezw.AbstractC7729dt
                public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
                    if (function == null) {
                        return null;
                    }
                    function.apply(C9289dt.m43885vf().m43888vf(i).m43890vf(Void.class).m43889vf(-99999979, (SparseArray) pluginValueSet.objectValue(-99999979, SparseArray.class)).m43887a());
                    return null;
                }
            });
        }
    }
}
