package com.byazt.p293c;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import com.byazt.p505ln.C8826qa;
import com.byazt.p599q.C9546vf;
import com.byazt.p620r.C9692a;
import com.byazt.p620r.C9693dt;
import com.byazt.p620r.C9695mj;
import com.byazt.p620r.C9696t;
import com.byazt.p669t.InterfaceC10081dt;
import com.byazt.p669t.InterfaceC10086ju;
import com.byazt.p669t.InterfaceC10087l;
import com.byazt.p675tg.InterfaceC10114vf;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 527, 801})
public class JumpUnknownSourceActivity extends Activity {

    /* JADX INFO: renamed from: a */
    public Intent f30791a;

    /* JADX INFO: renamed from: dt */
    public int f30792dt;

    /* JADX INFO: renamed from: i */
    public JSONObject f30793i;

    /* JADX INFO: renamed from: t */
    @Nullable
    public Intent f30794t;

    /* JADX INFO: renamed from: vf */
    public InterfaceC10087l f30795vf;

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        C9695mj.m46441vf().m46445vf(this);
    }

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        m30661vf();
        C9695mj.m46441vf().m46445vf(this);
    }

    /* JADX INFO: renamed from: vf */
    private void m30661vf() {
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.alpha = 0.0f;
        window.setAttributes(attributes);
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        Intent intent = getIntent();
        this.f30791a = intent;
        if (intent != null) {
            this.f30794t = (Intent) intent.getParcelableExtra(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
            this.f30792dt = intent.getIntExtra("id", -1);
            try {
                this.f30793i = new JSONObject(intent.getStringExtra(WeexContainerFragment.KEY_CONFIG));
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }
        if (this.f30793i == null) {
            C9696t.m46478vf((Activity) this);
            return;
        }
        m30658a();
        InterfaceC10087l interfaceC10087l = this.f30795vf;
        if (interfaceC10087l != null && !interfaceC10087l.mo45775a()) {
            this.f30795vf.mo45776vf();
        } else if (this.f30795vf == null) {
            finish();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m30658a() {
        if (this.f30795vf != null || this.f30791a == null) {
            return;
        }
        try {
            InterfaceC10081dt interfaceC10081dtM46297a = C9693dt.m46296z().m46297a();
            InterfaceC10086ju interfaceC10086juMo47796vf = interfaceC10081dtM46297a != null ? interfaceC10081dtM46297a.mo47796vf(this) : null;
            if (interfaceC10086juMo47796vf == null) {
                interfaceC10086juMo47796vf = new C9546vf(this);
            }
            String strOptString = this.f30793i.optString("jump_unknown_source_tips");
            if (TextUtils.isEmpty(strOptString)) {
                strOptString = "提示";
            }
            interfaceC10086juMo47796vf.mo45771vf((CharSequence) "提示").mo45773vf(strOptString).mo45772vf("确定", new DialogInterface.OnClickListener() { // from class: com.byazt.c.JumpUnknownSourceActivity.3
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    JumpUnknownSourceActivity jumpUnknownSourceActivity = JumpUnknownSourceActivity.this;
                    if (C9692a.m46271vf(jumpUnknownSourceActivity, jumpUnknownSourceActivity.f30794t, JumpUnknownSourceActivity.this.f30792dt, JumpUnknownSourceActivity.this.f30793i)) {
                        C9692a.m46256t(JumpUnknownSourceActivity.this.f30792dt, JumpUnknownSourceActivity.this.f30793i);
                    } else {
                        JumpUnknownSourceActivity jumpUnknownSourceActivity2 = JumpUnknownSourceActivity.this;
                        C9692a.m46273vf((Context) jumpUnknownSourceActivity2, jumpUnknownSourceActivity2.f30794t, true);
                    }
                    C9692a.m46263vf(JumpUnknownSourceActivity.this.f30792dt, JumpUnknownSourceActivity.this.f30793i);
                    JumpUnknownSourceActivity.this.finish();
                }
            }).mo45769a("取消", new DialogInterface.OnClickListener() { // from class: com.byazt.c.JumpUnknownSourceActivity.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    if (JumpUnknownSourceActivity.this.f30794t != null) {
                        JumpUnknownSourceActivity jumpUnknownSourceActivity = JumpUnknownSourceActivity.this;
                        C9692a.m46273vf((Context) jumpUnknownSourceActivity, jumpUnknownSourceActivity.f30794t, true);
                    }
                    C9692a.m46248a(JumpUnknownSourceActivity.this.f30792dt, JumpUnknownSourceActivity.this.f30793i);
                    JumpUnknownSourceActivity.this.finish();
                }
            }).mo45770vf(new DialogInterface.OnCancelListener() { // from class: com.byazt.c.JumpUnknownSourceActivity.1
                @Override // android.content.DialogInterface.OnCancelListener
                public void onCancel(DialogInterface dialogInterface) {
                    if (JumpUnknownSourceActivity.this.f30794t != null) {
                        JumpUnknownSourceActivity jumpUnknownSourceActivity = JumpUnknownSourceActivity.this;
                        C9692a.m46273vf((Context) jumpUnknownSourceActivity, jumpUnknownSourceActivity.f30794t, true);
                    }
                    C9692a.m46248a(JumpUnknownSourceActivity.this.f30792dt, JumpUnknownSourceActivity.this.f30793i);
                    JumpUnknownSourceActivity.this.finish();
                }
            }).mo47800vf(false);
            this.f30795vf = interfaceC10086juMo47796vf.mo45774vf();
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }
}
