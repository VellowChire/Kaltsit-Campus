package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;
import com.beizi.fusion.model.GlobalConfig;
import com.beizi.fusion.model.IncentiveConfig;
import com.beizi.fusion.model.ResponseInfo;

/* JADX INFO: renamed from: com.beizi.fusion.g9 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6221g9 {

    /* JADX INFO: renamed from: a */
    private Context f24181a;

    /* JADX INFO: renamed from: b */
    private boolean f24182b = true;

    public C6221g9(Context context, String str) {
        if (str == null) {
            return;
        }
        this.f24181a = context;
        m21476a(str);
    }

    /* JADX INFO: renamed from: a */
    private void m21476a(String str) {
        try {
            String strM22199a = AbstractC6297j2.m22199a(AbstractC6606tg.m24640b(), str);
            if (TextUtils.isEmpty(strM22199a)) {
                this.f24182b = false;
                return;
            }
            String strM24970b = AbstractC6654v8.m24970b(strM22199a);
            if (!TextUtils.isEmpty(strM24970b) && !strM24970b.equalsIgnoreCase("null")) {
                String str2 = (String) AbstractC6236go.m21583a(this.f24181a, "globalConfig", (Object) "");
                if (TextUtils.isEmpty(str2)) {
                    AbstractC6236go.m21587b(this.f24181a, "globalConfig", AbstractC6297j2.m22200b(AbstractC6606tg.m24640b(), strM24970b));
                }
                String strM22199a2 = AbstractC6297j2.m22199a(AbstractC6606tg.m24640b(), str2);
                GlobalConfig globalConfigObjectFromData = GlobalConfig.objectFromData(strM24970b);
                GlobalConfig globalConfigObjectFromData2 = GlobalConfig.objectFromData(strM22199a2);
                if (globalConfigObjectFromData != null) {
                    ResponseInfo.getInstance(this.f24181a).setGlobalConfig(globalConfigObjectFromData);
                    if (!TextUtils.isEmpty(globalConfigObjectFromData.getConfigVersion())) {
                        if (globalConfigObjectFromData2 != null) {
                            globalConfigObjectFromData2.setConfigVersion(globalConfigObjectFromData.getConfigVersion());
                        }
                        if (ResponseInfo.getInstance(this.f24181a).getManager() == null) {
                            ResponseInfo.getInstance(this.f24181a).setConfigVersion(globalConfigObjectFromData.getConfigVersion());
                        }
                    }
                    if (globalConfigObjectFromData.getExpireTime() > 0) {
                        if (globalConfigObjectFromData2 != null) {
                            globalConfigObjectFromData2.setExpireTime(globalConfigObjectFromData.getExpireTime());
                        }
                        ResponseInfo.getInstance(this.f24181a).setExpireTime(globalConfigObjectFromData.getExpireTime());
                    }
                    if (globalConfigObjectFromData.getMaxValidTime() > 0) {
                        if (globalConfigObjectFromData2 != null) {
                            globalConfigObjectFromData2.setMaxValidTime(globalConfigObjectFromData.getMaxValidTime());
                        }
                        ResponseInfo.getInstance(this.f24181a).setMaxValidTime(globalConfigObjectFromData.getMaxValidTime());
                    }
                    if (globalConfigObjectFromData.getConfigurator() != null) {
                        if (globalConfigObjectFromData2 != null) {
                            globalConfigObjectFromData2.setConfigurator(globalConfigObjectFromData.getConfigurator());
                        }
                        if (ResponseInfo.getInstance(this.f24181a).getManager() == null) {
                            ResponseInfo.getInstance(this.f24181a).setConfigurator(globalConfigObjectFromData.getConfigurator());
                        }
                    }
                    if (globalConfigObjectFromData.getMessenger() != null) {
                        if (globalConfigObjectFromData2 != null) {
                            globalConfigObjectFromData2.setMessenger(globalConfigObjectFromData.getMessenger());
                        }
                        if (ResponseInfo.getInstance(this.f24181a).getManager() == null) {
                            ResponseInfo.getInstance(this.f24181a).setMessenger(globalConfigObjectFromData.getMessenger());
                        }
                    }
                    if (globalConfigObjectFromData.getManager() != null) {
                        if (globalConfigObjectFromData2 != null) {
                            globalConfigObjectFromData2.setManager(globalConfigObjectFromData.getManager());
                        }
                        if (ResponseInfo.getInstance(this.f24181a).getManager() == null) {
                            ResponseInfo.getInstance(this.f24181a).setManager(globalConfigObjectFromData.getManager());
                        }
                    }
                    if (globalConfigObjectFromData.getTaskConfig() != null) {
                        if (globalConfigObjectFromData2 != null) {
                            globalConfigObjectFromData2.setTaskConfig(globalConfigObjectFromData.getTaskConfig());
                        }
                        ResponseInfo.getInstance(this.f24181a).setTaskConfig(globalConfigObjectFromData.getTaskConfig());
                    }
                    if (globalConfigObjectFromData.getAdPlusConfig() != null) {
                        if (globalConfigObjectFromData2 != null) {
                            globalConfigObjectFromData2.setAdPlusConfig(globalConfigObjectFromData.getAdPlusConfig());
                        }
                        ResponseInfo.getInstance(this.f24181a).setAdPlusConfig(globalConfigObjectFromData.getAdPlusConfig());
                        AbstractC6801yq.m26189a(this.f24181a);
                    }
                    IncentiveConfig incentiveConfig = globalConfigObjectFromData.getIncentiveConfig();
                    if (incentiveConfig != null) {
                        if (globalConfigObjectFromData2 != null) {
                            globalConfigObjectFromData2.setIncentiveConfig(incentiveConfig);
                        }
                        ResponseInfo.getInstance(this.f24181a).setIncentiveConfig(incentiveConfig);
                    }
                    if (!TextUtils.isEmpty(globalConfigObjectFromData.getCrashUrl())) {
                        if (globalConfigObjectFromData2 != null) {
                            globalConfigObjectFromData2.setCrashUrl(globalConfigObjectFromData.getCrashUrl());
                        }
                        ResponseInfo.getInstance(this.f24181a).setCrashUrl(globalConfigObjectFromData.getCrashUrl());
                    }
                    String strObjectToJson = GlobalConfig.objectToJson(globalConfigObjectFromData2);
                    if (TextUtils.isEmpty(strObjectToJson)) {
                        return;
                    }
                    AbstractC6236go.m21587b(this.f24181a, "globalConfig", AbstractC6297j2.m22200b(AbstractC6606tg.m24640b(), strObjectToJson));
                    return;
                }
                return;
            }
            this.f24182b = false;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m21477a() {
        return this.f24182b;
    }
}
