package com.bytedance.msdk.api.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.p420hs.C8155a;
import com.byazt.p483kk.C8651a;
import com.byazt.p483kk.C8653i;
import com.byazt.p602qc.AbstractC9568i;
import com.byazt.p602qc.C9567dt;
import com.byazt.p602qc.C9570vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.kuaishou.weapon.p887p0.C12995g;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class TTDelegateActivity extends Activity {

    /* JADX INFO: renamed from: vf */
    public Intent f51895vf;

    /* JADX INFO: renamed from: com.bytedance.msdk.api.activity.TTDelegateActivity$vf */
    @InterfaceC10114vf(m49241vf = {0, 94, 1251, 1252, MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_200, 1000})
    public static class RunnableC11399vf implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
        }
    }

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        m55323vf();
        this.f51895vf = getIntent();
        if (C8155a.getContext() == null) {
            C8155a.m36857vf(this);
        }
    }

    /* JADX INFO: renamed from: vf */
    public final void m55323vf() {
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.alpha = 0.0f;
        window.setAttributes(attributes);
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (C8155a.getContext() == null) {
            C8155a.m36857vf(this);
        }
        try {
            setIntent(intent);
            this.f51895vf = intent;
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        if (getIntent() != null) {
            m55322a();
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    /* JADX INFO: renamed from: a */
    public final void m55322a() {
        try {
            int intExtra = this.f51895vf.getIntExtra("type", 0);
            if (intExtra == 1) {
                m55324vf(intExtra, this.f51895vf.getIntArrayExtra("permissions"));
                return;
            }
            if (intExtra == 2) {
                m55325vf(this.f51895vf.getStringExtra("permission_id_key"), this.f51895vf.getStringArrayExtra("permission_content_key"));
            } else if (intExtra == 3) {
                m55324vf(intExtra, (int[]) null);
            } else {
                finish();
            }
        } catch (Exception unused) {
            finish();
        }
    }

    /* JADX INFO: renamed from: vf */
    public final void m55325vf(final String str, String[] strArr) {
        if (TextUtils.isEmpty(str) || strArr == null || strArr.length <= 0) {
            finish();
            return;
        }
        try {
            C9567dt.m45878vf().m45882vf(this, strArr, new AbstractC9568i() { // from class: com.bytedance.msdk.api.activity.TTDelegateActivity.1
                @Override // com.byazt.p602qc.AbstractC9568i
                /* JADX INFO: renamed from: vf */
                public void mo45886vf() {
                    C9570vf.m45892vf(str);
                    TTDelegateActivity.this.finish();
                }

                @Override // com.byazt.p602qc.AbstractC9568i
                /* JADX INFO: renamed from: vf */
                public void mo45887vf(String str2) {
                    C9570vf.m45893vf(str, str2);
                    TTDelegateActivity.this.finish();
                }
            });
        } catch (Exception unused) {
            finish();
        }
    }

    /* JADX INFO: renamed from: vf */
    public final void m55324vf(int i, int[] iArr) {
        try {
            ArrayList arrayList = new ArrayList();
            if (i != 1) {
                if (i == 3) {
                    arrayList.add(C12995g.f54647h);
                    arrayList.add(C12995g.f54646g);
                    arrayList.add("android.permission.READ_PHONE_STATE");
                    arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
                }
            } else if (iArr != null && iArr.length > 0) {
                for (int i2 : iArr) {
                    if (i2 == 1) {
                        arrayList.add(C12995g.f54647h);
                        arrayList.add(C12995g.f54646g);
                    } else if (i2 == 2) {
                        arrayList.add("android.permission.READ_PHONE_STATE");
                    } else if (i2 == 3) {
                        arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
                    }
                }
            }
            String[] strArr = new String[arrayList.size()];
            arrayList.toArray(strArr);
            C9567dt.m45878vf().m45882vf(this, strArr, new AbstractC9568i() { // from class: com.bytedance.msdk.api.activity.TTDelegateActivity.2
                @Override // com.byazt.p602qc.AbstractC9568i
                /* JADX INFO: renamed from: vf */
                public void mo45886vf() {
                    C8651a.m40009vf("TMe", "-------=----- onGranted");
                    C8653i.m40019dt(new RunnableC11399vf());
                    TTDelegateActivity.this.finish();
                }

                @Override // com.byazt.p602qc.AbstractC9568i
                /* JADX INFO: renamed from: vf */
                public void mo45887vf(String str) {
                    C8651a.m40009vf("TMe", "-------=----- onDenied: ".concat(String.valueOf(str)));
                    "android.permission.READ_PHONE_STATE".equals(str);
                    C8653i.m40019dt(new RunnableC11399vf());
                    TTDelegateActivity.this.finish();
                }
            });
        } catch (Exception unused) {
            finish();
        }
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        C9567dt.m45878vf().m45883vf(this, strArr, iArr);
        C8653i.m40019dt(new RunnableC11399vf());
        finish();
    }
}
