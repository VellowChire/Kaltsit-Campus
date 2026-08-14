package p007cj.mobile.listener;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public interface CJIconListener {
    void loadSuccess(View view);

    void onClick();

    void onClose();

    void onError(String str, String str2);

    void onShow();
}
