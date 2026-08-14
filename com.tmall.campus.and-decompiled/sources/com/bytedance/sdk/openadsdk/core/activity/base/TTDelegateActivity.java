package com.bytedance.sdk.openadsdk.core.activity.base;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.anythink.core.common.p119f.C4582g;
import com.byazt.kmn.C8661a;
import com.byazt.mad.C8890a;
import com.byazt.orr.AbstractC9364w;
import com.byazt.orr.C9361i;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7119w;
import com.byazt.p334dt.C7555a;
import com.byazt.p364fe.C7763dt;
import com.byazt.p377fu.C7887t;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p468js.C8567dt;
import com.byazt.p505ln.C8805a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p549nr.BaseConstants;
import com.byazt.p562oh.C9291t;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9416vf;
import com.byazt.p575oy.C9420y;
import com.byazt.p587pl.C9488fo;
import com.byazt.p587pl.InterfaceC9492t;
import com.byazt.p610qo.C9619dt;
import com.byazt.p623rd.C9725ju;
import com.byazt.p623rd.InterfaceC9720dt;
import com.byazt.p634rp.InterfaceC9811ju;
import com.byazt.p662ss.InterfaceC10003mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import com.byazt.p703uo.AlertDialogC10238a;
import com.byazt.p703uo.AlertDialogC10239dt;
import com.byazt.p703uo.AlertDialogC10240fo;
import com.byazt.p703uo.AlertDialogC10241g;
import com.byazt.p703uo.AlertDialogC10243i;
import com.byazt.p703uo.AlertDialogC10244ju;
import com.byazt.p703uo.AlertDialogC10248qa;
import com.byazt.p703uo.AlertDialogC10249t;
import com.byazt.p703uo.AlertDialogC10250vf;
import com.byazt.p703uo.AlertDialogC10252y;
import com.byazt.p703uo.AlertDialogC10253z;
import com.byazt.p703uo.C10247mj;
import com.byazt.p721vl.InterfaceC10342vf;
import com.byazt.p759wz.C10635y;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11124i;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.C11145w;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.weex_framework.common.MUSConstants;
import java.util.ArrayList;
import java.util.function.Function;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class TTDelegateActivity extends Activity {

    /* JADX INFO: renamed from: cz */
    private static String f52031cz;

    /* JADX INFO: renamed from: jq */
    private static String f52032jq;

    /* JADX INFO: renamed from: qa */
    private static InterfaceC10003mj f52033qa;

    /* JADX INFO: renamed from: vf */
    public static C7088k f52034vf;

    /* JADX INFO: renamed from: a */
    private Intent f52035a;

    /* JADX INFO: renamed from: dt */
    private C7555a f52036dt;

    /* JADX INFO: renamed from: fo */
    private Activity f52037fo;

    /* JADX INFO: renamed from: g */
    private AlertDialogC10252y f52038g;

    /* JADX INFO: renamed from: h */
    private AlertDialogC10241g f52039h;

    /* JADX INFO: renamed from: i */
    private AlertDialogC10240fo f52040i;

    /* JADX INFO: renamed from: ju */
    private AlertDialogC10253z f52041ju;

    /* JADX INFO: renamed from: l */
    private AlertDialogC10238a f52042l;

    /* JADX INFO: renamed from: lg */
    private AlertDialogC10248qa f52043lg;

    /* JADX INFO: renamed from: mj */
    private AlertDialogC10243i f52044mj;

    /* JADX INFO: renamed from: t */
    private AlertDialog f52045t;

    /* JADX INFO: renamed from: w */
    private AlertDialogC10239dt f52046w;

    /* JADX INFO: renamed from: y */
    private Dialog f52047y;

    /* JADX INFO: renamed from: z */
    private AlertDialogC10249t f52048z;

    /* JADX INFO: renamed from: vf */
    public static void m55508vf(String str, String[] strArr) {
        Intent intent = new Intent(C9390c.getContext(), (Class<?>) TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("type", 4);
        intent.putExtra("permission_id_key", str);
        intent.putExtra("permission_content_key", strArr);
        if (C9390c.getContext() != null) {
            C8805a.m40974vf(C9390c.getContext(), intent, new C8805a.vf() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity.1
                @Override // com.byazt.p505ln.C8805a.vf
                /* JADX INFO: renamed from: vf */
                public void mo32159vf() {
                }

                @Override // com.byazt.p505ln.C8805a.vf
                /* JADX INFO: renamed from: vf */
                public void mo32160vf(Throwable th) {
                    C8826qa.m41126t("requestPermission->startActivity error :" + th.toString());
                }
            });
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m55490vf(Context context, String str, String str2, String str3) {
        if (context == null) {
            context = C9390c.getContext();
        }
        Intent intentM55481vf = m55481vf(context);
        intentM55481vf.putExtra("type", 3);
        intentM55481vf.putExtra("app_download_url", str);
        intentM55481vf.putExtra("dialog_title", str2);
        intentM55481vf.putExtra("dialog_content_key", str3);
        C8805a.m40974vf(context, intentM55481vf, null);
    }

    /* JADX INFO: renamed from: vf */
    private static Intent m55481vf(Context context) {
        Intent intent = new Intent(context, (Class<?>) TTDelegateActivity.class);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        return intent;
    }

    /* JADX INFO: renamed from: vf */
    public static void m55495vf(InterfaceC10003mj interfaceC10003mj) {
        f52033qa = interfaceC10003mj;
    }

    /* JADX INFO: renamed from: vf */
    public static void m55492vf(Context context, String str, String str2, String str3, InterfaceC10003mj interfaceC10003mj, C7088k c7088k) {
        try {
            f52034vf = c7088k;
            f52033qa = interfaceC10003mj;
            if (context == null) {
                context = C9390c.getContext();
            }
            Intent intentM55481vf = m55481vf(context);
            JSONObject jSONObject = new JSONObject(str3);
            intentM55481vf.putExtra("type", 7);
            intentM55481vf.putExtra("app_download_url", str);
            intentM55481vf.putExtra("dialog_app_manage_model", str2);
            if (c7088k != null) {
                intentM55481vf.putExtra("event_adId", c7088k.mo28171dt());
                intentM55481vf.putExtra("event_extInfo", c7088k.mo28488w_());
                intentM55481vf.putExtra("event_TAG", C11136po.m54473a(c7088k));
            }
            intentM55481vf.putExtra("dialog_title", jSONObject.optString("dialog_title"));
            intentM55481vf.putExtra("dialog_icon_url", jSONObject.optString("dialog_icon_url"));
            intentM55481vf.putExtra("dialog_app_description", jSONObject.optString("dialog_app_description"));
            intentM55481vf.putExtra("is_easy_dl_dialog_pop_up_style", jSONObject.optBoolean("is_easy_dl_dialog_pop_up_style"));
            C8805a.m40974vf(context, intentM55481vf, null);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m55491vf(Context context, String str, String str2, String str3, C7088k c7088k) {
        if (context == null) {
            try {
                context = C9390c.getContext();
            } catch (Exception e) {
                C8826qa.m41139vf(e);
                return;
            }
        }
        Intent intentM55481vf = m55481vf(context);
        JSONObject jSONObject = new JSONObject(str3);
        intentM55481vf.putExtra("type", 7);
        intentM55481vf.putExtra("app_download_url", str);
        intentM55481vf.putExtra("dialog_app_manage_model", str2);
        if (c7088k != null) {
            intentM55481vf.putExtra("event_adId", c7088k.mo28171dt());
            intentM55481vf.putExtra("event_extInfo", c7088k.mo28488w_());
            intentM55481vf.putExtra("event_TAG", C11136po.m54473a(c7088k));
        }
        intentM55481vf.putExtra("dialog_title", jSONObject.optString("dialog_title"));
        intentM55481vf.putExtra("dialog_icon_url", jSONObject.optString("dialog_icon_url"));
        intentM55481vf.putExtra("dialog_app_description", jSONObject.optString("dialog_app_description"));
        intentM55481vf.putExtra("is_easy_dl_dialog_pop_up_style", jSONObject.optBoolean("is_easy_dl_dialog_pop_up_style"));
        C8805a.m40974vf(context, intentM55481vf, null);
    }

    /* JADX INFO: renamed from: vf */
    public static void m55488vf(Context context, String str, String str2) {
        if (context == null) {
            context = C9390c.getContext();
        }
        Intent intentM55481vf = m55481vf(context);
        intentM55481vf.putExtra("type", 8);
        intentM55481vf.putExtra("app_download_url", str);
        intentM55481vf.putExtra("dialog_app_manage_model", str2);
        C8805a.m40974vf(context, intentM55481vf, null);
    }

    /* JADX INFO: renamed from: vf */
    public static void m55486vf(Context context, String str) {
        if (context == null) {
            context = C9390c.getContext();
        }
        Intent intentM55481vf = m55481vf(context);
        intentM55481vf.putExtra("type", 10);
        intentM55481vf.putExtra("dialog_content_key", str);
        C8805a.m40974vf(context, intentM55481vf, null);
    }

    /* JADX INFO: renamed from: a */
    public static void m55463a(Context context, String str, String str2) {
        if (context == null) {
            context = C9390c.getContext();
        }
        C7119w c7119wM51847vf = C10635y.m51847vf(str2);
        if (c7119wM51847vf == null) {
            return;
        }
        Intent intentM55481vf = m55481vf(context);
        intentM55481vf.putExtra("type", 9);
        intentM55481vf.putExtra("dialog_app_privacy_url", c7119wM51847vf.m28949y());
        intentM55481vf.putExtra("app_download_url", str);
        C8805a.m40974vf(context, intentM55481vf, null);
    }

    /* JADX INFO: renamed from: vf */
    public static void m55489vf(Context context, String str, String str2, C7088k c7088k) {
        if (context == null) {
            context = C9390c.getContext();
        }
        C7119w c7119wM51847vf = C10635y.m51847vf(str2);
        if (c7119wM51847vf == null) {
            return;
        }
        if (c7088k != null) {
            m55466a(C11136po.m54473a(c7088k), c7088k.mo28488w_(), c7088k.mo28171dt());
        }
        Intent intentM55481vf = m55481vf(context);
        intentM55481vf.putExtra("type", 16);
        intentM55481vf.putExtra("dialog_app_registration_url", c7119wM51847vf.m28951z());
        intentM55481vf.putExtra("app_download_url", str);
        C8805a.m40974vf(context, intentM55481vf, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m55466a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return;
        }
        C8567dt.m39510vf(str, "click_other", str3, str2, new InterfaceC10342vf() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity.12
            @Override // com.byazt.p721vl.InterfaceC10342vf
            public void onSend(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("refer", "reg");
                jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2);
            }
        });
    }

    /* JADX INFO: renamed from: t */
    public static void m55477t(Context context, String str, String str2) {
        if (context == null) {
            context = C9390c.getContext();
        }
        Intent intentM55481vf = m55481vf(context);
        intentM55481vf.putExtra("type", 14);
        intentM55481vf.putExtra("dialog_app_desc_url", str2);
        intentM55481vf.putExtra("app_download_url", str);
        C8805a.m40974vf(context, intentM55481vf, null);
    }

    /* JADX INFO: renamed from: dt */
    public static void m55471dt(Context context, String str, String str2) {
        if (context == null) {
            context = C9390c.getContext();
        }
        Intent intentM55481vf = m55481vf(context);
        intentM55481vf.putExtra("type", 12);
        intentM55481vf.putExtra("web_url", str);
        intentM55481vf.putExtra("web_title", str2);
        C8805a.m40974vf(context, intentM55481vf, null);
    }

    /* JADX INFO: renamed from: vf */
    public static void m55493vf(Context context, String str, String str2, String str3, String str4, String str5) {
        if (context == null) {
            context = C9390c.getContext();
        }
        Intent intentM55481vf = m55481vf(context);
        intentM55481vf.putExtra("type", 5);
        intentM55481vf.putExtra("app_download_url", str);
        intentM55481vf.putExtra("dialog_title", str2);
        intentM55481vf.putExtra("dialog_content_key", str3);
        intentM55481vf.putExtra("dialog_btn_yes_key", str4);
        intentM55481vf.putExtra("dialog_btn_no_key", str5);
        C8805a.m40974vf(context, intentM55481vf, null);
    }

    /* JADX INFO: renamed from: vf */
    public static void m55485vf(Context context, C7088k c7088k) {
        JSONObject jSONObjectM28288ll;
        if (context == null) {
            context = C9390c.getContext();
        }
        Intent intentM55481vf = m55481vf(context);
        intentM55481vf.putExtra("type", 6);
        if (c7088k != null && (jSONObjectM28288ll = c7088k.m28288ll()) != null) {
            intentM55481vf.putExtra("materialmeta", jSONObjectM28288ll.toString());
        }
        if (context != null) {
            try {
                context.startActivity(intentM55481vf);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m55462a(Context context, String str) {
        if (context == null) {
            context = C9390c.getContext();
        }
        Intent intentM55481vf = m55481vf(context);
        intentM55481vf.putExtra("type", 11);
        intentM55481vf.putExtra("dialog_app_ad_info", str);
        C8805a.m40974vf(context, intentM55481vf, null);
    }

    /* JADX INFO: renamed from: a */
    private void m55461a() {
        try {
            if (this.f52039h == null) {
                this.f52039h = new AlertDialogC10241g(this.f52037fo, getIntent());
            }
            if (this.f52039h.isShowing()) {
                this.f52039h.dismiss();
            }
            this.f52039h.m49990vf(new AlertDialogC10241g.vf() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity.15
                @Override // com.byazt.p703uo.AlertDialogC10241g.vf
                /* JADX INFO: renamed from: vf */
                public void mo49992vf(Dialog dialog) {
                    TTDelegateActivity.this.finish();
                }
            });
            this.f52039h.show();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: t */
    private void m55476t() {
        if (C9420y.m44864qa().m44876b()) {
            if (this.f52048z == null && this.f52038g == null && this.f52041ju == null) {
                return;
            }
            C9420y.m44864qa().m44894fo(false);
            finish();
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m55510vf(String str) {
        if (this.f52043lg == null) {
            this.f52043lg = new AlertDialogC10248qa(this.f52037fo, str);
        }
        if (this.f52043lg.isShowing()) {
            this.f52043lg.dismiss();
        }
        this.f52043lg.m50066vf(new AlertDialogC10248qa.vf() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity.16
            @Override // com.byazt.p703uo.AlertDialogC10248qa.vf
            /* JADX INFO: renamed from: vf */
            public void mo50068vf(String str2) {
                C11124i.m54360a(str2);
                TTDelegateActivity.this.finish();
            }

            @Override // com.byazt.p703uo.AlertDialogC10248qa.vf
            /* JADX INFO: renamed from: a */
            public void mo50067a(String str2) {
                C11124i.m54362dt(str2);
                TTDelegateActivity.this.finish();
            }
        });
        this.f52043lg.show();
    }

    /* JADX INFO: renamed from: vf */
    public static void m55494vf(Context context, String str, boolean z) {
        if (context == null) {
            context = C9390c.getContext();
        }
        Intent intentM55481vf = m55481vf(context);
        intentM55481vf.putExtra("type", 15);
        if (!z) {
            intentM55481vf.putExtra("web_url", str);
        }
        C8805a.m40974vf(context, intentM55481vf, null);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        AlertDialogC10252y alertDialogC10252y = this.f52038g;
        if (alertDialogC10252y != null) {
            f52031cz = alertDialogC10252y.m50128vf();
        }
        AlertDialogC10249t alertDialogC10249t = this.f52048z;
        if (alertDialogC10249t != null) {
            f52032jq = alertDialogC10249t.m50092dt();
        }
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        m55476t();
    }

    /* JADX INFO: renamed from: vf */
    public static void m55487vf(Context context, String str, C7088k c7088k) {
        if (context == null) {
            context = C9390c.getContext();
        }
        Intent intentM55481vf = m55481vf(context);
        intentM55481vf.putExtra("type", 13);
        f52034vf = c7088k;
        intentM55481vf.putExtra("event_tag", str);
        C8805a.m40974vf(context, intentM55481vf, null);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f52037fo = this;
        m55470dt();
        this.f52035a = getIntent();
        if (C9390c.getContext() == null) {
            C9390c.m44360vf(this.f52037fo);
        }
    }

    /* JADX INFO: renamed from: dt */
    private void m55470dt() {
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.alpha = 0.0f;
        window.setAttributes(attributes);
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (C9390c.getContext() == null) {
            C9390c.m44360vf(this.f52037fo);
        }
        try {
            setIntent(intent);
            this.f52035a = intent;
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        if (getIntent() != null) {
            m55473i();
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        try {
            f52034vf = null;
            AlertDialog alertDialog = this.f52045t;
            if (alertDialog != null && alertDialog.isShowing()) {
                this.f52045t.dismiss();
            }
            AlertDialogC10252y alertDialogC10252y = this.f52038g;
            if (alertDialogC10252y != null && alertDialogC10252y.isShowing()) {
                C11124i.m54384vf(this.f52038g.m50128vf());
                if (this.f52038g.isShowing()) {
                    this.f52038g.dismiss();
                }
            } else {
                C11124i.m54384vf(f52031cz);
            }
            AlertDialogC10239dt alertDialogC10239dt = this.f52046w;
            if (alertDialogC10239dt != null && alertDialogC10239dt.isShowing()) {
                this.f52046w.dismiss();
            }
            AlertDialogC10249t alertDialogC10249t = this.f52048z;
            if (alertDialogC10249t != null) {
                if (alertDialogC10249t.isShowing()) {
                    this.f52048z.dismiss();
                }
                C11124i.m54384vf(this.f52048z.m50092dt());
            } else {
                C11124i.m54384vf(f52032jq);
            }
            AlertDialogC10238a alertDialogC10238a = this.f52042l;
            if (alertDialogC10238a != null && alertDialogC10238a.isShowing()) {
                this.f52042l.dismiss();
            }
            AlertDialogC10243i alertDialogC10243i = this.f52044mj;
            if (alertDialogC10243i != null && alertDialogC10243i.isShowing()) {
                this.f52044mj.dismiss();
            }
            AlertDialogC10253z alertDialogC10253z = this.f52041ju;
            if (alertDialogC10253z != null && alertDialogC10253z.isShowing()) {
                this.f52041ju.dismiss();
            }
            Dialog dialog = this.f52047y;
            if (dialog != null && dialog.isShowing()) {
                this.f52047y.dismiss();
            }
            f52031cz = null;
            f52032jq = null;
        } catch (Throwable th) {
            C8826qa.m41128t(MUSConstants.ARIA_ROLE_DIALOG, MessageID.onDestroy, th);
        }
        super.onDestroy();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        AlertDialogC10249t alertDialogC10249t = this.f52048z;
        if (alertDialogC10249t == null || alertDialogC10249t.isShowing()) {
            return;
        }
        this.f52048z.mo50032vf();
    }

    /* JADX INFO: renamed from: i */
    private void m55473i() {
        try {
            Intent intent = this.f52035a;
            if (intent == null) {
            }
            int intExtra = intent.getIntExtra("type", 0);
            String stringExtra = this.f52035a.getStringExtra("app_download_url");
            this.f52035a.getStringExtra("app_name");
            switch (intExtra) {
                case 1:
                    break;
                case 2:
                    m55509w();
                    break;
                case 3:
                    m55480t(stringExtra, this.f52035a.getStringExtra("dialog_title"), this.f52035a.getStringExtra("dialog_content_key"));
                    break;
                case 4:
                    m55468a(this.f52035a.getStringExtra("permission_id_key"), this.f52035a.getStringArrayExtra("permission_content_key"));
                    break;
                case 5:
                    m55467a(stringExtra, this.f52035a.getStringExtra("dialog_title"), this.f52035a.getStringExtra("dialog_content_key"), this.f52035a.getStringExtra("dialog_btn_yes_key"), this.f52035a.getStringExtra("dialog_btn_no_key"));
                    break;
                case 6:
                    m55474i(this.f52035a.getStringExtra("materialmeta"));
                    break;
                case 7:
                    m55478t(stringExtra);
                    break;
                case 8:
                    m55499vf(this.f52035a.getStringExtra("dialog_app_manage_model"), stringExtra);
                    break;
                case 9:
                    m55479t(this.f52035a.getStringExtra("dialog_app_privacy_url"), stringExtra);
                    break;
                case 10:
                    m55464a(this.f52035a.getStringExtra("dialog_content_key"));
                    break;
                case 11:
                    m55472dt(this.f52035a.getStringExtra("dialog_app_ad_info"));
                    break;
                case 12:
                    m55465a(this.f52035a.getStringExtra("web_url"), this.f52035a.getStringExtra("web_title"));
                    break;
                case 13:
                    m55461a();
                    break;
                case 14:
                    m55500vf(this.f52035a.getStringExtra("dialog_app_desc_url"), stringExtra, 1, true, (Dialog) null);
                    break;
                case 15:
                    m55510vf(this.f52035a.getStringExtra("web_url"));
                    break;
                case 16:
                    m55500vf(this.f52035a.getStringExtra("dialog_app_registration_url"), stringExtra, 3, true, (Dialog) null);
                    break;
                default:
                    finish();
                    break;
            }
        } catch (Exception unused) {
            finish();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m55464a(String str) {
        try {
            if (C11112ab.m54242g(this.f52037fo)) {
                Dialog dialog = this.f52047y;
                if (dialog == null || !dialog.isShowing()) {
                    AlertDialogC10250vf alertDialogC10250vf = new AlertDialogC10250vf(this.f52037fo, str);
                    this.f52047y = alertDialogC10250vf;
                    alertDialogC10250vf.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity.17
                        @Override // android.content.DialogInterface.OnDismissListener
                        public void onDismiss(DialogInterface dialogInterface) {
                            TTDelegateActivity.this.finish();
                        }
                    });
                    this.f52047y.show();
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: t */
    private void m55478t(final String str) {
        String str2;
        JSONArray jSONArray;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String strM28951z;
        String str8;
        String str9;
        float fM28940t;
        String str10;
        Intent intent = this.f52035a;
        if (intent == null) {
            return;
        }
        final String stringExtra = intent.getStringExtra("event_extInfo");
        final String stringExtra2 = this.f52035a.getStringExtra("event_adId");
        final String stringExtra3 = this.f52035a.getStringExtra("event_TAG");
        String stringExtra4 = this.f52035a.getStringExtra("dialog_app_manage_model");
        String stringExtra5 = this.f52035a.getStringExtra("dialog_title");
        final String stringExtra6 = this.f52035a.getStringExtra("dialog_icon_url");
        final String stringExtra7 = this.f52035a.getStringExtra("dialog_app_description");
        boolean z = false;
        boolean booleanExtra = this.f52035a.getBooleanExtra("is_easy_dl_dialog_pop_up_style", false);
        try {
            JSONArray jSONArray2 = null;
            String strOptString = "";
            float f = 0.0f;
            if (TextUtils.isEmpty(stringExtra4)) {
                str2 = stringExtra4;
                jSONArray = null;
                str3 = null;
                str4 = "";
                str5 = str4;
                str6 = str5;
                str7 = str6;
            } else {
                JSONObject jSONObject = new JSONObject(stringExtra4);
                C7119w c7119wM51847vf = C10635y.m51847vf(stringExtra4);
                if (c7119wM51847vf != null) {
                    String strM28934i = c7119wM51847vf.m28934i();
                    String strM28938mj = c7119wM51847vf.m28938mj();
                    String strM28929fo = c7119wM51847vf.m28929fo();
                    String strM28933h = c7119wM51847vf.m28933h();
                    if (!TextUtils.isEmpty(strM28933h)) {
                        stringExtra5 = strM28933h;
                    }
                    JSONArray jSONArrayM28927dt = c7119wM51847vf.m28927dt();
                    fM28940t = c7119wM51847vf.m28940t();
                    strM28951z = c7119wM51847vf.m28951z();
                    strOptString = stringExtra5;
                    str8 = strM28934i;
                    str10 = strM28938mj;
                    jSONArray2 = jSONArrayM28927dt;
                    str9 = strM28929fo;
                } else {
                    strM28951z = null;
                    str8 = "";
                    str9 = str8;
                    fM28940t = 0.0f;
                    str10 = str9;
                }
                String strOptString2 = jSONObject.optString("ugen_url");
                String strOptString3 = jSONObject.optString("ugen_md5");
                if (!TextUtils.isEmpty(strOptString2) && !TextUtils.isEmpty(strOptString3)) {
                    jSONObject.put("app_name", strOptString);
                    jSONObject.put(C4582g.a.f12064p, stringExtra6);
                    jSONObject.put("description", stringExtra7);
                    stringExtra4 = jSONObject.toString();
                    z = true;
                }
                str2 = stringExtra4;
                str6 = strOptString;
                str3 = strM28951z;
                str7 = str9;
                str4 = str8;
                strOptString = jSONObject.optString("hand_icon_url");
                jSONArray = jSONArray2;
                float f2 = fM28940t;
                str5 = str10;
                f = f2;
            }
            if (booleanExtra) {
                m55506vf(str, str2, stringExtra6, stringExtra7, str4, str5, str6, jSONArray, f, str7, str3, stringExtra, stringExtra3, stringExtra2);
                return;
            }
            if (z) {
                final String str11 = str2;
                final float f3 = f;
                final String str12 = strOptString;
                final JSONArray jSONArray3 = jSONArray;
                final String str13 = str4;
                final String str14 = str5;
                final String str15 = str6;
                final String str16 = str7;
                final String str17 = str3;
                m55502vf(str, str2, new InterfaceC10003mj() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity.18
                    @Override // com.byazt.p662ss.InterfaceC10003mj
                    /* JADX INFO: renamed from: vf */
                    public void mo39931vf(int i, String str18) {
                        TTDelegateActivity.this.m55505vf(str, str11, stringExtra6, f3, stringExtra7, str12, jSONArray3, str13, str14, str15, str16, str17, stringExtra2, stringExtra3, stringExtra);
                        if (TTDelegateActivity.this.f52038g != null) {
                            TTDelegateActivity.this.f52038g.m50129vf((InterfaceC10003mj) null);
                        }
                        if (TTDelegateActivity.f52033qa != null) {
                            TTDelegateActivity.f52033qa.mo39931vf(i, str18);
                        }
                    }

                    @Override // com.byazt.p662ss.InterfaceC10003mj
                    /* JADX INFO: renamed from: vf */
                    public void mo39932vf(AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137t) {
                        if (TTDelegateActivity.f52033qa != null) {
                            TTDelegateActivity.f52033qa.mo39932vf(null);
                        }
                    }
                }, stringExtra2, stringExtra3, stringExtra);
                return;
            }
            m55505vf(str, str2, stringExtra6, f, stringExtra7, strOptString, jSONArray, str4, str5, str6, str7, str3, stringExtra2, stringExtra3, stringExtra);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m55502vf(String str, String str2, InterfaceC10003mj interfaceC10003mj, String str3, String str4, String str5) {
        if (C11112ab.m54242g(this.f52037fo)) {
            if (TextUtils.isEmpty(str2)) {
                interfaceC10003mj.mo39931vf(7, "uegnData is empty");
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(str2);
                AlertDialogC10249t alertDialogC10249t = this.f52048z;
                if (alertDialogC10249t == null || !alertDialogC10249t.isShowing()) {
                    AlertDialogC10249t alertDialogC10249tM50093g = new AlertDialogC10244ju(this.f52037fo, jSONObject, interfaceC10003mj).m50093g(str);
                    this.f52048z = alertDialogC10249tM50093g;
                    ((AlertDialogC10244ju) alertDialogC10249tM50093g).m50030a(m55483vf(str, str2, str3, str4, str5));
                    this.f52048z.show();
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m55506vf(final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final JSONArray jSONArray, final float f, final String str8, final String str9, final String str10, final String str11, final String str12) {
        m55504vf(str, str2, str7, f, new InterfaceC10003mj() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity.19
            @Override // com.byazt.p662ss.InterfaceC10003mj
            /* JADX INFO: renamed from: vf */
            public void mo39931vf(int i, String str13) {
                TTDelegateActivity.this.m55505vf(str, str2, str3, f, str4, "", jSONArray, str5, str6, str7, str8, str9, str12, str11, str10);
                if (TTDelegateActivity.this.f52038g != null) {
                    TTDelegateActivity.this.f52038g.m50129vf((InterfaceC10003mj) null);
                }
                if (TTDelegateActivity.f52033qa != null) {
                    TTDelegateActivity.f52033qa.mo39931vf(i, str13);
                }
            }

            @Override // com.byazt.p662ss.InterfaceC10003mj
            /* JADX INFO: renamed from: vf */
            public void mo39932vf(AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137t) {
                if (TTDelegateActivity.f52033qa != null) {
                    TTDelegateActivity.f52033qa.mo39932vf(null);
                }
            }
        }, str10, str11, str12);
    }

    /* JADX INFO: renamed from: vf */
    private void m55504vf(final String str, final String str2, String str3, float f, InterfaceC10003mj interfaceC10003mj, final String str4, final String str5, final String str6) {
        if (C11112ab.m54242g(this.f52037fo)) {
            if (TextUtils.isEmpty(str2)) {
                interfaceC10003mj.mo39931vf(7, "uegnData is empty");
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(str2);
                if (!TextUtils.isEmpty(str3)) {
                    jSONObject.put("app_name", str3);
                }
                jSONObject.put("score", f);
                JSONObject jSONObjectM45374vf = C9488fo.m45374vf(jSONObject.getString("ugen_dialog_url"), jSONObject.getString("ugen_dialog_md5"), (InterfaceC9492t) null);
                if (jSONObjectM45374vf == null) {
                    interfaceC10003mj.mo39931vf(8, "uegnTemplate is empty");
                    return;
                }
                AlertDialogC10252y alertDialogC10252y = this.f52038g;
                if (alertDialogC10252y == null || !alertDialogC10252y.isShowing()) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("easy_dl_dialog", jSONObject);
                    AlertDialogC10252y alertDialogC10252y2 = new AlertDialogC10252y(str, this.f52037fo, jSONObjectM45374vf, jSONObject2, interfaceC10003mj, f52034vf);
                    this.f52038g = alertDialogC10252y2;
                    alertDialogC10252y2.m50130vf(new C10247mj.vf() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity.20

                        /* JADX INFO: renamed from: mj */
                        public C7119w f52094mj = null;

                        @Override // com.byazt.p703uo.C10247mj.vf
                        /* JADX INFO: renamed from: vf */
                        public void mo50061vf(Dialog dialog) {
                            C11124i.m54360a(str);
                            TTDelegateActivity.this.finish();
                        }

                        @Override // com.byazt.p703uo.C10247mj.vf
                        /* JADX INFO: renamed from: a */
                        public void mo50057a(Dialog dialog) {
                            TTDelegateActivity tTDelegateActivity = TTDelegateActivity.this;
                            tTDelegateActivity.m55507vf(str2, str, false, (Dialog) tTDelegateActivity.f52038g);
                            if (TTDelegateActivity.this.f52038g != null) {
                                TTDelegateActivity.this.f52038g.hide();
                            }
                        }

                        @Override // com.byazt.p703uo.C10247mj.vf
                        /* JADX INFO: renamed from: t */
                        public void mo50059t(Dialog dialog) {
                            C11124i.m54362dt(str);
                            TTDelegateActivity.this.finish();
                        }

                        @Override // com.byazt.p703uo.C10247mj.vf
                        /* JADX INFO: renamed from: dt */
                        public void mo50058dt(Dialog dialog) {
                            if (this.f52094mj == null) {
                                this.f52094mj = C10635y.m51847vf(str2);
                            }
                            C7119w c7119w = this.f52094mj;
                            if (c7119w != null) {
                                TTDelegateActivity.this.m55500vf(c7119w.m28949y(), str, 2, false, (Dialog) TTDelegateActivity.this.f52038g);
                            }
                            if (TTDelegateActivity.this.f52038g != null) {
                                TTDelegateActivity.this.f52038g.hide();
                            }
                        }

                        @Override // com.byazt.p703uo.C10247mj.vf
                        /* JADX INFO: renamed from: vf */
                        public void mo50060vf() {
                            if (this.f52094mj == null) {
                                this.f52094mj = C10635y.m51847vf(str2);
                            }
                            C7119w c7119w = this.f52094mj;
                            if (c7119w != null) {
                                TTDelegateActivity.this.m55500vf(c7119w.m28931g(), str, 1, false, (Dialog) TTDelegateActivity.this.f52038g);
                            }
                            if (TTDelegateActivity.this.f52038g != null) {
                                TTDelegateActivity.this.f52038g.hide();
                            }
                        }
                    });
                    this.f52038g.show();
                }
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m55505vf(String str, String str2, String str3, float f, String str4, String str5, JSONArray jSONArray, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13) {
        if (C11112ab.m54242g(this.f52037fo)) {
            AlertDialogC10249t alertDialogC10249t = this.f52048z;
            if (alertDialogC10249t == null || !alertDialogC10249t.isShowing()) {
                AlertDialogC10249t alertDialogC10249tM50098vf = new AlertDialogC10249t(this.f52037fo).m50099vf(str8).m50094i(str6).m50101w(str9).m50090a(str3).m50102y(str7).m50093g(str).m50096t(str5).m50097vf(f).m50100vf(jSONArray).m50095mj(str10).m50091dt(str4).m50098vf(m55483vf(str, str2, str11, str12, str13));
                this.f52048z = alertDialogC10249tM50098vf;
                alertDialogC10249tM50098vf.show();
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private AlertDialogC10249t.vf m55483vf(final String str, final String str2, final String str3, final String str4, final String str5) {
        return new AlertDialogC10249t.vf() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity.21

            /* JADX INFO: renamed from: mj */
            public C7119w f52101mj = null;

            @Override // com.byazt.p703uo.AlertDialogC10249t.vf
            /* JADX INFO: renamed from: vf */
            public void mo50107vf(Dialog dialog) {
                C11124i.m54360a(str);
                TTDelegateActivity.this.finish();
            }

            @Override // com.byazt.p703uo.AlertDialogC10249t.vf
            /* JADX INFO: renamed from: a */
            public void mo50103a(Dialog dialog) {
                TTDelegateActivity.this.m55507vf(str2, str, false, (Dialog) null);
            }

            @Override // com.byazt.p703uo.AlertDialogC10249t.vf
            /* JADX INFO: renamed from: t */
            public void mo50106t(Dialog dialog) {
                C11124i.m54362dt(str);
                TTDelegateActivity.this.finish();
            }

            @Override // com.byazt.p703uo.AlertDialogC10249t.vf
            /* JADX INFO: renamed from: dt */
            public void mo50104dt(Dialog dialog) {
                if (this.f52101mj == null) {
                    this.f52101mj = C10635y.m51847vf(str2);
                }
                C7119w c7119w = this.f52101mj;
                if (c7119w != null) {
                    TTDelegateActivity.this.m55500vf(c7119w.m28949y(), str, 2, false, (Dialog) null);
                }
            }

            @Override // com.byazt.p703uo.AlertDialogC10249t.vf
            /* JADX INFO: renamed from: i */
            public void mo50105i(Dialog dialog) {
                if (this.f52101mj == null) {
                    this.f52101mj = C10635y.m51847vf(str2);
                }
                C7119w c7119w = this.f52101mj;
                if (c7119w == null) {
                    return;
                }
                TTDelegateActivity.this.m55500vf(c7119w.m28931g(), str, 1, false, (Dialog) null);
            }

            @Override // com.byazt.p703uo.AlertDialogC10249t.vf
            /* JADX INFO: renamed from: w */
            public void mo50108w(Dialog dialog) {
                TTDelegateActivity.m55466a(str4, str5, str3);
                if (this.f52101mj == null) {
                    this.f52101mj = C10635y.m51847vf(str2);
                }
                C7119w c7119w = this.f52101mj;
                if (c7119w == null) {
                    return;
                }
                TTDelegateActivity.this.m55500vf(c7119w.m28951z(), str, 3, false, (Dialog) null);
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    private void m55499vf(String str, String str2) {
        if (this.f52035a == null) {
            return;
        }
        m55507vf(str, str2, true, (Dialog) null);
    }

    /* JADX INFO: renamed from: a */
    private void m55465a(String str, String str2) {
        try {
            if (C11112ab.m54242g(this.f52037fo)) {
                AlertDialogC10239dt alertDialogC10239dt = this.f52046w;
                if (alertDialogC10239dt != null) {
                    alertDialogC10239dt.dismiss();
                }
                AlertDialogC10239dt alertDialogC10239dt2 = new AlertDialogC10239dt(this.f52037fo, str, str2);
                this.f52046w = alertDialogC10239dt2;
                alertDialogC10239dt2.m49972vf(new AlertDialogC10239dt.vf() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity.2
                    @Override // com.byazt.p703uo.AlertDialogC10239dt.vf
                    /* JADX INFO: renamed from: vf */
                    public void mo49974vf(Dialog dialog) {
                        if (TTDelegateActivity.this.f52046w != null) {
                            TTDelegateActivity.this.f52046w.dismiss();
                            TTDelegateActivity.this.finish();
                        }
                    }
                });
                this.f52046w.show();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m55500vf(String str, final String str2, int i, final boolean z, final Dialog dialog) {
        String str3;
        String str4;
        try {
            if (C11112ab.m54242g(this.f52037fo)) {
                AlertDialogC10243i alertDialogC10243i = this.f52044mj;
                if (alertDialogC10243i != null) {
                    alertDialogC10243i.dismiss();
                }
                if (i == 1) {
                    str3 = "https://apps.bytesfield.com/app_package_ce/appIntro";
                    str4 = "应用简介";
                } else if (i == 2) {
                    str3 = "https://sf1-amtos-cdn.bytesmanager.com/obj/ad-app-package/personal-privacy-page.html";
                    str4 = "隐私政策";
                } else if (i == 3) {
                    str4 = "备案信息";
                    str3 = null;
                } else {
                    str3 = null;
                    str4 = null;
                }
                AlertDialogC10243i alertDialogC10243i2 = new AlertDialogC10243i(this.f52037fo, str, str3, str4);
                this.f52044mj = alertDialogC10243i2;
                alertDialogC10243i2.m50019vf(new AlertDialogC10243i.vf() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity.3
                    @Override // com.byazt.p703uo.AlertDialogC10243i.vf
                    /* JADX INFO: renamed from: vf */
                    public void mo50023vf(Dialog dialog2) {
                        C11124i.m54360a(str2);
                        TTDelegateActivity.this.finish();
                    }

                    @Override // com.byazt.p703uo.AlertDialogC10243i.vf
                    /* JADX INFO: renamed from: a */
                    public void mo50021a(Dialog dialog2) {
                        C11124i.m54362dt(str2);
                        TTDelegateActivity.this.finish();
                    }

                    @Override // com.byazt.p703uo.AlertDialogC10243i.vf
                    /* JADX INFO: renamed from: t */
                    public void mo50022t(Dialog dialog2) {
                        if (TTDelegateActivity.this.f52044mj != null) {
                            if (z) {
                                C11124i.m54362dt(str2);
                                TTDelegateActivity.this.finish();
                            } else {
                                Dialog dialog3 = dialog;
                                if (dialog3 != null) {
                                    dialog3.show();
                                }
                                TTDelegateActivity.this.f52044mj.dismiss();
                            }
                        }
                    }
                });
                this.f52044mj.show();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: t */
    private void m55479t(String str, String str2) {
        if (this.f52035a == null) {
            return;
        }
        m55500vf(str, str2, 2, true, (Dialog) null);
    }

    /* JADX INFO: renamed from: dt */
    private void m55472dt(String str) {
        try {
            if (C11112ab.m54242g(this.f52037fo)) {
                AlertDialogC10253z alertDialogC10253z = this.f52041ju;
                if (alertDialogC10253z != null) {
                    alertDialogC10253z.dismiss();
                }
                AlertDialogC10253z alertDialogC10253z2 = new AlertDialogC10253z(this.f52037fo, str);
                this.f52041ju = alertDialogC10253z2;
                alertDialogC10253z2.m50135vf(new AlertDialogC10253z.vf() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity.4
                    @Override // com.byazt.p703uo.AlertDialogC10253z.vf
                    /* JADX INFO: renamed from: vf */
                    public void mo50137vf(Dialog dialog) {
                        TTDelegateActivity.this.finish();
                    }
                });
                this.f52041ju.show();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m55507vf(String str, final String str2, final boolean z, final Dialog dialog) {
        try {
            if (C11112ab.m54242g(this.f52037fo)) {
                AlertDialogC10238a alertDialogC10238a = this.f52042l;
                if (alertDialogC10238a != null) {
                    alertDialogC10238a.dismiss();
                }
                AlertDialogC10238a alertDialogC10238a2 = new AlertDialogC10238a(this.f52037fo, str);
                this.f52042l = alertDialogC10238a2;
                alertDialogC10238a2.m49957vf(new AlertDialogC10238a.vf() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity.5
                    @Override // com.byazt.p703uo.AlertDialogC10238a.vf
                    /* JADX INFO: renamed from: vf */
                    public void mo49971vf(Dialog dialog2) {
                        C11124i.m54360a(str2);
                        TTDelegateActivity.this.finish();
                    }

                    @Override // com.byazt.p703uo.AlertDialogC10238a.vf
                    /* JADX INFO: renamed from: a */
                    public void mo49969a(Dialog dialog2) {
                        C11124i.m54362dt(str2);
                        TTDelegateActivity.this.finish();
                    }

                    @Override // com.byazt.p703uo.AlertDialogC10238a.vf
                    /* JADX INFO: renamed from: t */
                    public void mo49970t(Dialog dialog2) {
                        if (TTDelegateActivity.this.f52042l != null) {
                            if (z) {
                                C11124i.m54362dt(str2);
                                TTDelegateActivity.this.finish();
                            } else {
                                Dialog dialog3 = dialog;
                                if (dialog3 != null) {
                                    dialog3.show();
                                }
                                TTDelegateActivity.this.f52042l.dismiss();
                            }
                        }
                    }
                });
                this.f52042l.show();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: i */
    private void m55474i(String str) {
        if (C11112ab.m54242g(this.f52037fo)) {
            if (str != null && this.f52036dt == null) {
                try {
                    C7088k c7088kM44827vf = C9416vf.m44827vf(new JSONObject(str));
                    if (c7088kM44827vf != null) {
                        C7555a c7555a = new C7555a(this.f52037fo, c7088kM44827vf.m28319nn(), false, C8661a.m40081vf());
                        this.f52036dt = c7555a;
                        C7887t.m34887vf(this.f52037fo, c7088kM44827vf, c7555a);
                        this.f52036dt.setDislikeInteractionCallback(new C7555a.vf() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity.6
                            @Override // com.byazt.p334dt.C7555a.vf
                            /* JADX INFO: renamed from: vf */
                            public void mo32271vf() {
                            }

                            @Override // com.byazt.p334dt.C7555a.vf
                            /* JADX INFO: renamed from: vf */
                            public void mo32272vf(int i, String str2, boolean z) {
                                TTDelegateActivity.this.finish();
                            }

                            @Override // com.byazt.p334dt.C7555a.vf
                            /* JADX INFO: renamed from: a */
                            public void mo32270a() {
                                TTDelegateActivity.this.finish();
                            }
                        });
                    }
                } catch (JSONException e) {
                    C8826qa.m41139vf(e);
                }
            }
            C7555a c7555a2 = this.f52036dt;
            if (c7555a2 != null) {
                c7555a2.showDislikeDialog();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m55467a(final String str, String str2, String str3, String str4, String str5) {
        if (C11112ab.m54242g(this.f52037fo)) {
            AlertDialog alertDialog = this.f52045t;
            if (alertDialog != null) {
                alertDialog.dismiss();
            }
            if (this.f52040i == null) {
                this.f52040i = new AlertDialogC10240fo(this.f52037fo).m49984vf(str2).m49978a(str3).m49980t(str4).m49979dt(str5).m49983vf(new AlertDialogC10240fo.vf() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity.8
                    @Override // com.byazt.p703uo.AlertDialogC10240fo.vf
                    /* JADX INFO: renamed from: vf */
                    public void mo46960vf(Dialog dialog) {
                        C11124i.m54360a(str);
                        TTDelegateActivity.this.finish();
                    }

                    @Override // com.byazt.p703uo.AlertDialogC10240fo.vf
                    /* JADX INFO: renamed from: a */
                    public void mo46959a(Dialog dialog) {
                        C11124i.m54367t(str);
                        TTDelegateActivity.this.finish();
                    }
                }).m49981vf(new DialogInterface.OnCancelListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity.7
                    @Override // android.content.DialogInterface.OnCancelListener
                    public void onCancel(DialogInterface dialogInterface) {
                        C11124i.m54362dt(str);
                        TTDelegateActivity.this.finish();
                    }
                });
            }
            if (!this.f52040i.isShowing()) {
                this.f52040i.show();
            }
            this.f52045t = this.f52040i;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m55468a(final String str, String[] strArr) {
        if (TextUtils.isEmpty(str) || strArr == null || strArr.length <= 0) {
            finish();
            return;
        }
        try {
            C9361i.m44241vf().m44246vf(this.f52037fo, strArr, new AbstractC9364w() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity.9
                @Override // com.byazt.orr.AbstractC9364w
                /* JADX INFO: renamed from: vf */
                public void mo44255vf() {
                    C11145w.m54676vf(str);
                    TTDelegateActivity.this.finish();
                }

                @Override // com.byazt.orr.AbstractC9364w
                /* JADX INFO: renamed from: vf */
                public void mo44256vf(String str2) {
                    C11145w.m54678vf(str, str2);
                    TTDelegateActivity.this.finish();
                }
            });
        } catch (Exception unused) {
            finish();
        }
    }

    /* JADX INFO: renamed from: t */
    private void m55480t(final String str, String str2, String str3) {
        if (C11112ab.m54242g(this.f52037fo)) {
            if (TextUtils.isEmpty(str2)) {
                str2 = "提示";
            }
            String str4 = str2;
            if (TextUtils.isEmpty(str3)) {
                str3 = "";
            }
            m55501vf(str4, str3, new DialogInterface.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity.10
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    C11124i.m54360a(str);
                    TTDelegateActivity.this.finish();
                }
            }, new DialogInterface.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity.11
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    C11124i.m54367t(str);
                    TTDelegateActivity.this.finish();
                }
            }, new DialogInterface.OnCancelListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity.13
                @Override // android.content.DialogInterface.OnCancelListener
                public void onCancel(DialogInterface dialogInterface) {
                    C11124i.m54362dt(str);
                    TTDelegateActivity.this.finish();
                }
            });
        }
    }

    /* JADX INFO: renamed from: w */
    private void m55509w() {
        ApplicationInfo applicationInfo;
        int i = Build.VERSION.SDK_INT;
        try {
            C7763dt c7763dtM44938tn = C9420y.m44864qa().m44938tn();
            boolean zIsCanUsePhoneState = c7763dtM44938tn.isCanUsePhoneState();
            boolean zIsCanUseWriteExternal = c7763dtM44938tn.isCanUseWriteExternal();
            ArrayList arrayList = new ArrayList();
            C8890a.m41314vf(c7763dtM44938tn, arrayList);
            if (zIsCanUsePhoneState) {
                arrayList.add("android.permission.READ_PHONE_STATE");
            }
            Context context = C9390c.getContext();
            if (context != null && (applicationInfo = context.getApplicationInfo()) != null) {
                if (applicationInfo.targetSdkVersion >= 33 && i >= 33) {
                    arrayList.add("android.permission.POST_NOTIFICATIONS");
                } else if (zIsCanUseWriteExternal) {
                    arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
                }
            }
            String[] strArr = new String[arrayList.size()];
            arrayList.toArray(strArr);
            C9361i.m44241vf().m44246vf(this.f52037fo, strArr, new AbstractC9364w() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity.14
                @Override // com.byazt.orr.AbstractC9364w
                /* JADX INFO: renamed from: vf */
                public void mo44255vf() {
                    C10182i.m49728vf(new C11458vf("checkNecessaryPermission"), 1);
                    TTDelegateActivity.this.finish();
                }

                @Override // com.byazt.orr.AbstractC9364w
                /* JADX INFO: renamed from: vf */
                public void mo44256vf(String str) {
                    "android.permission.READ_PHONE_STATE".equals(str);
                    C10182i.m49728vf(new C11458vf("checkNecessaryPermission"), 1);
                    TTDelegateActivity.this.finish();
                }
            });
        } catch (Exception unused) {
            finish();
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m55501vf(String str, String str2, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (this.f52045t == null) {
                this.f52045t = new AlertDialog.Builder(this.f52037fo, R.style.Theme.DeviceDefault.Light.Dialog).create();
            }
            Window window = this.f52045t.getWindow();
            if (window != null) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.gravity = 17;
                window.setAttributes(attributes);
            }
            this.f52045t.setTitle(String.valueOf(str));
            this.f52045t.setMessage(String.valueOf(str2));
            this.f52045t.setButton(-1, "确定", onClickListener);
            this.f52045t.setButton(-2, "取消", onClickListener2);
            this.f52045t.setOnCancelListener(onCancelListener);
            if (this.f52045t.isShowing()) {
                return;
            }
            this.f52045t.show();
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity$vf */
    @InterfaceC10114vf(m49241vf = {0, 94, 95, 96, MediaPlayer.MEDIA_PLAYER_OPTION_SET_AUDIO_DEVICE_TYPE, MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_200, 568, 1000})
    public static class C11458vf extends AbstractRunnableC10183mj {
        public C11458vf(String str) {
            super(str);
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC9720dt interfaceC9720dtM46847dt = C9725ju.m46847dt();
            if (interfaceC9720dtM46847dt != null) {
                Function<SparseArray<Object>, Object> functionM44927po = C9420y.m44864qa().m44927po();
                if (functionM44927po != null) {
                    interfaceC9720dtM46847dt.mo46820vf(C9291t.m43897a(functionM44927po).booleanValue(1));
                }
                ((InterfaceC9811ju) C9619dt.getService("device_info_new")).getImsi(null);
            }
        }
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        C9361i.m44241vf().m44247vf(this.f52037fo, strArr, iArr);
        C10182i.m49728vf(new C11458vf("onRequestPermissionsResult"), 1);
        finish();
    }
}
