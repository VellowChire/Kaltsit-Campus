package com.taobao.android.processors;

import android.content.Intent;
import com.taobao.analysis.scene.SceneIdentifier;
import com.taobao.android.nav.Nav;
import com.taobao.android.nav.NavContext;
import com.taobao.android.nav.NavProcessor;

/* JADX INFO: loaded from: classes6.dex */
public class WelcomeProcessor implements NavProcessor {
    @Override // com.taobao.android.nav.NavProcessor
    public boolean skip() {
        return Nav.hasWelcome();
    }

    @Override // com.taobao.android.nav.NavProcessor
    public boolean process(Intent intent, NavContext navContext) {
        if (!isComponentSatisfied(intent)) {
            return true;
        }
        intent.setFlags(intent.getFlags() | 71303168);
        return true;
    }

    private static boolean isComponentSatisfied(Intent intent) {
        return intent.getComponent() != null && SceneIdentifier.PAGE_WELCOME.equals(intent.getComponent().getClassName());
    }

    @Override // com.taobao.android.nav.NavProcessor
    public String name() {
        return "WelcomeProcessor";
    }
}
