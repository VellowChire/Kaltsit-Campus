package com.byazt.p606qi;

import android.app.Dialog;
import android.content.Context;
import com.byazt.eoy.InterfaceC7667t;
import com.byazt.p271az.C7088k;
import com.byazt.p292bz.InterfaceC7306a;
import com.byazt.p292bz.InterfaceC7307vf;
import com.byazt.p334dt.C7555a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p753wt.C10552vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.qi.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC7306a
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_RENDER_STALL, 80})
public class C9603w implements InterfaceC7667t {

    /* JADX INFO: renamed from: a */
    @InterfaceC7307vf(m30656vf = "ad_dislike")
    public C7555a f43161a;

    /* JADX INFO: renamed from: dt */
    @InterfaceC7307vf(m30656vf = "material_meta")
    public C7088k f43162dt;

    /* JADX INFO: renamed from: t */
    @InterfaceC7307vf(m30656vf = AtomString.ATOM_EXT_context)
    public Context f43163t;

    /* JADX INFO: renamed from: vf */
    @InterfaceC7307vf(m30656vf = "outer_dislike")
    public Dialog f43164vf;

    @Override // com.byazt.eoy.InterfaceC7667t
    /* JADX INFO: renamed from: vf */
    public boolean mo33290vf(Map<String, Object> map, Map<String, Object> map2, C10552vf c10552vf) {
        Dialog dialog = this.f43164vf;
        if (dialog != null) {
            dialog.show();
            c10552vf.m51536vf(map2);
            return true;
        }
        C7555a c7555a = this.f43161a;
        if (c7555a != null) {
            c7555a.showDislikeDialog();
            c10552vf.m51536vf(map2);
            return true;
        }
        TTDelegateActivity.m55485vf(this.f43163t, this.f43162dt);
        c10552vf.m51536vf(map2);
        return true;
    }
}
