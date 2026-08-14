package com.p1449ss.android.downloadlib.activity;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.p259aj.C6983a;
import com.byazt.p295cb.C7316fo;
import com.byazt.p295cb.C7321l;
import com.byazt.p295cb.C7322lg;
import com.byazt.p314cw.C7435a;
import com.byazt.p314cw.C7442t;
import com.byazt.p314cw.C7443vf;
import com.byazt.p314cw.C7444w;
import com.byazt.p382g.DialogC7946vf;
import com.byazt.p390gk.C7985t;
import com.byazt.p425hx.C8187vf;
import com.byazt.p432ie.C8271fo;
import com.byazt.p439il.AdBaseConstants;
import com.byazt.p493kx.C8759w;
import com.byazt.p498ld.C8782a;
import com.byazt.p498ld.InterfaceC8783vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p526mq.C8962vf;
import com.byazt.p532mx.Downloader;
import com.byazt.p533my.C9027fo;
import com.byazt.p533my.C9031ju;
import com.byazt.p533my.C9037y;
import com.byazt.p549nr.BaseConstants;
import com.byazt.p609ql.C9615vf;
import com.byazt.p620r.C9696t;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p707uv.InterfaceC10272vf;
import com.byazt.p756ww.InterfaceC10570ju;
import com.byazt.p756ww.InterfaceC10574ot;
import com.byazt.p757wx.DialogC10585i;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class TTDelegateActivity extends Activity {

    /* JADX INFO: renamed from: dt */
    private static InterfaceC10272vf f71135dt;

    /* JADX INFO: renamed from: a */
    private boolean f71136a;

    /* JADX INFO: renamed from: t */
    private C8782a f71137t;

    /* JADX INFO: renamed from: vf */
    protected Intent f71138vf = null;

    /* JADX INFO: renamed from: vf */
    public static void m78442vf(String str, String[] strArr) {
        Intent intent = new Intent(C7321l.getContext(), (Class<?>) TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("type", 1);
        intent.putExtra("permission_id_key", str);
        intent.putExtra("permission_content_key", strArr);
        if (C7321l.getContext() != null) {
            C7321l.getContext().startActivity(intent);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m78441vf(String str, InterfaceC8783vf interfaceC8783vf) {
        Intent intentM78426t = m78426t(interfaceC8783vf);
        intentM78426t.addFlags(268435456);
        intentM78426t.putExtra("type", 2);
        intentM78426t.putExtra(AdBaseConstants.MARKET_OPEN_INTENT_OPEN_URL, str);
        if (C7321l.getContext() != null) {
            C7321l.getContext().startActivity(intentM78426t);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m78424a(String str, InterfaceC8783vf interfaceC8783vf) {
        Intent intentM78426t = m78426t(interfaceC8783vf);
        intentM78426t.addFlags(268435456);
        intentM78426t.putExtra("type", 11);
        intentM78426t.putExtra("package_name", str);
        if (C7321l.getContext() != null) {
            C7321l.getContext().startActivity(intentM78426t);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m78431vf(InterfaceC8783vf interfaceC8783vf) {
        Intent intentM78426t = m78426t(interfaceC8783vf);
        intentM78426t.addFlags(268435456);
        intentM78426t.putExtra("type", 4);
        intentM78426t.putExtra("model_id", interfaceC8783vf.mo40673a());
        if (C7321l.getContext() != null) {
            C7321l.getContext().startActivity(intentM78426t);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m78433vf(InterfaceC8783vf interfaceC8783vf, InterfaceC10272vf interfaceC10272vf) {
        Intent intentM78426t = m78426t(interfaceC8783vf);
        intentM78426t.addFlags(268435456);
        intentM78426t.putExtra("type", 9);
        f71135dt = interfaceC10272vf;
        if (C7321l.getContext() != null) {
            C7321l.getContext().startActivity(intentM78426t);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m78429vf(long j) {
        Intent intent = new Intent(C7321l.getContext(), (Class<?>) TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("type", 10);
        intent.putExtra("app_info_id", j);
        if (C7321l.getContext() != null) {
            C7321l.getContext().startActivity(intent);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m78440vf(String str, long j, String str2, @NonNull JSONObject jSONObject) {
        Intent intent = new Intent(C7321l.getContext(), (Class<?>) TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("type", 12);
        intent.putExtra("package_name", str);
        intent.putExtra("model_id", j);
        intent.putExtra(RemoteMessageConst.MessageBody.PARAM, str2);
        intent.putExtra("ext_json", jSONObject.toString());
        if (C7321l.getContext() != null) {
            C7321l.getContext().startActivity(intent);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m78439vf(String str, long j, String str2) {
        Intent intent = new Intent(C7321l.getContext(), (Class<?>) TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("type", 13);
        intent.putExtra("package_name", str);
        intent.putExtra("model_id", j);
        intent.putExtra(BaseConstants.VIVO_MARKET_NEED_COMMENT, str2);
        if (C7321l.getContext() != null) {
            C7321l.getContext().startActivity(intent);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m78423a(String str, long j, String str2) {
        Intent intent = new Intent(C7321l.getContext(), (Class<?>) TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("type", 14);
        intent.putExtra("package_name", str);
        intent.putExtra("model_id", j);
        intent.putExtra("market_app_id", str2);
        if (C7321l.getContext() != null) {
            C7321l.getContext().startActivity(intent);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m78438vf(String str, long j) {
        Intent intent = new Intent(C7321l.getContext(), (Class<?>) TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("type", 15);
        intent.putExtra("package_name", str);
        intent.putExtra("model_id", j);
        if (C7321l.getContext() != null) {
            C7321l.getContext().startActivity(intent);
        }
    }

    /* JADX INFO: renamed from: t */
    private static Intent m78426t(@NonNull InterfaceC8783vf interfaceC8783vf) {
        return new Intent(C7321l.getContext(), (Class<?>) TTDelegateActivity.class);
    }

    /* JADX INFO: renamed from: a */
    public static void m78419a(@NonNull InterfaceC8783vf interfaceC8783vf) {
        m78432vf(interfaceC8783vf, 5, "", "", "", "");
    }

    /* JADX INFO: renamed from: vf */
    public static void m78434vf(@NonNull InterfaceC8783vf interfaceC8783vf, String str) {
        m78432vf(interfaceC8783vf, 19, "", "", "", str);
    }

    /* JADX INFO: renamed from: vf */
    public static void m78435vf(@NonNull InterfaceC8783vf interfaceC8783vf, String str, String str2, String str3) {
        m78432vf(interfaceC8783vf, 8, str, str2, str3, "");
    }

    /* JADX INFO: renamed from: vf */
    public static void m78436vf(@NonNull InterfaceC8783vf interfaceC8783vf, String str, String str2, String str3, String str4) {
        m78432vf(interfaceC8783vf, 21, str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: a */
    public static void m78420a(@NonNull InterfaceC8783vf interfaceC8783vf, String str, String str2, String str3) {
        m78432vf(interfaceC8783vf, 7, str, str2, str3, "");
    }

    /* JADX INFO: renamed from: a */
    public static void m78421a(@NonNull InterfaceC8783vf interfaceC8783vf, String str, String str2, String str3, String str4) {
        m78432vf(interfaceC8783vf, 20, str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: vf */
    private static void m78432vf(@NonNull InterfaceC8783vf interfaceC8783vf, int i, String str, String str2, String str3, String str4) {
        Intent intentM78426t = m78426t(interfaceC8783vf);
        intentM78426t.addFlags(268435456);
        intentM78426t.putExtra("type", i);
        if (!TextUtils.isEmpty(str2)) {
            intentM78426t.putExtra("positive_button_text", str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            intentM78426t.putExtra("negative_button_text", str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            intentM78426t.putExtra("delete_button_text", str4);
        }
        if (!TextUtils.isEmpty(str)) {
            intentM78426t.putExtra("message_text", str);
        }
        intentM78426t.putExtra("model_id", interfaceC8783vf.mo40673a());
        if (C7321l.getContext() != null) {
            C7321l.getContext().startActivity(intentM78426t);
        }
    }

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        m78417a();
        this.f71138vf = getIntent();
        C7321l.m30794a(this);
        mo38849vf();
    }

    /* JADX INFO: renamed from: a */
    private void m78417a() {
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.alpha = 0.0f;
        window.setAttributes(attributes);
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        this.f71138vf = intent;
        C7321l.m30794a(this);
        mo38849vf();
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        C7321l.m30803i().mo39039vf(this, i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onStop() {
        C8782a c8782a;
        DownloadInfo downloadInfoM37739a;
        super.onStop();
        if (!this.f71136a || (c8782a = this.f71137t) == null) {
            return;
        }
        if (!TextUtils.isEmpty(c8782a.m40866x())) {
            downloadInfoM37739a = C8271fo.m37735vf(C7321l.getContext()).m37746vf(this.f71137t.m40866x(), null, true);
        } else {
            downloadInfoM37739a = C8271fo.m37735vf(C7321l.getContext()).m37739a(this.f71137t.mo40694vf());
        }
        if (downloadInfoM37739a == null || downloadInfoM37739a.getCurBytes() < downloadInfoM37739a.getTotalBytes() || isFinishing()) {
            return;
        }
        finish();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: vf */
    public void mo38849vf() {
        Intent intent = this.f71138vf;
        if (intent != null) {
            switch (intent.getIntExtra("type", 0)) {
                case 1:
                    m78425a(this.f71138vf.getStringExtra("permission_id_key"), this.f71138vf.getStringArrayExtra("permission_content_key"));
                    break;
                case 2:
                    m78437vf(this.f71138vf.getStringExtra(AdBaseConstants.MARKET_OPEN_INTENT_OPEN_URL));
                    break;
                case 3:
                case 6:
                case 17:
                case 18:
                default:
                    C9696t.m46478vf((Activity) this);
                    break;
                case 4:
                    m78418a(this.f71138vf.getLongExtra("model_id", 0L));
                    break;
                case 5:
                    m78430vf(this.f71138vf.getLongExtra("model_id", 0L), "");
                    break;
                case 7:
                case 8:
                case 20:
                case 21:
                    m78427t();
                    break;
                case 9:
                    InterfaceC10272vf interfaceC10272vf = f71135dt;
                    if (interfaceC10272vf != null) {
                        interfaceC10272vf.mo50271vf();
                    }
                    C9696t.m46478vf((Activity) this);
                    break;
                case 10:
                    m78428t(this.f71138vf.getLongExtra("app_info_id", 0L));
                    break;
                case 11:
                    m78422a(this.f71138vf.getStringExtra("package_name"));
                    break;
                case 12:
                    C9037y.m42486vf(this, this.f71138vf.getStringExtra("package_name"), this.f71138vf.getLongExtra("model_id", 0L), this.f71138vf.getStringExtra(RemoteMessageConst.MessageBody.PARAM), this.f71138vf.getStringExtra("ext_json"));
                    C9696t.m46478vf((Activity) this);
                    break;
                case 13:
                    C9037y.m42485vf(this, this.f71138vf.getStringExtra("package_name"), this.f71138vf.getLongExtra("model_id", 0L), this.f71138vf.getStringExtra(BaseConstants.VIVO_MARKET_NEED_COMMENT));
                    C9696t.m46478vf((Activity) this);
                    break;
                case 14:
                    C9037y.m42458a(this, this.f71138vf.getStringExtra("package_name"), this.f71138vf.getLongExtra("model_id", 0L), this.f71138vf.getStringExtra("market_app_id"));
                    C9696t.m46478vf((Activity) this);
                    break;
                case 15:
                    C9037y.m42484vf((Activity) this, this.f71138vf.getStringExtra("package_name"), this.f71138vf.getLongExtra("model_id", 0L));
                    C9696t.m46478vf((Activity) this);
                    break;
                case 16:
                    C9037y.m42488vf((Context) this, this.f71138vf.getStringExtra("package_name"), this.f71138vf.getLongExtra("model_id", 0L));
                    C9696t.m46478vf((Activity) this);
                    break;
                case 19:
                    m78430vf(this.f71138vf.getLongExtra("model_id", 0L), this.f71138vf.getStringExtra("delete_button_text"));
                    break;
            }
            this.f71138vf = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x009d  */
    /* JADX INFO: renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m78427t() {
        String str;
        int iM30701vf;
        int i;
        int i2;
        CharSequence charSequence;
        DownloadInfo downloadInfoM37739a;
        long longExtra = this.f71138vf.getLongExtra("model_id", 0L);
        String stringExtra = this.f71138vf.getStringExtra("message_text");
        String stringExtra2 = this.f71138vf.getStringExtra("positive_button_text");
        String stringExtra3 = this.f71138vf.getStringExtra("negative_button_text");
        String stringExtra4 = this.f71138vf.getStringExtra("delete_button_text");
        int intExtra = this.f71138vf.getIntExtra("type", 0);
        C8782a c8782aM40714dt = C8759w.m40707vf().m40714dt(longExtra);
        if (c8782aM40714dt == null) {
            str = stringExtra3;
            iM30701vf = -1;
            i = 0;
            i2 = 0;
        } else {
            if (!TextUtils.isEmpty(c8782aM40714dt.m40866x())) {
                downloadInfoM37739a = C8271fo.m37735vf(C7321l.getContext()).m37746vf(c8782aM40714dt.m40866x(), null, true);
            } else {
                downloadInfoM37739a = C8271fo.m37735vf(C7321l.getContext()).m37739a(c8782aM40714dt.mo40694vf());
            }
            if (downloadInfoM37739a != null) {
                long curBytes = downloadInfoM37739a.getCurBytes();
                long totalBytes = downloadInfoM37739a.getTotalBytes();
                if (curBytes > 0 && totalBytes > 0) {
                    str = stringExtra3;
                    i2 = (int) (curBytes / 1048576);
                    i = (int) (totalBytes / 1048576);
                    iM30701vf = C7316fo.m30701vf(downloadInfoM37739a.getId(), (int) ((curBytes * 100) / totalBytes));
                }
            }
        }
        DialogC10585i.vf vfVarM51659t = new DialogC10585i.vf(this).m51663vf(false).m51662vf(stringExtra).m51657a(stringExtra2).m51659t(str);
        if (intExtra == 7) {
            if (C7444w.m31375vf() == null) {
                return;
            }
            vfVarM51659t.m51660vf(C7444w.m31375vf());
            vfVarM51659t.m51664vf().show();
            charSequence = "download_percent";
        } else if (intExtra == 8) {
            if (C7443vf.m31371vf() == null) {
                return;
            }
            vfVarM51659t.m51660vf(C7443vf.m31371vf());
            vfVarM51659t.m51664vf().show();
            charSequence = "apk_size";
        } else if (intExtra == 20) {
            if (C7442t.m31364vf() == null || C7442t.m31362a() == null) {
                return;
            }
            vfVarM51659t.m51660vf(C7442t.m31364vf()).m51658dt(stringExtra4).m51661vf(C7442t.m31362a());
            vfVarM51659t.m51664vf().show();
            charSequence = "download_percent_cancel";
        } else if (intExtra != 21) {
            charSequence = "";
        } else {
            if (C7435a.m31350vf() == null || C7435a.m31348a() == null) {
                return;
            }
            vfVarM51659t.m51660vf(C7435a.m31350vf()).m51658dt(stringExtra4).m51661vf(C7435a.m31348a());
            vfVarM51659t.m51664vf().show();
            charSequence = "apk_size_cancel";
        }
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        this.f71136a = true;
        this.f71137t = c8782aM40714dt;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("pause_optimise_type", charSequence);
            jSONObject.putOpt("pause_optimise_action", "show_dialog");
            jSONObject.putOpt("download_percent", Integer.valueOf(iM30701vf));
            jSONObject.putOpt("download_current_bytes", Integer.valueOf(i2));
            jSONObject.putOpt("download_total_bytes", Integer.valueOf(i));
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        if (TextUtils.equals(charSequence, "download_percent") || TextUtils.equals(charSequence, "apk_size")) {
            C8962vf.m41961vf().m41983vf("pause_optimise", jSONObject, c8782aM40714dt);
        } else if (TextUtils.equals(charSequence, "download_percent_cancel") || TextUtils.equals(charSequence, "apk_size_cancel")) {
            C8962vf.m41961vf().m41983vf("pause_cancel_optimise", jSONObject, c8782aM40714dt);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m78430vf(long j, String str) {
        if (C7322lg.m30838vf() == null) {
            return;
        }
        C8782a c8782aM40714dt = C8759w.m40707vf().m40714dt(j);
        if (c8782aM40714dt != null) {
            DownloadInfo downloadInfo = Downloader.getInstance(C7321l.getContext()).getDownloadInfo(c8782aM40714dt.mo40693tn());
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("time_after_click", Long.valueOf(System.currentTimeMillis() - c8782aM40714dt.m40799em()));
                jSONObject.putOpt("click_download_size", Long.valueOf(c8782aM40714dt.m40817if()));
                if (downloadInfo != null) {
                    jSONObject.putOpt("download_length", Long.valueOf(downloadInfo.getCurBytes()));
                    jSONObject.putOpt("download_percent", Long.valueOf(downloadInfo.getCurBytes() / downloadInfo.getTotalBytes()));
                    jSONObject.putOpt("download_apk_size", Long.valueOf(downloadInfo.getTotalBytes()));
                    jSONObject.putOpt("download_current_bytes", Integer.valueOf((int) (downloadInfo.getCurBytes() / 1048576)));
                    jSONObject.putOpt("download_total_bytes", Integer.valueOf((int) (downloadInfo.getTotalBytes() / 1048576)));
                }
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
            if (!TextUtils.isEmpty(str)) {
                C8962vf.m41961vf().m41983vf("cancel_pause_reserve_wifi_dialog_show", jSONObject, c8782aM40714dt);
            } else {
                C8962vf.m41961vf().m41969a("pause_reserve_wifi_dialog_show", jSONObject, c8782aM40714dt);
            }
        }
        DialogC10585i.vf vfVarM51660vf = new DialogC10585i.vf(this).m51663vf(false).m51660vf(C7322lg.m30838vf());
        if (!TextUtils.isEmpty(str)) {
            vfVarM51660vf.m51658dt(str).m51661vf(C7322lg.m30837a());
        }
        vfVarM51660vf.m51664vf().show();
        this.f71136a = true;
        this.f71137t = c8782aM40714dt;
    }

    /* JADX INFO: renamed from: a */
    private void m78425a(final String str, String[] strArr) {
        if (TextUtils.isEmpty(str) || strArr == null || strArr.length <= 0) {
            C9696t.m46478vf((Activity) this);
            return;
        }
        InterfaceC10574ot interfaceC10574ot = new InterfaceC10574ot() { // from class: com.ss.android.downloadlib.activity.TTDelegateActivity.1

            /* JADX INFO: renamed from: t */
            public WeakReference<Activity> f71140t;

            {
                this.f71140t = new WeakReference<>(TTDelegateActivity.this);
            }

            @Override // com.byazt.p756ww.InterfaceC10574ot
            /* JADX INFO: renamed from: vf */
            public void mo30782vf() {
                C9027fo.m42348vf(str);
                C9696t.m46478vf(this.f71140t.get());
            }

            @Override // com.byazt.p756ww.InterfaceC10574ot
            /* JADX INFO: renamed from: vf */
            public void mo30783vf(String str2) {
                C9027fo.m42350vf(str, str2);
                C9696t.m46478vf(this.f71140t.get());
            }
        };
        try {
            C7321l.m30803i().mo39040vf(this, strArr, interfaceC10574ot);
        } catch (Exception e) {
            C7321l.m30795c().mo30835vf(e, "requestPermission");
            interfaceC10574ot.mo30782vf();
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m78437vf(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                C9696t.m46478vf((Activity) this);
                return;
            }
            try {
                Uri uri = Uri.parse(str);
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(uri);
                intent.putExtra(AdBaseConstants.MARKET_OPEN_INTENT_OPEN_URL, str);
                intent.addFlags(268435456);
                if (C8187vf.m37100t().m37119vf("fix_app_link_flag")) {
                    intent.addFlags(TTAdConstant.KEY_CLICK_AREA);
                }
                intent.putExtra(BaseConstants.START_ONLY_FOR_ANDROID, true);
                startActivity(intent);
                C9696t.m46478vf((Activity) this);
            } catch (Exception e) {
                C8826qa.m41139vf(e);
                C9696t.m46478vf((Activity) this);
            }
        } catch (Throwable th) {
            C9696t.m46478vf((Activity) this);
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m78422a(String str) {
        Intent intentM42399mj = C9031ju.m42399mj(this, str);
        if (intentM42399mj == null) {
            return;
        }
        try {
            intentM42399mj.addFlags(268435456);
            intentM42399mj.putExtra(BaseConstants.START_ONLY_FOR_ANDROID, true);
            startActivity(intentM42399mj);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        } finally {
            C9696t.m46478vf((Activity) this);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m78418a(long j) {
        final C8782a c8782aM40714dt = C8759w.m40707vf().m40714dt(j);
        if (c8782aM40714dt == null) {
            C7985t.m35686vf().m35690vf("showOpenAppDialogInner nativeModel null");
            C9696t.m46478vf((Activity) this);
            return;
        }
        InterfaceC10570ju interfaceC10570juM30812t = C7321l.m30812t();
        C6983a.vf vfVarM26759vf = new C6983a.vf(this).m26759vf("已安装完成");
        Object[] objArr = new Object[1];
        objArr[0] = TextUtils.isEmpty(c8782aM40714dt.m40830m()) ? "刚刚下载的应用" : c8782aM40714dt.m40830m();
        interfaceC10570juM30812t.mo39043a(vfVarM26759vf.m26753a(String.format("%1$s已安装完成，是否立即打开？", objArr)).m26755t("打开").m26754dt("取消").m26760vf(false).m26757vf(C9031ju.m42395dt(this, c8782aM40714dt.mo40682i())).m26758vf(new C6983a.a() { // from class: com.ss.android.downloadlib.activity.TTDelegateActivity.2
            @Override // com.byazt.p259aj.C6983a.a
            /* JADX INFO: renamed from: vf */
            public void mo26744vf(DialogInterface dialogInterface) {
                C9615vf.m46056a(c8782aM40714dt);
                TTDelegateActivity tTDelegateActivity = TTDelegateActivity.this;
                if (tTDelegateActivity != null && !tTDelegateActivity.isFinishing()) {
                    dialogInterface.dismiss();
                }
                C9696t.m46478vf((Activity) TTDelegateActivity.this);
            }

            @Override // com.byazt.p259aj.C6983a.a
            /* JADX INFO: renamed from: a */
            public void mo26742a(DialogInterface dialogInterface) {
                C8962vf.m41961vf().m41968a("market_openapp_cancel", c8782aM40714dt);
                TTDelegateActivity tTDelegateActivity = TTDelegateActivity.this;
                if (tTDelegateActivity != null && !tTDelegateActivity.isFinishing()) {
                    dialogInterface.dismiss();
                }
                C9696t.m46478vf((Activity) TTDelegateActivity.this);
            }

            @Override // com.byazt.p259aj.C6983a.a
            /* JADX INFO: renamed from: t */
            public void mo26743t(DialogInterface dialogInterface) {
                C9696t.m46478vf((Activity) TTDelegateActivity.this);
            }
        }).m26756vf(2).m26761vf());
        C8962vf.m41961vf().m41968a("market_openapp_window_show", c8782aM40714dt);
    }

    /* JADX INFO: renamed from: t */
    private void m78428t(long j) {
        new DialogC7946vf(this, j).show();
    }
}
