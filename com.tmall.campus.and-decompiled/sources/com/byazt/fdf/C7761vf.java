package com.byazt.fdf;

import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.byazt.bmr.C7251t;
import com.byazt.han.C8101vf;
import com.byazt.hsd.C8158vf;
import com.byazt.jbv.C8496i;
import com.byazt.mcc.C8906vf;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7097mq;
import com.byazt.p334dt.C7555a;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p491kv.C8717dt;
import com.byazt.p537nb.C9101qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9407ot;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p749wp.NativeVideoTsView;
import com.byazt.p815zl.C11095w;
import com.byazt.p817zn.C11124i;
import com.byazt.p817zn.C11136po;
import com.byazt.wuu.C10556t;
import com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.fdf.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1366, 16})
public class C7761vf {

    /* JADX INFO: renamed from: vf */
    public static volatile C7761vf f33148vf;

    private C7761vf() {
    }

    /* JADX INFO: renamed from: vf */
    public static C7761vf m34098vf() {
        if (f33148vf == null) {
            synchronized (C7761vf.class) {
                try {
                    if (f33148vf == null) {
                        f33148vf = new C7761vf();
                    }
                } finally {
                }
            }
        }
        return f33148vf;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m34112vf(C9101qa c9101qa, C7088k c7088k, Context context, AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, JSONObject jSONObject, InterfaceC7759a interfaceC7759a, Map<String, Object> map) {
        C7760t c7760tM34082vf = C7760t.m34082vf(c9101qa, jSONObject, map);
        if (interfaceC7759a == null || !interfaceC7759a.mo34081vf(c7760tM34082vf.m34090vf(), abstractViewOnTouchListenerC8137t, c7760tM34082vf)) {
            return m34110vf(c7760tM34082vf, c7088k, context, abstractViewOnTouchListenerC8137t, interfaceC7759a);
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m34113vf(C11095w.vf vfVar, C7088k c7088k, Context context, AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, JSONObject jSONObject, InterfaceC7759a interfaceC7759a, Map<String, Object> map) {
        C7760t c7760tM34083vf = C7760t.m34083vf(vfVar, jSONObject, map);
        c7760tM34083vf.m34091vf("v3_trigger_name");
        if (interfaceC7759a == null || !interfaceC7759a.mo34081vf(c7760tM34083vf.m34090vf(), abstractViewOnTouchListenerC8137t, c7760tM34083vf)) {
            return m34110vf(c7760tM34083vf, c7088k, context, abstractViewOnTouchListenerC8137t, interfaceC7759a);
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m34110vf(C7760t c7760t, C7088k c7088k, Context context, AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, InterfaceC7759a interfaceC7759a) {
        String strM34090vf;
        boolean z;
        strM34090vf = c7760t != null ? c7760t.m34090vf() : "";
        strM34090vf.hashCode();
        z = false;
        switch (strM34090vf) {
            case "openAppPermission":
                m34095dt(c7088k, context);
                break;
            case "stopHaptic":
                m34099vf(context);
                break;
            case "openCommonUrl":
                m34102vf(c7760t, context);
                break;
            case "renderScene":
                m34107vf(c7760t, abstractViewOnTouchListenerC8137t, c7088k);
                break;
            case "openAppRegistration":
                m34111w(c7088k, context);
                break;
            case "openNewAdPage":
                m34105vf(c7760t, c7088k, context);
                break;
            case "haptic":
            case "playHaptic":
                m34103vf(c7760t, context, c7088k);
                break;
            case "uchain":
                m34093a(c7760t, c7088k, context);
                break;
            case "execEffect":
                m34106vf(c7760t, abstractViewOnTouchListenerC8137t);
                break;
            case "clickEvent":
            case "convert":
                m34109vf(abstractViewOnTouchListenerC8137t, c7088k, context);
                break;
            case "openPrivacy":
            case "openPolicy":
                m34092a(c7088k, context);
                break;
            case "openAppFunctionDesc":
            case "openAppFunction":
                m34096i(c7088k, context);
                break;
            case "ugen_view_visibility_tracker":
                m34104vf(c7760t, c7088k);
                break;
            case "dismissScene":
                m34094a(abstractViewOnTouchListenerC8137t);
                break;
            case "muteVideo":
                m34100vf(c7088k);
                break;
            case "openAppPolicy":
                m34097t(c7088k, context);
                break;
            case "dislike":
                m34101vf(c7088k, context);
                break;
            case "dismiss":
                m34108vf(abstractViewOnTouchListenerC8137t);
                break;
            default:
                if (z && interfaceC7759a != null) {
                    interfaceC7759a.mo34080vf(strM34090vf);
                }
                return z;
        }
        z = true;
        if (z) {
            interfaceC7759a.mo34080vf(strM34090vf);
        }
        return z;
    }

    /* JADX INFO: renamed from: vf */
    private void m34109vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, C7088k c7088k, Context context) {
        C8158vf.m36939vf(abstractViewOnTouchListenerC8137t != null ? abstractViewOnTouchListenerC8137t.m36677g() : null, c7088k, context);
    }

    /* JADX INFO: renamed from: vf */
    private void m34100vf(C7088k c7088k) {
        NativeVideoTsView nativeVideoTsView;
        if (c7088k == null || (nativeVideoTsView = (NativeVideoTsView) C9407ot.m44697t(c7088k.m28480vp(), NativeVideoTsView.class)) == null) {
            return;
        }
        boolean z = !nativeVideoTsView.m51143qa();
        nativeVideoTsView.m51132a(z, true);
        nativeVideoTsView.setIsQuiet(z);
    }

    /* JADX INFO: renamed from: vf */
    private void m34101vf(C7088k c7088k, Context context) {
        if (c7088k == null) {
            return;
        }
        Dialog dialog = (Dialog) C9407ot.m44697t(c7088k.m28480vp(), Dialog.class);
        C7555a c7555a = (C7555a) C9407ot.m44697t(c7088k.m28480vp(), C7555a.class);
        if (dialog != null) {
            dialog.show();
        } else if (c7555a != null) {
            c7555a.showDislikeDialog();
        } else {
            TTDelegateActivity.m55485vf(context, c7088k);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m34108vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t) {
        if (abstractViewOnTouchListenerC8137t == null) {
            return;
        }
        C8717dt.m40394dt(abstractViewOnTouchListenerC8137t.m36677g());
    }

    /* JADX INFO: renamed from: a */
    private void m34092a(C7088k c7088k, Context context) {
        if (c7088k == null || context == null) {
            return;
        }
        C11124i.m54369vf(context, c7088k);
    }

    /* JADX INFO: renamed from: t */
    private void m34097t(C7088k c7088k, Context context) {
        if (c7088k == null || context == null) {
            return;
        }
        C11124i.m54358a(c7088k, context, C11136po.m54473a(c7088k));
    }

    /* JADX INFO: renamed from: dt */
    private void m34095dt(C7088k c7088k, Context context) {
        if (c7088k == null || context == null) {
            return;
        }
        C11124i.m54365t(c7088k, context, C11136po.m54473a(c7088k));
    }

    /* JADX INFO: renamed from: i */
    private void m34096i(C7088k c7088k, Context context) {
        if (c7088k == null || context == null) {
            return;
        }
        C11124i.m54370vf(context, c7088k, C11136po.m54473a(c7088k));
    }

    /* JADX INFO: renamed from: w */
    private void m34111w(C7088k c7088k, Context context) {
        if (c7088k == null || context == null) {
            return;
        }
        C11124i.m54382vf(c7088k, context, C11136po.m54473a(c7088k));
    }

    /* JADX INFO: renamed from: vf */
    private void m34102vf(C7760t c7760t, Context context) {
        if (c7760t == null) {
            return;
        }
        String strM34091vf = c7760t.m34091vf("webUrl");
        String strM34091vf2 = c7760t.m34091vf("webTitle");
        if (TextUtils.isEmpty(strM34091vf)) {
            return;
        }
        TTDelegateActivity.m55471dt(context, strM34091vf, strM34091vf2);
    }

    /* JADX INFO: renamed from: vf */
    private void m34103vf(C7760t c7760t, Context context, C7088k c7088k) {
        if (c7760t == null) {
            return;
        }
        JSONObject jSONObjectM34086a = c7760t.m34086a("params");
        String strM34091vf = c7760t.m34091vf("id");
        JSONArray jSONArrayM34087t = c7760t.m34087t("pattern");
        if (jSONObjectM34086a != null) {
            C7251t.m29984vf(jSONObjectM34086a, context, c7088k);
        } else {
            C7251t.m29983vf(strM34091vf, jSONArrayM34087t, context, c7088k);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m34099vf(Context context) {
        if (context == null) {
            context = C9390c.getContext();
        }
        if (context == null) {
            return;
        }
        C7251t.m29978a(context);
    }

    /* JADX INFO: renamed from: vf */
    private void m34106vf(C7760t c7760t, AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t) {
        AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137tM36658a;
        if (c7760t == null || abstractViewOnTouchListenerC8137t == null) {
            return;
        }
        String strM34091vf = c7760t.m34091vf("id");
        int iM34088vf = c7760t.m34088vf("col", 4);
        int iM34088vf2 = c7760t.m34088vf(AtomString.ATOM_EXT_row, 3);
        int iM34088vf3 = c7760t.m34088vf("duration", 600);
        if (TextUtils.isEmpty(strM34091vf) || (abstractViewOnTouchListenerC8137tM36658a = abstractViewOnTouchListenerC8137t.m36658a(abstractViewOnTouchListenerC8137t)) == null) {
            return;
        }
        AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137tM36670dt = abstractViewOnTouchListenerC8137tM36658a.m36670dt(strM34091vf);
        if (abstractViewOnTouchListenerC8137tM36670dt instanceof C8101vf) {
            ((C8101vf) abstractViewOnTouchListenerC8137tM36670dt).m36379vf(iM34088vf, iM34088vf2, iM34088vf3);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m34107vf(C7760t c7760t, AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, C7088k c7088k) {
        View viewM36677g;
        C7097mq c7097mqM40397vf;
        if (c7760t == null || abstractViewOnTouchListenerC8137t == null) {
            return;
        }
        String strM34091vf = c7760t.m34091vf("scene");
        String strM34091vf2 = c7760t.m34091vf("ugen_id");
        String strM34091vf3 = c7760t.m34091vf("ugen_md5");
        String strM34091vf4 = c7760t.m34091vf("ugen_url");
        int iM34088vf = c7760t.m34088vf("displayAreaAndroid", 0);
        int iM34088vf2 = c7760t.m34088vf("render_sequence", 2);
        if (!TextUtils.equals("scene1", strM34091vf) || !C8717dt.m40403vf(iM34088vf) || (viewM36677g = abstractViewOnTouchListenerC8137t.m36677g()) == null || c7088k == null || (c7097mqM40397vf = C8717dt.m40397vf(strM34091vf2, strM34091vf3, strM34091vf4, iM34088vf, iM34088vf2, 5)) == null || !c7097mqM40397vf.m28607l()) {
            return;
        }
        new C8496i(c7088k, null, c7097mqM40397vf).m38850vf(viewM36677g);
    }

    /* JADX INFO: renamed from: a */
    private void m34094a(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t) {
        C8717dt.m40401vf(abstractViewOnTouchListenerC8137t.m36677g(), "fullscreen_tag");
    }

    /* JADX INFO: renamed from: vf */
    private void m34105vf(C7760t c7760t, C7088k c7088k, Context context) {
        if (c7760t == null || c7088k == null) {
            return;
        }
        new C8906vf(c7088k, context).m41583vf(c7760t.m34088vf("second_page_type", 0), c7088k.m28208fy());
    }

    /* JADX INFO: renamed from: a */
    private void m34093a(C7760t c7760t, C7088k c7088k, Context context) {
        HashMap map = new HashMap();
        map.put("material_meta", c7088k);
        map.put(AtomString.ATOM_EXT_context, context);
        map.put("event_tag", C11136po.m54473a(c7088k));
        C10556t.m51579vf(c7088k, (HashMap<String, Object>) map, c7760t);
    }

    /* JADX INFO: renamed from: vf */
    private void m34104vf(C7760t c7760t, C7088k c7088k) {
        if (c7760t == null || c7088k == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            for (String str : c7760t.m34085a().keySet()) {
                jSONObject.put(str, c7760t.m34091vf(str));
            }
        } catch (JSONException unused) {
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        map2.put("material_meta", c7088k);
        HashMap map3 = new HashMap();
        map3.put("ugen_event_params", jSONObject);
        String strM54473a = C11136po.m54473a(c7088k);
        C11136po.m54585yz();
        C10556t.m51581vf(c7088k, map, "ugen_view_visibility_tracker", map2, strM54473a, map3, -1L);
    }
}
