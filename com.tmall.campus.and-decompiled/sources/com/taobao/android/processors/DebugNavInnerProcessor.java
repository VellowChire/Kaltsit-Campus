package com.taobao.android.processors;

import android.content.Intent;
import android.widget.Toast;
import com.taobao.android.nav.NavContext;
import com.taobao.android.nav.NavProcessor;

/* JADX INFO: loaded from: classes6.dex */
public class DebugNavInnerProcessor implements NavProcessor {
    @Override // com.taobao.android.nav.NavProcessor
    public boolean skip() {
        return true;
    }

    @Override // com.taobao.android.nav.NavProcessor
    public boolean process(Intent intent, NavContext navContext) {
        String string;
        if (intent.getData() != null && (string = intent.getData().toString()) != null && string.length() > 5120) {
            Toast.makeText(navContext.getContext(), "Your url : " + string + " is too large which may cause Exception, plz check it!", 1).show();
        }
        return true;
    }

    @Override // com.taobao.android.nav.NavProcessor
    public String name() {
        return "DebugNavInnerProcessor";
    }
}
