package p007cj.mobile;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.taobao.android.weex_framework.util.AtomString;
import p007cj.mobile.adsdk.lib.utils.dev.ScreenUtils;

/* JADX INFO: loaded from: classes.dex */
public final class _cb {
    /* JADX INFO: renamed from: _a */
    public static boolean m502_a(Context context) {
        if ((context.getResources().getConfiguration().screenLayout & 15) >= 3) {
            return true;
        }
        int screenRealWidth = ScreenUtils.getScreenRealWidth(context);
        int screenRealHeight = ScreenUtils.getScreenRealHeight(context);
        Display defaultDisplay = ((WindowManager) context.getSystemService(AtomString.ATOM_EXT_window)).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        if (screenRealWidth <= 0 || screenRealHeight == 0) {
            screenRealWidth = displayMetrics.widthPixels;
            screenRealHeight = displayMetrics.heightPixels;
        }
        return Math.sqrt(Math.pow((double) (((float) screenRealHeight) / displayMetrics.ydpi), 2.0d) + Math.pow((double) (((float) screenRealWidth) / displayMetrics.xdpi), 2.0d)) >= 7.0d;
    }
}
