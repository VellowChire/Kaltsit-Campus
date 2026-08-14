package com.byazt.p575oy;

import android.app.Application;
import android.content.Context;
import android.util.SparseArray;
import androidx.annotation.Keep;
import com.ali.user.mobile.login.model.LoginConstant;
import com.byazt.p278bf.C7172g;
import com.byazt.p399gv.C8069ju;
import com.byazt.p415hn.C8140vf;
import com.byazt.p505ln.C8806c;
import com.byazt.p505ln.C8811fo;
import com.byazt.p545nl.PluginConstants;
import com.byazt.p610qo.C9619dt;
import com.byazt.p610qo.C9620fo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10181g;
import com.byazt.p691tz.C10182i;
import com.byazt.p794yq.C10944h;
import com.bytedance.pangle.ComponentManager;
import com.bytedance.pangle.annotations.ForbidWrapParam;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 37, 1073})
public class TTApplication extends Application {
    @Override // android.content.ContextWrapper
    public void attachBaseContext(@ForbidWrapParam final Context context) {
        Map map;
        super.attachBaseContext(context);
        Function<SparseArray<Object>, Object> functionM44907jr = C9420y.m44864qa().m44907jr();
        if (functionM44907jr != null) {
            try {
                SparseArray<Object> sparseArray = new SparseArray<>();
                sparseArray.put(-99999987, 15);
                map = (Map) functionM44907jr.apply(sparseArray);
            } catch (Exception e) {
                C10944h.m53426vf().m53487vf("init", e);
                map = null;
            }
        } else {
            map = null;
        }
        ComponentManager.registerActivity("com.byted.pangle", m44350vf(map, "STUB_STANDARD_ACTIVITY_T", PluginConstants.STUB_STANDARD_ACTIVITY_T), C9388vf.f41618vf);
        ComponentManager.registerActivity("com.byted.pangle", m44350vf(map, "STUB_STANDARD_PORTRAIT_ACTIVITY_T", PluginConstants.STUB_STANDARD_PORTRAIT_ACTIVITY_T), C9388vf.f41614a);
        ComponentManager.registerActivity("com.byted.pangle", m44350vf(map, "STUB_STANDARD_ACTIVITY", PluginConstants.STUB_STANDARD_ACTIVITY), C9388vf.f41617t);
        ComponentManager.registerActivity("com.byted.pangle", m44350vf(map, "STUB_STANDARD_LANDSCAPE_ACTIVITY", PluginConstants.STUB_STANDARD_LANDSCAPE_ACTIVITY), C9388vf.f41615dt);
        ComponentManager.registerActivity("com.byted.pangle", m44350vf(map, "STUB_SINGLE_TASK_ACTIVITY_T", PluginConstants.STUB_SINGLE_TASK_ACTIVITY_T), C9388vf.f41616i);
        C8140vf.m36745vf();
        C10182i.m49719a(new AbstractRunnableC10183mj("init_init") { // from class: com.byazt.oy.TTApplication.1
            @Override // java.lang.Runnable
            public void run() {
                C10181g.f45999a.m49697l();
                C8811fo.m41000vf();
                String strM40977a = C8806c.m40977a(context);
                if (strM40977a == null || !strM40977a.endsWith(":downloader")) {
                    return;
                }
                int iM36169t = C8069ju.m36169t("com.byted.pangle", 101);
                if (iM36169t > 0) {
                    C9414td.f41929dt = iM36169t;
                }
                C7172g.m29370dt();
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    private String m44350vf(Map map, String str, String str2) {
        Object obj;
        return (map == null || (obj = map.get(str)) == null) ? str2 : String.valueOf(obj);
    }

    @Keep
    public Function attach(Function function) {
        if (function != null) {
            C9420y.m44864qa().m44951vf((Function<SparseArray<Object>, Object>) function);
        }
        return C9418ww.instance();
    }

    @Keep
    public Function initMainService(Function function) {
        C9619dt c9619dt = C9619dt.getInstance();
        c9619dt.setListener(C9620fo.f43219vf);
        if (function == null) {
            return c9619dt;
        }
        c9619dt.apply(function);
        return null;
    }

    /* JADX INFO: renamed from: com.byazt.oy.TTApplication$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 37, LoginConstant.RESULT_WINDWANE_CLOSEW})
    public static final class C9388vf {

        /* JADX INFO: renamed from: vf */
        public static final String[] f41618vf = {"com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity", "com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity", "com.bytedance.msdk.api.activity.TTDelegateActivity", "com.bytedance.msdk.api.activity.TTTransparentActivity", "com.bytedance.msdk.core.admanager.reward.rewardagain.GMRewardAgainDialogActivity"};

        /* JADX INFO: renamed from: a */
        public static final String[] f41614a = {"com.bytedance.sdk.openadsdk.core.component.reward.activity.TTFullScreenVideoActivity", "com.bytedance.sdk.openadsdk.core.component.reward.activity.TTRewardVideoActivity"};

        /* JADX INFO: renamed from: t */
        public static final String[] f41617t = {"com.bytedance.sdk.openadsdk.core.activity.base.TTVideoWebPageActivity", "com.bytedance.sdk.openadsdk.core.activity.base.TTVideoScrollWebPageActivity", "com.bytedance.sdk.openadsdk.core.activity.base.TTWebPageActivity", "com.bytedance.sdk.openadsdk.core.activity.base.TTNativePageActivity"};

        /* JADX INFO: renamed from: dt */
        public static final String[] f41615dt = {"com.bytedance.sdk.openadsdk.core.component.reward.activity.TTFullScreenVideoLandscapeActivity", "com.bytedance.sdk.openadsdk.core.component.reward.activity.TTRewardVideoLandscapeActivity"};

        /* JADX INFO: renamed from: i */
        public static final String[] f41616i = {"com.ss.android.socialbase.appdownloader.view.DownloadTaskDeleteActivity", "com.ss.android.socialbase.appdownloader.view.DownloadHandleNotificationActivity", "com.ss.android.downloadlib.activity.TTDelegateActivity"};
    }
}
