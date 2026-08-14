package p007cj.mobile.p015wm.common;

import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;

/* JADX INFO: loaded from: classes.dex */
public interface WMAdActListener {
    void adOnActivityResult(int i, int i2, Intent intent);

    void adOnConfigurationChanged(Configuration configuration);

    boolean adOnKeyDown(int i, KeyEvent keyEvent);

    Resources getAdResources();

    void onAdCreate(Bundle bundle);

    void onAdDestroy();

    void onAdPause();

    void onAdRestart();

    void onAdResume();

    void onAdStart();

    void onAdStop();
}
