package com.byazt.p455jb;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.byazt.p295cb.C7321l;
import com.byazt.p390gk.C7985t;
import com.byazt.p533my.C9037y;
import com.byazt.p620r.C9696t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.p1449ss.android.downloadlib.activity.TTDelegateActivity;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1688, 1689})
public class JumpKllkActivity extends TTDelegateActivity {
    @Override // com.p1449ss.android.downloadlib.activity.TTDelegateActivity
    /* JADX INFO: renamed from: vf */
    public void mo38849vf() {
        Intent intent = getIntent();
        if (getIntent() == null) {
            C7985t.m35686vf().m35690vf("handleIntent is null");
            C9696t.m46478vf((Activity) this);
            return;
        }
        String stringExtra = intent.getStringExtra("p");
        long longExtra = intent.getLongExtra("id", 0L);
        if (TextUtils.isEmpty(stringExtra) || longExtra == 0) {
            C7985t.m35686vf().m35690vf("getPackage or id is null");
            C9696t.m46478vf((Activity) this);
        }
        boolean booleanExtra = intent.getBooleanExtra("dl", false);
        String stringExtra2 = intent.getStringExtra("bk");
        if (booleanExtra & (!TextUtils.isEmpty(stringExtra2))) {
            C9037y.m42489vf((Context) this, stringExtra, longExtra, stringExtra2, true);
            C9696t.m46478vf((Activity) this);
            return;
        }
        int iOptInt = C7321l.m30801g().optInt("ab", 0);
        C9037y.m42490vf(this, stringExtra, longExtra, iOptInt == 1);
        if (iOptInt != 1) {
            C9696t.m46478vf((Activity) this);
        }
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        C9696t.m46478vf((Activity) this);
    }
}
