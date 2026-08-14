package com.taobao.android.processors;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.taobao.android.nav.Nav;
import com.taobao.android.nav.NavContext;
import com.taobao.android.nav.NavProcessor;

/* JADX INFO: loaded from: classes6.dex */
public class ExtraReferrerProcessor implements NavProcessor {
    @Override // com.taobao.android.nav.NavProcessor
    public boolean skip() {
        return false;
    }

    @Override // com.taobao.android.nav.NavProcessor
    public String name() {
        return "ExtraReferrerProcessor";
    }

    @Override // com.taobao.android.nav.NavProcessor
    public boolean process(Intent intent, NavContext navContext) {
        Context context = navContext.getContext();
        if (context instanceof Activity) {
            Intent intent2 = ((Activity) context).getIntent();
            if (intent2 == null) {
                return true;
            }
            Uri data = intent2.getData();
            if (data != null) {
                intent.putExtra(Nav.KExtraReferrer, data.toString());
                return true;
            }
            ComponentName component = intent2.getComponent();
            if (component != null) {
                intent.putExtra(Nav.KExtraReferrer, new Intent().setComponent(component).toUri(0));
                return true;
            }
            intent.putExtra(Nav.KExtraReferrer, intent2.toUri(0));
            return true;
        }
        intent.putExtra(Nav.KExtraReferrer, context.getPackageName());
        return true;
    }
}
