package com.byazt.p556ny;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.byazt.p365ff.C7768vf;
import com.byazt.p505ln.C8819lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p743wj.InterfaceC10458vf;
import com.byazt.p754wu.AbstractC10553vf;

/* JADX INFO: renamed from: com.byazt.ny.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1189, 16})
public class C9260vf extends AbstractC10553vf {
    public C9260vf(Context context) {
        super(context);
    }

    @Override // com.byazt.p754wu.AbstractC10553vf
    /* JADX INFO: renamed from: z */
    public String mo43687z(String str) {
        str.hashCode();
        switch (str) {
            case "unmuted":
                return "tt_ugen_unmuted";
            case "back":
                return "tt_ugen_back";
            case "logo":
                return "tt_ugen_logo";
            case "close":
                return "tt_ugen_close";
            case "muted":
                return "tt_ugen_muted";
            default:
                return "";
        }
    }

    @Override // com.byazt.p365ff.C7767a
    /* JADX INFO: renamed from: vf */
    public void mo34216vf(final ImageView imageView, String str) {
        C8819lg.m41043vf(this.f35222a, str, new InterfaceC10458vf<Bitmap>() { // from class: com.byazt.ny.vf.1
            @Override // com.byazt.p743wj.InterfaceC10458vf
            /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo26956vf(Bitmap bitmap) {
                imageView.setImageDrawable(C7768vf.m34222vf(bitmap));
            }
        }, 160);
    }
}
