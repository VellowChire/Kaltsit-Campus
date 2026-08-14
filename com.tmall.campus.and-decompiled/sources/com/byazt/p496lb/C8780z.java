package com.byazt.p496lb;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.byazt.p265ar.C7045vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p758wy.DynamicBaseWidget;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.lb.z */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 75, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public class C8780z extends AbstractC8766dt {
    public C8780z(View view, C7045vf c7045vf) {
        super(view, c7045vf);
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.setClipChildren(false);
            viewGroup.setClipToPadding(false);
            ViewGroup viewGroup2 = (ViewGroup) viewGroup.getParent();
            if (viewGroup2 == null || !(viewGroup2 instanceof DynamicBaseWidget)) {
                return;
            }
            viewGroup2.setClipChildren(false);
            viewGroup2.setClipToPadding(false);
            ViewGroup viewGroup3 = (ViewGroup) viewGroup2.getParent();
            if (viewGroup3 == null || !(viewGroup3 instanceof DynamicBaseWidget)) {
                return;
            }
            viewGroup3.setClipChildren(false);
            viewGroup3.setClipToPadding(false);
        }
    }

    @Override // com.byazt.p496lb.AbstractC8766dt
    /* JADX INFO: renamed from: vf */
    public List<ObjectAnimator> mo40758vf() {
        float f;
        float fM27240z = (float) this.f38888a.m27240z();
        float fM27219l = (float) this.f38888a.m27219l();
        String strM27224qa = this.f38888a.m27224qa();
        float f2 = 1.0f;
        if (AtomString.ATOM_EXT_reverse.equals(strM27224qa) || "alternate-reverse".equals(strM27224qa)) {
            f = 1.0f;
        } else {
            f = fM27219l;
            fM27219l = 1.0f;
            f2 = fM27240z;
            fM27240z = 1.0f;
        }
        this.f38890t.setTag(2097610710, this.f38888a.m27199a());
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f38890t, "scaleX", fM27240z, f2).setDuration((int) (this.f38888a.m27209fo() * 1000.0d));
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.f38890t, "scaleY", fM27219l, f).setDuration((int) (this.f38888a.m27209fo() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(m40757vf(duration));
        arrayList.add(m40757vf(duration2));
        return arrayList;
    }
}
