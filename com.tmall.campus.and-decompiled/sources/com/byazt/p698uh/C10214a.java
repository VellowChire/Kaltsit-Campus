package com.byazt.p698uh;

import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.byazt.p271az.C7088k;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.uh.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_OPENED_TIME, 63})
public class C10214a extends AbstractC10217vf {
    public C10214a() {
    }

    public C10214a(C7088k c7088k, Context context) {
        this.f46204vf = c7088k;
        this.f46201a = context;
    }

    @Override // com.byazt.p698uh.AbstractC10217vf
    /* JADX INFO: renamed from: vf */
    public int mo36836vf(Map<String, Object> map, C10216t c10216t) {
        return !m49861a(this.f46202dt) ? 1 : 0;
    }

    /* JADX INFO: renamed from: a */
    public boolean m49861a(View view) {
        if (view != null && this.f46204vf != null) {
            String strValueOf = String.valueOf(view.getTag(2097610717));
            if (view.getTag(2097610717) != null && !TextUtils.isEmpty(strValueOf)) {
                if ("click".equals(strValueOf)) {
                    return this.f46203t.m27899y();
                }
                return true;
            }
            Context context = this.f46201a;
            if (context == null) {
                context = C9390c.getContext();
            }
            if (m49862vf(view, context)) {
                return this.f46204vf.m28314my() != 1 || this.f46203t.m27899y();
            }
            if (this.f46204vf.m28223gq() == 1 && !this.f46203t.m27899y()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m49862vf(View view, Context context) {
        int id = view.getId();
        List<Integer> listM27870h = this.f46203t.m27870h();
        if (listM27870h != null && listM27870h.size() == 0) {
            listM27870h.add(2114387830);
            listM27870h.add(2114387864);
            listM27870h.add(2114387633);
            listM27870h.add(2114387466);
            listM27870h.add(2114387468);
            listM27870h.add(2114387962);
            listM27870h.add(2114387625);
        }
        return listM27870h != null && listM27870h.contains(Integer.valueOf(id));
    }

    /* JADX INFO: renamed from: vf */
    public boolean m49863vf(View view, Point point) {
        int i;
        int i2;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                View childAt = viewGroup.getChildAt(i3);
                Context context = this.f46201a;
                if (context == null) {
                    context = C9390c.getContext();
                }
                if (m49862vf(childAt, context)) {
                    int[] iArr = new int[2];
                    childAt.getLocationOnScreen(iArr);
                    int i4 = point.x;
                    int i5 = iArr[0];
                    return i4 >= i5 && i4 <= i5 + childAt.getWidth() && (i = point.y) >= (i2 = iArr[1]) && i <= i2 + childAt.getHeight();
                }
                if (m49863vf(childAt, point)) {
                    return true;
                }
            }
        }
        return false;
    }
}
