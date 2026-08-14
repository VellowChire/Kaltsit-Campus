package p007cj.mobile.p015wm.common.Ilistener;

import android.view.View;
import p007cj.mobile.p015wm.common.Ibase.XAdBaseListener;

/* JADX INFO: loaded from: classes.dex */
public interface XAdNativeExpressListener extends XAdBaseListener {
    void onADIsVideo(boolean z);

    void onAdClose();

    void onRenderFailed(String str);

    void onRenderSuccess(View view, int i, int i2);
}
