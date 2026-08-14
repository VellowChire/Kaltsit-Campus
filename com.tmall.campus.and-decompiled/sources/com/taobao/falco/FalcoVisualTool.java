package com.taobao.falco;

import android.annotation.TargetApi;
import android.app.Activity;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.core.internal.view.SupportMenu;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_framework.util.AtomString;

/* JADX INFO: loaded from: classes6.dex */
public class FalcoVisualTool {
    public static TextView mTextView;
    public static WindowManager mWindowManager;

    @TargetApi(19)
    public static void showTips(Activity activity, String str) {
        TextView textView;
        if (activity == null) {
            return;
        }
        try {
            if (mWindowManager != null && (textView = mTextView) != null && textView.isAttachedToWindow()) {
                mWindowManager.removeView(mTextView);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        mWindowManager = (WindowManager) activity.getSystemService(AtomString.ATOM_EXT_window);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 1003, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CURRENT_DOWNLOAD_INDEX, -3);
        layoutParams.gravity = 51;
        layoutParams.x = 0;
        layoutParams.y = 500;
        layoutParams.token = activity.getWindow().getDecorView().getWindowToken();
        TextView textView2 = new TextView(activity);
        mTextView = textView2;
        textView2.setTextSize(15.0f);
        mTextView.setTextColor(SupportMenu.CATEGORY_MASK);
        mTextView.setText(str);
        mWindowManager.addView(mTextView, layoutParams);
    }
}
