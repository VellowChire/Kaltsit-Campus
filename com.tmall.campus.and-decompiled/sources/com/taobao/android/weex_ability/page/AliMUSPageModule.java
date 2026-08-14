package com.taobao.android.weex_ability.page;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.taobao.android.weex_framework.MUSDKInstance;
import com.taobao.android.weex_framework.module.MUSModule;
import com.taobao.android.weex_framework.p1469ui.MUSMethod;

/* JADX INFO: loaded from: classes6.dex */
public class AliMUSPageModule extends MUSModule {
    public static final String NAME = "muisepage";

    public AliMUSPageModule(String str, MUSDKInstance mUSDKInstance) {
        super(str, mUSDKInstance);
    }

    @MUSMethod(uiThread = true)
    public void downgrade() {
        Fragment fragmentFindFragmentByTag;
        Activity activity = (Activity) getInstance().getUIContext();
        if ((activity instanceof FragmentActivity) && (fragmentFindFragmentByTag = ((FragmentActivity) activity).getSupportFragmentManager().findFragmentByTag("ali_mus_fragment_tag")) != null && (fragmentFindFragmentByTag instanceof MUSPageFragment)) {
            ((MUSPageFragment) fragmentFindFragmentByTag).downgrade();
        }
    }
}
