package p007cj.mobile.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public class LoadingDialog extends Dialog {
    public ImageView imageView;

    /* JADX INFO: renamed from: v */
    public View f2699v;

    public LoadingDialog(@NonNull Context context) {
        super(context, C1244R.style.CJStyle_Dialog);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C1244R.layout.ly_dialog_loading);
        setCanceledOnTouchOutside(false);
        this.imageView = (ImageView) findViewById(C1244R.id.iv_loading);
        View viewFindViewById = findViewById(C1244R.id.v_bg);
        this.f2699v = viewFindViewById;
        viewFindViewById.getBackground().setAlpha(MediaPlayer.MEDIA_PLAYER_OPTION_NETWORK_TRY_COUNT);
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setDuration(1000L);
        rotateAnimation.setRepeatCount(100);
        this.imageView.startAnimation(rotateAnimation);
    }
}
