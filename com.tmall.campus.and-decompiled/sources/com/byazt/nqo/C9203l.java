package com.byazt.nqo;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.byazt.p505ln.C8832w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.nqo.l */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 892, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public final class C9203l {

    /* JADX INFO: renamed from: vf */
    public static final int[] f40947vf = new int[2];

    /* JADX INFO: renamed from: vf */
    public static void m43362vf(JSONObject jSONObject, View view, int i, boolean z) {
        if (jSONObject == null || view == null) {
            return;
        }
        try {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) parent;
                jSONObject.put("container_class", viewGroup.getClass().getName());
                jSONObject.put("container_width_height", viewGroup.getWidth() + " X " + viewGroup.getHeight());
            }
            int[] iArr = f40947vf;
            int i2 = 0;
            iArr[0] = 0;
            iArr[1] = 0;
            view.getLocationOnScreen(iArr);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("left", iArr[0]);
            jSONObject2.put("top", iArr[1]);
            jSONObject2.put("right", iArr[0] + view.getWidth());
            jSONObject2.put("bottom", iArr[1] + view.getHeight());
            jSONObject.put("screen_rect", jSONObject2.toString());
            if (z) {
                StringBuilder sb = new StringBuilder();
                View view2 = view;
                while (view2 != null) {
                    int i3 = i2 + 1;
                    if (i2 >= i) {
                        break;
                    }
                    if (sb.length() > 0) {
                        sb.append(" > ");
                    }
                    sb.append(view2.getClass().getName());
                    Object parent2 = view2.getParent();
                    view2 = parent2 instanceof View ? (View) parent2 : null;
                    i2 = i3;
                }
                if (sb.length() > 0) {
                    jSONObject.put("view_tree_path", sb.toString());
                    jSONObject.put("view_tree_path_hash", C8832w.m41168a(sb.toString()));
                } else {
                    jSONObject.put("view_tree_path", TextNode.PADDING_TEXT);
                    jSONObject.put("view_tree_path_hash", TextNode.PADDING_TEXT);
                }
                C9201g.m43329vf(jSONObject, view, i);
                return;
            }
            jSONObject.put("view_tree_path", TextNode.PADDING_TEXT);
            jSONObject.put("view_tree_path_hash", TextNode.PADDING_TEXT);
        } catch (Throwable unused) {
        }
    }
}
