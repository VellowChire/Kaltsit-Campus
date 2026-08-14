package com.byazt.p575oy;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.anythink.core.common.p119f.C4582g;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7115tn;
import com.byazt.p370fm.AbstractC7819a;
import com.byazt.p386gf.C7966vf;
import com.byazt.p480kh.C8613t;
import com.byazt.p505ln.C8805a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p545nl.PluginConstants;
import com.byazt.p587pl.C9488fo;
import com.byazt.p649se.AbstractC9898g;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11136po;
import com.bytedance.sdk.openadsdk.core.activity.base.TTNativePageActivity;
import com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity;
import com.bytedance.sdk.openadsdk.core.activity.base.TTVideoScrollWebPageActivity;
import com.bytedance.sdk.openadsdk.core.activity.base.TTVideoWebPageActivity;
import com.bytedance.sdk.openadsdk.core.activity.base.TTWebPageActivity;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.p1574uc.crashsdk.export.LogType;

/* JADX INFO: renamed from: com.byazt.oy.s */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 37, LogType.UNEXP_OTHER})
public class C9412s {
    /* JADX INFO: renamed from: vf */
    public static boolean m44725vf(C7088k c7088k, String str, boolean z) {
        if (c7088k == null) {
            return false;
        }
        String strMo28513y = c7088k.mo28513y();
        if (TextUtils.isEmpty(strMo28513y)) {
            return false;
        }
        return m44727vf(strMo28513y, c7088k, str, z);
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m44727vf(String str, C7088k c7088k, String str2, boolean z) {
        return m44723vf(C9390c.getContext(), str, c7088k, C11136po.m54487dt(str2), str2, z);
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m44724vf(Context context, String str, C7088k c7088k, String str2, boolean z) {
        return m44723vf(context, str, c7088k, C11136po.m54487dt(str2), str2, z);
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m44723vf(Context context, String str, C7088k c7088k, int i, String str2, boolean z) {
        try {
            Intent intentM44719vf = m44719vf(context, str, c7088k, i, null, str2, false);
            intentM44719vf.putExtra("web_dl_factors", z);
            return C8805a.m40974vf(context, intentM44719vf, null);
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m44726vf(Object obj) {
        if (obj == null || !(obj instanceof C7966vf.vf)) {
            return false;
        }
        try {
            return ((C7966vf.vf) obj).getHasUseCustomizeVideo();
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static Intent m44719vf(Context context, String str, C7088k c7088k, int i, Object obj, String str2, boolean z) {
        Class cls;
        boolean z2 = false;
        if (C7115tn.m28853i(c7088k)) {
            cls = TTSevenScreenWebPageActivity.class;
        } else if (C7115tn.m28862w(c7088k) && c7088k != null && !c7088k.m28377s()) {
            cls = TTVideoWebPageActivity.class;
        } else if (C9488fo.m45377w(c7088k)) {
            cls = TTNativePageActivity.class;
        } else if ((obj instanceof AbstractC9898g) || !C7088k.m28108t(c7088k) || m44726vf(obj) || !C11136po.m54523mj(c7088k) || (c7088k != null && c7088k.m28377s())) {
            cls = TTWebPageActivity.class;
        } else {
            z2 = true;
            cls = TTVideoWebPageActivity.class;
        }
        Intent intent = new Intent(context, (Class<?>) cls);
        if (z2) {
            m44720vf(context, c7088k, obj, z, intent);
        }
        m44721vf(context, str, c7088k, i, str2, intent);
        return intent;
    }

    /* JADX INFO: renamed from: vf */
    private static void m44720vf(Context context, C7088k c7088k, Object obj, boolean z, Intent intent) {
        int i;
        if (obj != null) {
            videoModel = obj instanceof C7966vf.vf ? ((C7966vf.vf) obj).getVideoModel() : null;
            if (videoModel != null) {
                intent.putExtra("multi_process_data", videoModel.m35517vf().toString());
            }
        }
        if ((obj instanceof AbstractC7819a) && (videoModel = ((AbstractC7819a) obj).getVideoModel()) != null) {
            intent.putExtra("multi_process_data", videoModel.m35517vf().toString());
        }
        if (videoModel != null) {
            intent.putExtra("video_is_auto_play", videoModel.f34336dt);
            C8826qa.m41136vf("videoDataModel", "videoDataModel=" + videoModel.m35517vf().toString());
        }
        if (videoModel != null || z) {
            try {
                if (videoModel != null) {
                    i = (int) ((videoModel.f34338mj / videoModel.f34337i) * 100.0f);
                } else {
                    C7966vf c7966vf = new C7966vf();
                    c7966vf.f34338mj = 100L;
                    c7966vf.f34340vf = true;
                    c7966vf.f34336dt = C11136po.m54493e(c7088k);
                    intent.putExtra("multi_process_data", c7966vf.m35517vf().toString());
                    i = 100;
                }
                if (c7088k.m28215gb() == 0) {
                    intent.setComponent(new ComponentName(context, (Class<?>) TTVideoScrollWebPageActivity.class));
                } else {
                    if (c7088k.m28215gb() <= 0 || i <= c7088k.m28215gb() || !C11136po.m54493e(c7088k)) {
                        return;
                    }
                    intent.setComponent(new ComponentName(context, (Class<?>) TTVideoScrollWebPageActivity.class));
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m44721vf(Context context, String str, C7088k c7088k, int i, String str2, Intent intent) {
        if (!new C8613t(context, c7088k).m39920dt(false)) {
            c7088k.m28395t(true);
        }
        intent.putExtra("url", str);
        intent.putExtra("gecko_id", c7088k.mo28389t());
        intent.putExtra("title", c7088k.mo28422v_());
        intent.putExtra(PluginConstants.KEY_SDK_VERSION, C9414td.f41929dt);
        intent.putExtra(MediationConstant.EXTRA_ADID, c7088k.mo28171dt());
        intent.putExtra("log_extra", c7088k.mo28488w_());
        intent.putExtra(C4582g.a.f12064p, c7088k.m28385su() == null ? null : c7088k.m28385su().m28759vf());
        intent.putExtra("event_tag", str2);
        intent.putExtra("landing_page_source", i);
        intent.putExtra("is_outer_click", true);
        intent.putExtra("get_phone_num_status", c7088k.mo28301mj());
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        C11136po.m54564vf(intent, c7088k);
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m44722vf(Context context, C7088k c7088k, int i, String str, String str2) {
        try {
            Intent intent = new Intent(context, (Class<?>) TTNativePageActivity.class);
            intent.putExtra("is_replace_dialog", true);
            m44721vf(context, (String) null, c7088k, i, str, intent);
            if (C7088k.m28108t(c7088k) && !TextUtils.isEmpty(str2)) {
                intent.putExtra("multi_process_data", str2);
            }
            return C8805a.m40974vf(context, intent, null);
        } catch (Throwable unused) {
            return false;
        }
    }
}
