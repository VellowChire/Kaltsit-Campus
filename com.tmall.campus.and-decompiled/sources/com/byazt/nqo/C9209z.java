package com.byazt.nqo;

import android.app.Activity;
import android.content.Context;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11144vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.pangle.wrapper.PluginActivityWrapper;
import com.bytedance.pangle.wrapper.PluginApplicationWrapper;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.nqo.z */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 892, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public final class C9209z {
    /* JADX INFO: renamed from: vf */
    public static Object m43435vf(Context context) {
        Object obj;
        if (context != null) {
            try {
                if (context.getClass() == PluginActivityWrapper.class) {
                    obj = ((PluginActivityWrapper) context).mOriginActivity;
                } else {
                    obj = context.getClass() == PluginApplicationWrapper.class ? ((PluginApplicationWrapper) context).mOriginApplication : null;
                }
                if (obj != null) {
                    return obj;
                }
            } catch (Throwable unused) {
            }
        }
        return context;
    }

    /* JADX INFO: renamed from: vf */
    public static void m43437vf(JSONObject jSONObject, Activity activity) {
        if (jSONObject == null) {
            return;
        }
        try {
            if (activity == null) {
                C11144vf c11144vfM44932t = C9420y.m44864qa().m44932t();
                WeakReference<Activity> weakReferenceM54665vf = c11144vfM44932t != null ? c11144vfM44932t.m54665vf() : null;
                Activity activity2 = weakReferenceM54665vf != null ? weakReferenceM54665vf.get() : null;
                if (activity2 == null) {
                    return;
                }
                m43436vf(activity2, jSONObject);
                return;
            }
            m43436vf(activity, jSONObject);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m43436vf(Activity activity, JSONObject jSONObject) {
        try {
            m43435vf(activity);
            String strM43312w = C9199dt.m43312w();
            Object string = TextNode.PADDING_TEXT;
            if (strM43312w == null || strM43312w.isEmpty()) {
                strM43312w = TextNode.PADDING_TEXT;
            }
            jSONObject.put("t_name", strM43312w);
            CharSequence title = activity.getTitle();
            if (title != null) {
                string = title.toString();
            }
            jSONObject.put("top_page_title", string);
            jSONObject.put("has_window_focus", activity.hasWindowFocus());
            jSONObject.put("top_page_name", activity.getClass().getName());
        } catch (Throwable unused) {
        }
    }
}
