package com.meishu.sdk.core.utils;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.meishu.sdk.C15841R;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.exception.ErrorCodeUtil;
import com.meishu.sdk.core.safe.ViewOnClickListenerC16039o;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.p1 */
/* JADX INFO: compiled from: UiUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16110p1 {

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.p1$a */
    /* JADX INFO: compiled from: UiUtil.java */
    public class a extends ViewOnClickListenerC16039o {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ViewGroup f60247a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f60248b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ long f60249c;

        public a(ViewGroup viewGroup, String str, long j) {
            this.f60247a = viewGroup;
            this.f60248b = str;
            this.f60249c = j;
        }

        @Override // com.meishu.sdk.core.safe.ViewOnClickListenerC16039o
        public void safeOnClick(View view) {
            try {
                Class.forName("com.ms.test_tools.activity.MsTestToolActivity").getMethod("startSelf", Context.class, String.class, Long.TYPE).invoke(null, this.f60247a.getContext(), this.f60248b, Long.valueOf(this.f60249c));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m71946a(ViewGroup viewGroup, String str, long j) {
        if (viewGroup == null || !AdSdk.isTestMode) {
            return;
        }
        float f = viewGroup.getContext().getResources().getDisplayMetrics().density;
        int i = (int) (60.0f * f);
        int i2 = (int) (f * 30.0f);
        View button = new Button(viewGroup.getContext());
        button.setBackgroundResource(C15841R.drawable.ms_pid_config);
        button.setOnClickListener(new a(viewGroup, str, j));
        if (viewGroup instanceof RelativeLayout) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i, i2);
            layoutParams.addRule(12);
            layoutParams.leftMargin = 10;
            layoutParams.bottomMargin = i;
            viewGroup.addView(button, layoutParams);
            return;
        }
        if (viewGroup instanceof LinearLayout) {
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(i, i2);
            layoutParams2.gravity = 80;
            layoutParams2.leftMargin = 10;
            layoutParams2.bottomMargin = i;
            viewGroup.addView(button, layoutParams2);
            return;
        }
        if (viewGroup instanceof FrameLayout) {
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(i, i2);
            layoutParams3.gravity = 80;
            layoutParams3.leftMargin = 10;
            layoutParams3.bottomMargin = i;
            viewGroup.addView(button, layoutParams3);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m71953b(String[] strArr) {
        if (strArr != null) {
            try {
                if (strArr.length > 0) {
                    for (String str : strArr) {
                        if (str != null && str.length() > 0) {
                            C16063a0.m71815a(AdSdk.getContext(), str.replace("__MS_EVENT__", AgooConstants.ACK_BODY_NULL).replace("__MS_EVENT_MSEC__", String.valueOf(System.currentTimeMillis())).replace("__ERROR_CODE__", "").replace("__ERROR_MESSAGE__", ""), new C16087i());
                        }
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m71955c(String[] strArr, int i, String str) {
        if (strArr != null) {
            try {
                if (strArr.length > 0) {
                    for (String str2 : strArr) {
                        if (str2 != null && str2.length() > 0) {
                            C16063a0.m71815a(AdSdk.getContext(), str2.replace("__MS_EVENT__", AgooConstants.ACK_FLAG_NULL).replace("__MS_EVENT_MSEC__", String.valueOf(System.currentTimeMillis())).replace("__ERROR_CODE__", C16088i0.m71913b(String.valueOf(i))).replace("__ERROR_MESSAGE__", C16088i0.m71913b(str)), new C16087i());
                        }
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m71954b(String[] strArr, int i, String str) {
        if (strArr != null) {
            try {
                if (strArr.length > 0) {
                    for (String str2 : strArr) {
                        if (str2 != null && str2.length() > 0) {
                            C16063a0.m71815a(AdSdk.getContext(), str2.replace("__MS_EVENT__", AgooConstants.ACK_PACK_NULL).replace("__MS_EVENT_MSEC__", String.valueOf(System.currentTimeMillis())).replace("__ERROR_CODE__", C16088i0.m71913b(String.valueOf(i))).replace("__ERROR_MESSAGE__", C16088i0.m71913b(str)), new C16087i());
                        }
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m71949a(String[] strArr, int i, String str) {
        if (strArr != null) {
            try {
                if (strArr.length > 0) {
                    for (String str2 : strArr) {
                        if (!TextUtils.isEmpty(str2)) {
                            C16063a0.m71815a(AdSdk.getContext(), str2.replace("__MS_EVENT__", AgooConstants.ACK_FLAG_NULL).replace("__MS_EVENT_MSEC__", String.valueOf(System.currentTimeMillis())).replace("__ERROR_CODE__", C16088i0.m71913b(String.valueOf(i))).replace("__ERROR_MESSAGE__", C16088i0.m71913b(str)), new C16087i());
                        }
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m71948a(String[] strArr, int i, int i2, String str) {
        if (strArr != null) {
            try {
                if (strArr.length > 0) {
                    for (String str2 : strArr) {
                        if (str2 != null && str2.length() > 0) {
                            C16063a0.m71815a(AdSdk.getContext(), str2.replace("__MS_EVENT__", String.valueOf(i)).replace("__MS_EVENT_MSEC__", String.valueOf(System.currentTimeMillis())).replace("__ERROR_CODE__", C16088i0.m71913b(String.valueOf(i2))).replace("__ERROR_MESSAGE__", C16088i0.m71913b(str)), new C16087i());
                        }
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m71947a(String[] strArr) {
        if (strArr != null) {
            try {
                if (strArr.length > 0) {
                    for (String str : strArr) {
                        if (str != null && str.length() > 0) {
                            C16063a0.m71815a(AdSdk.getContext(), str.replace("__MS_EVENT__", AgooConstants.ACK_PACK_NOBIND).replace("__MS_EVENT_MSEC__", String.valueOf(System.currentTimeMillis())).replace("__ERROR_CODE__", "").replace("__ERROR_MESSAGE__", ""), new C16087i());
                        }
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m71951a(String[] strArr, String str, Throwable th) {
        try {
            m71948a(strArr, 1000, 0, "{\"dp_link\":\"" + str + "\",\"error_msg\":\"" + th.getClass().getSimpleName() + "\"}");
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m71950a(String[] strArr, String str) {
        if (C16115r0.f60274i > 0) {
            m71954b(strArr, ErrorCodeUtil.RENDER_AD_STEP, str);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m71952a(String str, int i, int i2) {
        long jM71958a = C16114r.m71956a().m71958a("adg_time", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - jM71958a < ((long) i2) * 1000) {
            return false;
        }
        C16114r c16114rM71956a = C16114r.m71956a();
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("_adp");
        return jCurrentTimeMillis - c16114rM71956a.m71958a(sb.toString(), 0L) >= ((long) i) * 1000;
    }
}
