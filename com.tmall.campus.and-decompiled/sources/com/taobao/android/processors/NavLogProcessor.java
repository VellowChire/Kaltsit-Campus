package com.taobao.android.processors;

import android.content.Intent;
import android.net.Uri;
import com.ali.user.open.tbauth.TbAuthConstants;
import com.taobao.android.nav.NavContext;
import com.taobao.android.nav.NavProcessor;

/* JADX INFO: loaded from: classes6.dex */
public class NavLogProcessor implements NavProcessor {
    private static final String NAV_LOG_KEY = "nav_log_by_report";

    @Override // com.taobao.android.nav.NavProcessor
    public boolean skip() {
        return false;
    }

    @Override // com.taobao.android.nav.NavProcessor
    public boolean process(Intent intent, NavContext navContext) {
        Uri data = intent.getData();
        if (data == null || !data.toString().contains(NAV_LOG_KEY)) {
            return true;
        }
        data.getQueryParameter(TbAuthConstants.f4322IP);
        data.getQueryParameter("port");
        data.getQueryParameter("id");
        return false;
    }

    @Override // com.taobao.android.nav.NavProcessor
    public String name() {
        return "NavLogProcessor";
    }
}
