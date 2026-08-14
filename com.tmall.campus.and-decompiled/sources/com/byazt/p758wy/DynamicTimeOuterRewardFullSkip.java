package com.byazt.p758wy;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.byazt.p265ar.C7047y;
import com.byazt.p454ja.InterfaceC8492t;
import com.byazt.p505ln.C8819lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p743wj.InterfaceC10458vf;
import com.byazt.p823zt.C11193dt;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 65, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_RENDER_STALL_THRESHOLD})
public class DynamicTimeOuterRewardFullSkip extends DynamicBaseWidgetImp implements InterfaceC8492t {

    /* JADX INFO: renamed from: vf */
    public boolean f48316vf;

    public DynamicTimeOuterRewardFullSkip(Context context, DynamicRootView dynamicRootView, C7047y c7047y) {
        super(context, dynamicRootView, c7047y);
        if (dynamicRootView.getRenderRequest() != null) {
            this.f48316vf = dynamicRootView.getRenderRequest().m52004lg();
        }
        this.f48223mj = this.f48230y;
        ImageView imageView = new ImageView(context);
        this.f48222lg = imageView;
        imageView.setTag(Integer.valueOf(getClickArea()));
        addView(this.f48222lg, getWidgetLayoutParams());
        dynamicRootView.setTimeOutListener(this);
        if (dynamicRootView.getRenderRequest() == null || dynamicRootView.getRenderRequest().m52012td()) {
            return;
        }
        this.f48222lg.setVisibility(8);
        setVisibility(8);
    }

    @Override // com.byazt.p758wy.DynamicBaseWidgetImp, com.byazt.p758wy.InterfaceC10624dt
    /* JADX INFO: renamed from: y */
    public boolean mo51708y() {
        super.mo51708y();
        ((ImageView) this.f48222lg).setScaleType(ImageView.ScaleType.CENTER_CROP);
        Drawable drawableM54929vf = C11193dt.m54929vf(getContext(), this.f48221l);
        if (drawableM54929vf != null) {
            ((ImageView) this.f48222lg).setBackground(drawableM54929vf);
        }
        if (this.f48316vf) {
            C8819lg.m41042vf(getContext(), "tt_close_btn", (ImageView) this.f48222lg, 320);
        } else {
            C8819lg.m41043vf(getContext(), "tt_skip_btn", new InterfaceC10458vf<Bitmap>() { // from class: com.byazt.wy.DynamicTimeOuterRewardFullSkip.1
                @Override // com.byazt.p743wj.InterfaceC10458vf
                /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo26956vf(Bitmap bitmap) {
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(DynamicTimeOuterRewardFullSkip.this.getContext().getResources(), bitmap);
                    bitmapDrawable.setAutoMirrored(true);
                    ((ImageView) DynamicTimeOuterRewardFullSkip.this.f48222lg).setImageDrawable(bitmapDrawable);
                }
            }, 320);
        }
        setVisibility(8);
        return true;
    }

    @Override // com.byazt.p454ja.InterfaceC8492t
    /* JADX INFO: renamed from: vf */
    public void mo38847vf(CharSequence charSequence, boolean z, int i, boolean z2) {
        int i2 = 0;
        if (!z && !z2) {
            i2 = 8;
        }
        setVisibility(i2);
    }
}
