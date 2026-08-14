package com.byazt.svf;

import android.R;
import android.app.Activity;
import android.app.ActivityOptions;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatViewInflater;
import com.byazt.dxk.C7579a;
import com.byazt.p335du.C7565w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.xjd.InterfaceC10738vf;
import com.bytedance.pangle.ComponentManager;
import com.bytedance.pangle.GlobalParam;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.activity.IPluginActivity;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.plugin.Plugin;
import com.bytedance.pangle.plugin.PluginManager;
import com.bytedance.pangle.transform.ZeusTransformUtils;
import com.bytedance.pangle.util.FieldUtils;
import com.bytedance.pangle.util.MethodUtils;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.svf.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.IMAGE_LIST_CODE, 15})
public class C10061t {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: vf */
    public static void m49024vf(InterfaceC10060a interfaceC10060a, Bundle bundle) {
        List<String> list;
        if (!Zeus.hasInit()) {
            C7565w.m32355i(ZeusLogger.TAG_INIT, "ProxyActivityUtils.onCreate finish. AppApplication == null.");
            interfaceC10060a.zeusSuperOnCreate(null);
            interfaceC10060a.finish();
            return;
        }
        Intent intent = interfaceC10060a.getIntent();
        String pluginPkgName = interfaceC10060a.getPluginPkgName();
        Plugin plugin = interfaceC10060a.getPlugin();
        if (plugin == null) {
            C7565w.m32355i(ZeusLogger.TAG_INIT, "ProxyActivityUtils.onCreate finish. plugin == null");
            interfaceC10060a.zeusSuperOnCreate(null);
            interfaceC10060a.finish();
            return;
        }
        intent.setExtrasClassLoader(plugin.mClassLoader);
        IntentUtils.m49018vf(intent);
        String stringExtra = intent.getStringExtra("targetPlugin");
        if (TextUtils.isEmpty(stringExtra) && (list = ComponentManager.stubActivity2TargetActivities.get(interfaceC10060a.getClass().getName())) != null && list.size() == 1) {
            stringExtra = list.get(0);
            intent.putExtra("targetPlugin", stringExtra);
        }
        if (!plugin.isLoaded() || TextUtils.isEmpty(stringExtra)) {
            try {
                interfaceC10060a.zeusSuperOnCreate(null);
                ZeusLogger.m55334w(ZeusLogger.TAG_ACTIVITY, "Cant start pluginActivity, plugin load failed! pluginPkgName: " + pluginPkgName + " targetActivity: " + stringExtra);
                interfaceC10060a.finish();
                return;
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        ActivityInfo activityInfo = plugin.pluginActivities.get(stringExtra);
        if (activityInfo == null) {
            ZeusLogger.m55334w(ZeusLogger.TAG_ACTIVITY, "Have you declared " + stringExtra + " in plugin's AndroidManifest.xml!");
            interfaceC10060a.zeusSuperOnCreate(null);
            interfaceC10060a.finish();
            m49025vf(stringExtra, "activityInfo null", plugin);
            return;
        }
        try {
            IPluginActivity iPluginActivity = (IPluginActivity) plugin.mClassLoader.loadClass(stringExtra).newInstance();
            FieldUtils.writeField(iPluginActivity, "mApplication", interfaceC10060a.getApplication());
            interfaceC10060a.setTargetActivity(iPluginActivity);
            iPluginActivity.setPluginProxyActivity(interfaceC10060a, plugin);
            interfaceC10060a.zeusSuperSetTheme(activityInfo.theme);
            TypedArray typedArrayObtainStyledAttributes = ((Activity) interfaceC10060a).getTheme().obtainStyledAttributes(new int[]{R.attr.windowIsTranslucent});
            if (typedArrayObtainStyledAttributes.getBoolean(typedArrayObtainStyledAttributes.getIndex(0), false)) {
                m49021vf((Activity) interfaceC10060a);
            }
            typedArrayObtainStyledAttributes.recycle();
            iPluginActivity.attachBaseContext(interfaceC10060a.getBaseContext());
            try {
                int requestedOrientation = ((Activity) interfaceC10060a).getRequestedOrientation();
                int i = activityInfo.screenOrientation;
                if (requestedOrientation != i) {
                    ((Activity) interfaceC10060a).setRequestedOrientation(i);
                }
            } catch (IllegalStateException unused) {
            }
            iPluginActivity.onCreate(bundle);
        } catch (Exception e2) {
            m49025vf(stringExtra, Log.getStackTraceString(e2), plugin);
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m49025vf(String str, String str2, Plugin plugin) {
        try {
            InterfaceC10738vf reporter = GlobalParam.getInstance().getReporter();
            if (reporter == null || plugin == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("t_act", str);
            jSONObject.putOpt("p_pkg", plugin.mPkgName);
            jSONObject.putOpt("p_vc", Integer.valueOf(plugin.getVersion()));
            jSONObject.putOpt("p_avc", Integer.valueOf(plugin.getApiVersionCode()));
            jSONObject.putOpt("msg", str2);
            reporter.mo43015vf(C7579a.f32197z, jSONObject);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m49023vf(InterfaceC10060a interfaceC10060a, Context context) {
        if (!Zeus.hasInit()) {
            C7565w.m32355i(ZeusLogger.TAG_INIT, "ProxyActivityUtils.attachBaseContext. AppApplication == null.");
            interfaceC10060a.zeusSuperAttachBaseContext(context);
            return;
        }
        String pluginPkgName = interfaceC10060a.getPluginPkgName();
        boolean zLoadPlugin = PluginManager.getInstance().loadPlugin(pluginPkgName);
        try {
            interfaceC10060a.setPlugin(PluginManager.getInstance().getPlugin(pluginPkgName));
            if (zLoadPlugin) {
                interfaceC10060a.zeusSuperAttachBaseContext(ZeusTransformUtils.wrapperContext(context, pluginPkgName));
                FieldUtils.writeField(interfaceC10060a, "mResources", (Object) null);
            } else {
                interfaceC10060a.zeusSuperAttachBaseContext(context);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m49022vf(Activity activity, View view) {
        Object field;
        if (view == null) {
            return;
        }
        try {
            Object field2 = FieldUtils.readField(view, "mListenerInfo");
            if (field2 != null && (field = FieldUtils.readField(field2, "mOnClickListener")) != null) {
                String name = field.getClass().getName();
                if (name.startsWith(AppCompatViewInflater.class.getName()) || name.startsWith(View.class.getName())) {
                    view.setOnClickListener(new ViewOnClickListenerC10062vf(activity, view.getId(), (String) FieldUtils.readField(field, "mMethodName")));
                }
            }
        } catch (Exception e) {
            ZeusLogger.errReport(ZeusLogger.TAG_ACTIVITY, "checkOnClickListener failed!".concat(String.valueOf(view)));
            C7565w.m32366vf(e);
        }
        if (!(view instanceof ViewGroup)) {
            return;
        }
        int i = 0;
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i >= viewGroup.getChildCount()) {
                return;
            }
            m49022vf(activity, viewGroup.getChildAt(i));
            i++;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static Class m49020vf() {
        Class<?> cls = null;
        for (Class<?> cls2 : Activity.class.getDeclaredClasses()) {
            if (cls2.getSimpleName().contains("TranslucentConversionListener")) {
                cls = cls2;
            }
        }
        return cls;
    }

    /* JADX INFO: renamed from: vf */
    private static void m49021vf(Activity activity) {
        try {
            MethodUtils.getAccessibleMethod(Activity.class, "convertToTranslucent", m49020vf(), ActivityOptions.class).invoke(activity, null, MethodUtils.getAccessibleMethod(Activity.class, "getActivityOptions", new Class[0]).invoke(activity, new Object[0]));
        } catch (Throwable unused) {
        }
    }
}
