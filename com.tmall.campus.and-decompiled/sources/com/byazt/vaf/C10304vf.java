package com.byazt.vaf;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.bmr.C7251t;
import com.byazt.p271az.C7088k;
import com.byazt.p370fm.InterfaceC7845z;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p491kv.InterfaceC8722mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p752ws.C10532p;
import com.byazt.p815zl.C11095w;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.vaf.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2162, 16})
public class C10304vf {

    /* JADX INFO: renamed from: vf */
    public static final HashSet<String> f46840vf = new HashSet<>(Arrays.asList("interactiveFinish", "nextVideoCancel", "haptic", "closeWidget", "dismiss", "openNewAdPage"));

    /* JADX INFO: renamed from: vf */
    public static void m50383vf(InterfaceC7845z interfaceC7845z, InterfaceC10303a interfaceC10303a, C7088k c7088k, Context context, String str, C11095w.vf vfVar, InterfaceC8722mj interfaceC8722mj, AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t) {
        Map<String, Object> mapM54135t;
        int iM51466vf;
        if (vfVar == null) {
        }
        mapM54135t = vfVar.m54135t();
        str.hashCode();
        iM51466vf = 0;
        switch (str) {
            case "nextVideoCancel":
                if (interfaceC10303a != null) {
                    interfaceC10303a.mo30417vf();
                    break;
                }
                break;
            case "openNewAdPage":
                if (mapM54135t != null) {
                    Object obj = mapM54135t.get("second_page_type");
                    String strValueOf = obj != null ? String.valueOf(obj) : "";
                    if (!TextUtils.isEmpty(strValueOf)) {
                        try {
                            iM51466vf = Integer.parseInt(strValueOf);
                            break;
                        } catch (NumberFormatException unused) {
                        }
                    }
                }
                if (interfaceC8722mj != null) {
                    interfaceC8722mj.mo38867vf(iM51466vf);
                    break;
                }
                break;
            case "haptic":
                if (mapM54135t != null) {
                    Object obj2 = mapM54135t.get("params");
                    if ((obj2 instanceof String) && !TextUtils.isEmpty((String) obj2)) {
                        try {
                            C7251t.m29984vf(new JSONObject(String.valueOf(obj2)), context, c7088k);
                        } catch (JSONException unused2) {
                            return;
                        }
                        break;
                    }
                }
                break;
            case "closeWidget":
                if (interfaceC8722mj != null) {
                    interfaceC8722mj.mo38864i();
                    break;
                }
                break;
            case "interactiveFinish":
                if (mapM54135t != null) {
                    try {
                        Object obj3 = mapM54135t.get("reduce_duration");
                        if (obj3 instanceof Integer) {
                            iM51466vf = C10532p.m51466vf(c7088k, ((Integer) obj3).intValue());
                        }
                        break;
                    } catch (NumberFormatException unused3) {
                    }
                }
                if (interfaceC7845z != null) {
                    interfaceC7845z.mo30475a(iM51466vf);
                    break;
                }
                break;
            case "dismiss":
                if (abstractViewOnTouchListenerC8137t != null) {
                    abstractViewOnTouchListenerC8137t.m36660a(8);
                    break;
                }
                break;
        }
    }
}
