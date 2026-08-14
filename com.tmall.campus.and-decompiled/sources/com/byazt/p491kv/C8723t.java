package com.byazt.p491kv;

import android.view.View;
import com.anythink.core.common.p157m.C4902f;
import com.byazt.p271az.AbstractC7087ju;
import com.byazt.p271az.C7072e;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7114td;
import com.byazt.p395gq.InterfaceC8047t;
import com.byazt.p468js.C8567dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.weex_framework.MUSAppMonitor;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.kv.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 306, 15})
public class C8723t {
    /* JADX INFO: renamed from: vf */
    private static boolean m40429vf(int i, int i2, int i3, int i4, float f, float f2) {
        return f >= ((float) i) && f <= ((float) (i3 + i)) && f2 >= ((float) i2) && f2 <= ((float) (i4 + i2));
    }

    /* JADX INFO: renamed from: vf */
    public static void m40422vf(C7088k c7088k, AbstractC7087ju abstractC7087ju, JSONObject jSONObject) {
        if (c7088k == null || abstractC7087ju == null) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("style_id", abstractC7087ju.mo28098i());
            jSONObject.put("component_type", abstractC7087ju.m28100vf());
            jSONObject.put("render_sequence", abstractC7087ju.mo28099t());
            jSONObject.put("display_area", abstractC7087ju.mo28097dt());
            if (abstractC7087ju.m28096a()) {
                jSONObject.put("style_category", C7114td.m28836dt(c7088k));
                jSONObject.put("exp_id", C7114td.m28837i(c7088k));
                jSONObject.put("group_id", C7114td.m28842w(c7088k));
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m40421vf(C7088k c7088k, AbstractC7087ju abstractC7087ju) {
        JSONObject jSONObject = new JSONObject();
        m40422vf(c7088k, abstractC7087ju, jSONObject);
        C8567dt.m39502vf(c7088k, "easy_play_start_load", jSONObject);
    }

    /* JADX INFO: renamed from: vf */
    public static void m40423vf(C7088k c7088k, AbstractC7087ju abstractC7087ju, boolean z) {
        m40426vf(c7088k, abstractC7087ju, z, 0, (JSONObject) null);
    }

    /* JADX INFO: renamed from: vf */
    public static void m40424vf(C7088k c7088k, AbstractC7087ju abstractC7087ju, boolean z, int i) {
        m40426vf(c7088k, abstractC7087ju, z, i, (JSONObject) null);
    }

    /* JADX INFO: renamed from: vf */
    public static void m40426vf(C7088k c7088k, AbstractC7087ju abstractC7087ju, boolean z, int i, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("success", z ? 1 : 0);
            jSONObject.put("error_code", i);
        } catch (Exception unused) {
        }
        m40422vf(c7088k, abstractC7087ju, jSONObject);
        C8567dt.m39502vf(c7088k, "easy_play_load_result", jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public static void m40417a(C7088k c7088k, AbstractC7087ju abstractC7087ju) {
        JSONObject jSONObject = new JSONObject();
        m40422vf(c7088k, abstractC7087ju, jSONObject);
        C8567dt.m39502vf(c7088k, "easy_play_start_render", jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public static void m40418a(C7088k c7088k, AbstractC7087ju abstractC7087ju, boolean z) {
        m40425vf(c7088k, abstractC7087ju, z, 0, (String) null);
    }

    /* JADX INFO: renamed from: vf */
    public static void m40425vf(C7088k c7088k, AbstractC7087ju abstractC7087ju, boolean z, int i, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("success", z ? 1 : 0);
            jSONObject.put("error_code", i);
            if (str != null) {
                jSONObject.put(MUSAppMonitor.ERROR_MSG, str);
            }
        } catch (Exception unused) {
        }
        m40422vf(c7088k, abstractC7087ju, jSONObject);
        C8567dt.m39502vf(c7088k, "easy_play_render_result", jSONObject);
    }

    /* JADX INFO: renamed from: vf */
    public static void m40427vf(C7088k c7088k, AbstractC7087ju abstractC7087ju, boolean z, JSONObject jSONObject) {
        m40419a(c7088k, abstractC7087ju, z, 0, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public static void m40419a(C7088k c7088k, AbstractC7087ju abstractC7087ju, boolean z, int i, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("success", z ? 1 : 0);
            jSONObject.put("error_code", i);
        } catch (Exception unused) {
        }
        m40422vf(c7088k, abstractC7087ju, jSONObject);
        C8567dt.m39502vf(c7088k, "easy_play_show", jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public static void m40420a(C7088k c7088k, AbstractC7087ju abstractC7087ju, boolean z, JSONObject jSONObject) {
        m40428vf(c7088k, abstractC7087ju, z, jSONObject, false);
    }

    /* JADX INFO: renamed from: vf */
    public static void m40428vf(C7088k c7088k, AbstractC7087ju abstractC7087ju, boolean z, JSONObject jSONObject, boolean z2) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = 2;
        try {
            jSONObject.put(C4902f.f15154ad, z ? 1 : 2);
            int iM28100vf = abstractC7087ju.m28100vf();
            if (iM28100vf == 1 || iM28100vf == 3) {
                if (!z2) {
                    i = 1;
                }
                jSONObject.put("click_type", i);
            }
        } catch (Exception unused) {
        }
        m40422vf(c7088k, abstractC7087ju, jSONObject);
        C8567dt.m39502vf(c7088k, "easy_play_click", jSONObject);
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m40430vf(View view, InterfaceC8047t interfaceC8047t) {
        if (view != null) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            int i = iArr[0];
            int i2 = iArr[1];
            int width = view.getWidth();
            int height = view.getHeight();
            if (interfaceC8047t instanceof C7072e) {
                C7072e c7072e = (C7072e) interfaceC8047t;
                return m40429vf(i, i2, width, height, c7072e.f28942vf, c7072e.f28926a);
            }
        }
        return false;
    }
}
