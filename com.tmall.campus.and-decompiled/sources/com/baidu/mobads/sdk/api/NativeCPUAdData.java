package com.baidu.mobads.sdk.api;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.baidu.mobads.sdk.api.IBasicCPUData;
import com.baidu.mobads.sdk.internal.C5698ae;
import com.baidu.mobads.sdk.internal.C5708ao;
import com.baidu.mobads.sdk.internal.C5713at;
import com.baidu.mobads.sdk.internal.C5714au;
import com.baidu.mobads.sdk.internal.C5715av;
import com.baidu.mobads.sdk.internal.C5719az;
import com.baidu.mobads.sdk.internal.C5742bu;
import com.baidu.mobads.sdk.internal.C5823z;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class NativeCPUAdData implements IBasicCPUData, Observer {
    private static final String CLASS_NAME = C5823z.f21894m;
    private final ClassLoader classLoader;
    private IBasicCPUData.CpuNativeStatusCB mCpuNativeStatusCBListener;
    private final Context mCtx;
    public Object mInstance;
    private final HashMap<String, Object> mSettings;
    public C5714au remoteUtils;

    public NativeCPUAdData(Context context, Object obj, HashMap<String, Object> map) {
        this.mCtx = context;
        this.mInstance = obj;
        this.mSettings = map;
        this.remoteUtils = C5714au.m18038a(context, CLASS_NAME);
        this.classLoader = C5742bu.m18281a(context);
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public String getType() {
        Object objM18042b = this.remoteUtils.m18042b(this.mInstance, "getType", new Object[0]);
        if (objM18042b instanceof String) {
            return (String) objM18042b;
        }
        return "";
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public String getAuthor() {
        Object objM18042b = this.remoteUtils.m18042b(this.mInstance, "getAuthor", new Object[0]);
        if (objM18042b instanceof String) {
            return (String) objM18042b;
        }
        return "";
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public String getIconUrl() {
        Object objM18042b = this.remoteUtils.m18042b(this.mInstance, "getAvatar", new Object[0]);
        if (objM18042b instanceof String) {
            return (String) objM18042b;
        }
        return "";
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public String getUpdateTime() {
        Object objM18042b = this.remoteUtils.m18042b(this.mInstance, "getUpdateTime", new Object[0]);
        if (objM18042b instanceof String) {
            return (String) objM18042b;
        }
        return "";
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public String getTitle() {
        Object objM18042b = this.remoteUtils.m18042b(this.mInstance, "getTitle", new Object[0]);
        if (objM18042b instanceof String) {
            return (String) objM18042b;
        }
        return "";
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public String getDesc() {
        Object objM18042b = this.remoteUtils.m18042b(this.mInstance, "getContent", new Object[0]);
        if (objM18042b instanceof String) {
            return (String) objM18042b;
        }
        return "";
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public boolean isTop() {
        Object objM18042b = this.remoteUtils.m18042b(this.mInstance, "isTop", new Object[0]);
        if (objM18042b instanceof Boolean) {
            return ((Boolean) objM18042b).booleanValue();
        }
        return false;
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public String getChannelId() {
        Object objM18042b = this.remoteUtils.m18042b(this.mInstance, "getCatId", new Object[0]);
        if (objM18042b instanceof String) {
            return (String) objM18042b;
        }
        return "";
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public String getChannelName() {
        Object objM18042b = this.remoteUtils.m18042b(this.mInstance, "getCatName", new Object[0]);
        if (objM18042b instanceof String) {
            return (String) objM18042b;
        }
        return "";
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public boolean isAutoplay() {
        Object objM18042b = this.remoteUtils.m18042b(this.mInstance, "isAutoplay", new Object[0]);
        if (objM18042b instanceof Boolean) {
            return ((Boolean) objM18042b).booleanValue();
        }
        return false;
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public boolean isCanGoLp() {
        Object objM18042b = this.remoteUtils.m18042b(this.mInstance, "isCanGoLp", new Object[0]);
        if (objM18042b instanceof Boolean) {
            return ((Boolean) objM18042b).booleanValue();
        }
        return false;
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public int getCommentCounts() {
        Object objM18042b = this.remoteUtils.m18042b(this.mInstance, "getCommentCounts", new Object[0]);
        if (objM18042b instanceof Integer) {
            return ((Integer) objM18042b).intValue();
        }
        return 0;
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public int getReadCounts() {
        Object objM18042b = this.remoteUtils.m18042b(this.mInstance, "getReadCounts", new Object[0]);
        if (objM18042b instanceof Integer) {
            return ((Integer) objM18042b).intValue();
        }
        return 0;
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public int getStyleTypeCpu() {
        Object objM18042b = this.remoteUtils.m18042b(this.mInstance, "getStyleTypeCpu", new Object[0]);
        if (objM18042b instanceof Integer) {
            return ((Integer) objM18042b).intValue();
        }
        return 0;
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public List<String> getSmallImageUrls() {
        Object objM18042b = this.remoteUtils.m18042b(this.mInstance, "getSmallImageList", new Object[0]);
        if (objM18042b instanceof List) {
            return (List) objM18042b;
        }
        return null;
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public List<String> getImageUrls() {
        Object objM18042b = this.remoteUtils.m18042b(this.mInstance, "getImageList", new Object[0]);
        if (objM18042b instanceof List) {
            return (List) objM18042b;
        }
        return null;
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public JSONObject getExtra() {
        return (JSONObject) this.remoteUtils.m18042b(this.mInstance, "getExtra", new Object[0]);
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public int getAdWidth() {
        Object objM18042b = this.remoteUtils.m18042b(this.mInstance, "getAdWidth", new Object[0]);
        if (objM18042b instanceof Integer) {
            return ((Integer) objM18042b).intValue();
        }
        return 0;
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public int getAdHeight() {
        Object objM18042b = this.remoteUtils.m18042b(this.mInstance, "getAdHeight", new Object[0]);
        if (objM18042b instanceof Integer) {
            return ((Integer) objM18042b).intValue();
        }
        return 0;
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public String getAdLogoUrl() {
        Object objM18042b = this.remoteUtils.m18042b(this.mInstance, "getAdLogoUrl", new Object[0]);
        if (objM18042b instanceof String) {
            return (String) objM18042b;
        }
        return "";
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public String getBaiduLogoUrl() {
        Object objM18042b = this.remoteUtils.m18042b(this.mInstance, "getBaiduLogoUrl", new Object[0]);
        if (objM18042b instanceof String) {
            return (String) objM18042b;
        }
        return "";
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public String getThumbUrl() {
        Object objM18042b = this.remoteUtils.m18042b(this.mInstance, "getThumbUrl", new Object[0]);
        if (objM18042b instanceof String) {
            return (String) objM18042b;
        }
        return "";
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public int getThumbWidth() {
        Object objM18042b = this.remoteUtils.m18042b(this.mInstance, "getThumbWidth", new Object[0]);
        if (objM18042b instanceof Integer) {
            return ((Integer) objM18042b).intValue();
        }
        return 0;
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public int getThumbHeight() {
        Object objM18042b = this.remoteUtils.m18042b(this.mInstance, "getThumbHeight", new Object[0]);
        if (objM18042b instanceof Integer) {
            return ((Integer) objM18042b).intValue();
        }
        return 0;
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public int getPlayCounts() {
        Object objM18042b = this.remoteUtils.m18042b(this.mInstance, "getPlayCounts", new Object[0]);
        if (objM18042b instanceof Integer) {
            return ((Integer) objM18042b).intValue();
        }
        return 0;
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public String getVUrl() {
        Object objM18042b = this.remoteUtils.m18042b(this.mInstance, "getVUrl", new Object[0]);
        if (objM18042b instanceof String) {
            return (String) objM18042b;
        }
        return "";
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public int getDuration() {
        Object objM18042b = this.remoteUtils.m18042b(this.mInstance, "getDuration", new Object[0]);
        if (objM18042b instanceof Integer) {
            return ((Integer) objM18042b).intValue();
        }
        return 0;
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public int getPresentationType() {
        Object objM18042b = this.remoteUtils.m18042b(this.mInstance, "getPresentationType", new Object[0]);
        if (objM18042b instanceof Integer) {
            return ((Integer) objM18042b).intValue();
        }
        return 0;
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public JSONArray getDislikeReasons() {
        return (JSONArray) this.remoteUtils.m18042b(this.mInstance, "getDislikeReasons", new Object[0]);
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public int getActionType() {
        Object objM18042b = this.remoteUtils.m18042b(this.mInstance, "getActionType", new Object[0]);
        if (objM18042b instanceof Integer) {
            return ((Integer) objM18042b).intValue();
        }
        return 0;
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public String getAppPackageName() {
        Object objM18042b = this.remoteUtils.m18042b(this.mInstance, "getPackageName", new Object[0]);
        if (objM18042b instanceof String) {
            return (String) objM18042b;
        }
        return "";
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public String getBrandName() {
        Object objM18042b = this.remoteUtils.m18042b(this.mInstance, "getBrandName", new Object[0]);
        if (objM18042b instanceof String) {
            return (String) objM18042b;
        }
        return "";
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public String getContentClickUrl() {
        Object objM18042b = this.remoteUtils.m18042b(this.mInstance, "getContentClickUrl", new Object[0]);
        if (objM18042b instanceof String) {
            return (String) objM18042b;
        }
        return "";
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public int getDownloadStatus() {
        Object objM18042b = this.remoteUtils.m18042b(this.mInstance, "getDownloadStatus", new Object[0]);
        if (objM18042b instanceof Integer) {
            return ((Integer) objM18042b).intValue();
        }
        return 0;
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public void pauseAppDownload() {
        if (this.mCtx == null || !isNeedDownloadApp()) {
            return;
        }
        C5713at.m18033a(this.mCtx.getApplicationContext()).m18035a(getAppPackageName());
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public void cancelAppDownload() {
        if (this.mCtx == null || !isNeedDownloadApp()) {
            return;
        }
        C5713at.m18033a(this.mCtx.getApplicationContext()).m18037b(getAppPackageName());
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public boolean isNeedDownloadApp() {
        return ((Boolean) this.remoteUtils.m18042b(this.mInstance, "isDownloadApp", new Object[0])).booleanValue();
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public void onImpression(View view) {
        HashMap<String, Object> map = this.mSettings;
        if (map != null) {
            this.remoteUtils.m18041a(this.mInstance, "setConfigParams", map);
        }
        this.remoteUtils.m18041a(this.mInstance, "onImpression", view);
    }

    public void monitorVisibleTime(View view) {
        HashMap<String, Object> map = this.mSettings;
        if (map != null) {
            this.remoteUtils.m18041a(this.mInstance, "setConfigParams", map);
        }
        this.remoteUtils.m18041a(this.mInstance, "monitorVisibleTime", view);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void handleClick(View view, Object... objArr) {
        long jLongValue;
        HashMap<String, Object> map = this.mSettings;
        if (map != null) {
            this.remoteUtils.m18041a(this.mInstance, "setConfigParams", map);
        }
        if (objArr == null || objArr.length <= 0) {
            jLongValue = 0;
        } else {
            Object obj = objArr[0];
            if (obj instanceof Long) {
                jLongValue = ((Long) obj).longValue();
            }
        }
        if (view instanceof CpuVideoView) {
            this.remoteUtils.m18041a(this.mInstance, "handClickVideo", 1, Long.valueOf(jLongValue));
        } else if (view instanceof TextView) {
            this.remoteUtils.m18041a(this.mInstance, "handClickVideo", 2, Long.valueOf(jLongValue));
        }
        this.remoteUtils.m18041a(this.mInstance, "handleClick", view);
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public void handleDislikeClick(View view, int i) {
        this.remoteUtils.m18041a(this.mInstance, "handleDislikeClick", view, Integer.valueOf(i));
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public void markDislike(String[] strArr) {
        this.remoteUtils.m18041a(this.mInstance, "markDislike", strArr);
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public void registerViewForInteraction(View view, final List<View> list, List<View> list2, IBasicCPUData.CpuNativeStatusCB cpuNativeStatusCB) {
        setStatusListener(cpuNativeStatusCB);
        onImpression(view);
        monitorVisibleTime(view);
        if (list != null && list.size() > 0) {
            for (final View view2 : list) {
                if (view2 != null) {
                    view2.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.mobads.sdk.api.NativeCPUAdData.1
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view3) {
                            NativeCPUAdData.this.handleCanClickView(view3);
                            view2.setClickable(false);
                            view2.postDelayed(new Runnable() { // from class: com.baidu.mobads.sdk.api.NativeCPUAdData.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    View view4 = view2;
                                    if (view4 != null) {
                                        view4.setClickable(true);
                                    }
                                }
                            }, 1000L);
                        }
                    });
                }
            }
        }
        if (list2 == null || list2.size() <= 0) {
            return;
        }
        for (final View view3 : list2) {
            if (view3 != null) {
                view3.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.mobads.sdk.api.NativeCPUAdData.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view4) {
                        NativeCPUAdData.this.handleCreativeView(view4);
                        view3.setClickable(false);
                        view3.postDelayed(new Runnable() { // from class: com.baidu.mobads.sdk.api.NativeCPUAdData.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                ViewOnClickListenerC56732 viewOnClickListenerC56732 = ViewOnClickListenerC56732.this;
                                if (list != null) {
                                    view3.setClickable(true);
                                }
                            }
                        }, 1000L);
                    }
                });
            }
        }
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public void handleCreativeView(View view) {
        HashMap<String, Object> map = this.mSettings;
        if (map != null) {
            this.remoteUtils.m18041a(this.mInstance, "setConfigParams", map);
        }
        if (view instanceof CpuVideoView) {
            this.remoteUtils.m18041a(this.mInstance, "handClickVideo", 1, 0);
        } else if (view instanceof TextView) {
            this.remoteUtils.m18041a(this.mInstance, "handClickVideo", 2, 0);
        }
        this.remoteUtils.m18041a(this.mInstance, "handleCreativeView", view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleCanClickView(View view) {
        HashMap<String, Object> map = this.mSettings;
        if (map != null) {
            this.remoteUtils.m18041a(this.mInstance, "setConfigParams", map);
        }
        if (view instanceof CpuVideoView) {
            this.remoteUtils.m18041a(this.mInstance, "handClickVideo", 1, 0);
        } else if (view instanceof TextView) {
            this.remoteUtils.m18041a(this.mInstance, "handClickVideo", 2, 0);
        }
        this.remoteUtils.m18041a(this.mInstance, "handleCanClickView", view);
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public String getAppPublisher() {
        return this.remoteUtils.m18043c(this.mInstance, "getAppPublisher", new Object[0]);
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public String getAppVersion() {
        return this.remoteUtils.m18043c(this.mInstance, "getAppVersion", new Object[0]);
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public String getAppPrivacyUrl() {
        return this.remoteUtils.m18043c(this.mInstance, "getAppPrivacyUrl", new Object[0]);
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public String getAppPermissionUrl() {
        return this.remoteUtils.m18043c(this.mInstance, "getAppPermissionUrl", new Object[0]);
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public int getAttribute() {
        Object objM18042b = this.remoteUtils.m18042b(this.mInstance, "getAttribute", new Object[0]);
        if (objM18042b instanceof Integer) {
            return ((Integer) objM18042b).intValue();
        }
        return 0;
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public long getCtime() {
        Object objM18042b = this.remoteUtils.m18042b(this.mInstance, "getCtime", new Object[0]);
        if (objM18042b instanceof Long) {
            return ((Long) objM18042b).longValue();
        }
        return 0L;
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public long getHotId() {
        Object objM18042b = this.remoteUtils.m18042b(this.mInstance, "getHotId", new Object[0]);
        if (objM18042b instanceof Long) {
            return ((Long) objM18042b).longValue();
        }
        return 0L;
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public String getHotWord() {
        return this.remoteUtils.m18043c(this.mInstance, "getHotWord", new Object[0]);
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public String getImage() {
        return this.remoteUtils.m18043c(this.mInstance, "getImage", new Object[0]);
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public double getScore() {
        Object objM18042b = this.remoteUtils.m18042b(this.mInstance, "getScore", new Object[0]);
        if (objM18042b instanceof Double) {
            return ((Double) objM18042b).doubleValue();
        }
        return 0.0d;
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public String getLabel() {
        return this.remoteUtils.m18043c(this.mInstance, "getLabel", new Object[0]);
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public List<Integer> getContentAttributesList() {
        Object objM18042b = this.remoteUtils.m18042b(this.mInstance, "getContentAttributesList", new Object[0]);
        if (objM18042b instanceof List) {
            return (List) objM18042b;
        }
        return null;
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public void clickHotItem(View view) {
        this.remoteUtils.m18041a(this.mInstance, "clickHotItem", view);
    }

    @Override // com.baidu.mobads.sdk.api.IBasicCPUData
    public void setStatusListener(final IBasicCPUData.CpuNativeStatusCB cpuNativeStatusCB) {
        this.mCpuNativeStatusCBListener = cpuNativeStatusCB;
        try {
            this.remoteUtils.m18041a(this.mInstance, "setStatusListener", Proxy.newProxyInstance(this.classLoader, new Class[]{C5715av.m18045a(C5823z.f21896o, this.classLoader)}, new InvocationHandler() { // from class: com.baidu.mobads.sdk.api.NativeCPUAdData.3
                @Override // java.lang.reflect.InvocationHandler
                public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
                    C5719az.m18112h("NativeCPUAdData").mo18134c("invoke: " + method.getName());
                    if (cpuNativeStatusCB == null) {
                        return null;
                    }
                    String name = method.getName();
                    if ("onAdDownloadWindowShow".equals(name)) {
                        cpuNativeStatusCB.onAdDownloadWindowShow();
                    } else if ("onPermissionShow".equals(name)) {
                        cpuNativeStatusCB.onPermissionShow();
                    } else if ("onPermissionClose".equals(name)) {
                        cpuNativeStatusCB.onPermissionClose();
                    } else if ("onPrivacyClick".equals(name)) {
                        cpuNativeStatusCB.onPrivacyClick();
                    } else if ("onPrivacyLpClose".equals(name)) {
                        cpuNativeStatusCB.onPrivacyLpClose();
                    } else if ("onNotifyPerformance".equals(name)) {
                        if (objArr != null && objArr.length >= 1) {
                            Object obj2 = objArr[0];
                            if (obj2 instanceof String) {
                                cpuNativeStatusCB.onNotifyPerformance((String) obj2);
                            }
                        }
                    } else if ("startRouter".equals(name)) {
                        C5708ao.m18004a((Context) objArr[0], (String) objArr[1]);
                    }
                    return null;
                }
            }));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // java.util.Observer
    public void update(Observable observable, Object obj) {
        if ((observable instanceof C5698ae) && this.mCpuNativeStatusCBListener != null && isNeedDownloadApp() && (obj instanceof IOAdEvent)) {
            IOAdEvent iOAdEvent = (IOAdEvent) obj;
            String message = iOAdEvent.getMessage();
            Map<String, Object> data = iOAdEvent.getData();
            if (data != null) {
                Object obj2 = data.get("adid");
                if ((obj2 instanceof String) && ((String) obj2).equals(getAdid())) {
                    this.mCpuNativeStatusCBListener.onAdStatusChanged(message, getDownloadStatus());
                }
            }
        }
    }

    private String getAdid() {
        return this.remoteUtils.m18043c(this.mInstance, "getAdid", new Object[0]);
    }
}
