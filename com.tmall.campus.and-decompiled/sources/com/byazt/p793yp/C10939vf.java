package com.byazt.p793yp;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import com.byazt.enb.AbstractC7655vf;
import com.byazt.p271az.C7088k;
import com.byazt.p369fl.C7795t;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p575oy.C9416vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p726vr.UpieImageView;
import com.byazt.wwl.C10582vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.yp.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AVG_VIDEO_BUFFER_LENGTH, 16})
public class C10939vf extends AbstractViewOnTouchListenerC8137t<UpieImageView> {

    /* JADX INFO: renamed from: lz */
    public boolean f49811lz;

    /* JADX INFO: renamed from: vf */
    public ImageView.ScaleType f49812vf;

    public C10939vf(Context context) {
        super(context);
        this.f49812vf = ImageView.ScaleType.FIT_XY;
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: mj, reason: merged with bridge method [inline-methods] */
    public UpieImageView mo29260vf() {
        return new UpieImageView(this.f35222a, null, null, null);
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: vf */
    public void mo27549vf(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        super.mo27549vf(str, str2);
        str.hashCode();
        switch (str) {
            case "scaleMode":
            case "scaleType":
                this.f49812vf = m53404z(str2);
                break;
            case "isBgGaussianBlur":
                this.f49811lz = C7795t.m34324vf(str2, false);
                break;
        }
    }

    /* JADX INFO: renamed from: z */
    private ImageView.ScaleType m53404z(String str) {
        ImageView.ScaleType scaleType;
        scaleType = ImageView.ScaleType.FIT_XY;
        str.hashCode();
        switch (str) {
            case "center":
                return ImageView.ScaleType.CENTER;
            case "fitEnd":
                return ImageView.ScaleType.FIT_END;
            case "fitStart":
                return ImageView.ScaleType.FIT_START;
            case "centerInside":
                return ImageView.ScaleType.CENTER_INSIDE;
            case "fit":
            case "fitCenter":
                return ImageView.ScaleType.FIT_CENTER;
            case "crop":
            case "centerCrop":
                return ImageView.ScaleType.CENTER_CROP;
            case "fill":
            case "fitXY":
            default:
                return scaleType;
        }
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: a */
    public void mo27545a() {
        super.mo27545a();
        C7088k c7088kM44827vf = C9416vf.m44827vf(this.f35242dt);
        if (c7088kM44827vf != null) {
            ((UpieImageView) this.f35261i).m50599vf(C10582vf.m51638vf(c7088kM44827vf, this.f35242dt), AbstractC7655vf.m33171vf(c7088kM44827vf), C10582vf.m51631fo(c7088kM44827vf));
            ((UpieImageView) this.f35261i).setScaleType(this.f49812vf);
        }
    }
}
