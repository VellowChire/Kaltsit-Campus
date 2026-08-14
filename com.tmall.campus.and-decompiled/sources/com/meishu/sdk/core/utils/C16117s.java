package com.meishu.sdk.core.utils;

import android.content.Context;
import android.content.pm.ProviderInfo;
import android.content.res.XmlResourceParser;
import android.text.TextUtils;
import androidx.annotation.RequiresApi;
import androidx.core.content.FileProvider;
import com.meishu.sdk.core.service.MeishuFileProvider;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.s */
/* JADX INFO: compiled from: FileProviderHelper.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16117s {

    /* JADX INFO: renamed from: a */
    public static String f60291a;

    @RequiresApi(24)
    /* JADX INFO: renamed from: a */
    public static boolean m71979a(Context context, String str) {
        try {
            boolean zM71980a = m71980a(context, context.getPackageName() + ".MeishuFileProvider", MeishuFileProvider.class);
            if (zM71980a) {
                f60291a = context.getPackageName() + ".MeishuFileProvider";
            }
            if (!zM71980a && !TextUtils.isEmpty(str) && (zM71980a = m71980a(context, str, FileProvider.class))) {
                f60291a = str;
            }
            if (!zM71980a) {
                LogUtil.m71806w("s", m71978a("cGxlYXNlIHNldHRpbmcgRmlsZVByb3ZpZGVy"));
            }
            return zM71980a;
        } catch (Throwable th) {
            th.printStackTrace();
            LogUtil.m71803e("s", "", th);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m71980a(Context context, String str, Class cls) {
        XmlResourceParser xmlResourceParserLoadXmlMetaData;
        try {
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider(str, 128);
            if (providerInfoResolveContentProvider != null && cls.isAssignableFrom(Class.forName(providerInfoResolveContentProvider.name))) {
                try {
                    xmlResourceParserLoadXmlMetaData = providerInfoResolveContentProvider.loadXmlMetaData(context.getPackageManager(), m71978a("YW5kcm9pZC5zdXBwb3J0LkZJTEVfUFJPVklERVJfUEFUSFM="));
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                if (xmlResourceParserLoadXmlMetaData == null) {
                    LogUtil.m71802e("s", m71978a("TWlzc2luZyBhbmRyb2lkLnN1cHBvcnQuRklMRV9QUk9WSURFUl9QQVRIUyBtZXRhLWRhdGE="));
                    return true;
                }
                boolean z = false;
                while (true) {
                    int next = xmlResourceParserLoadXmlMetaData.next();
                    if (next == 1) {
                        break;
                    }
                    if (next == 2) {
                        String name = xmlResourceParserLoadXmlMetaData.getName();
                        xmlResourceParserLoadXmlMetaData.getAttributeValue(null, "name");
                        String attributeValue = xmlResourceParserLoadXmlMetaData.getAttributeValue(null, p007cj.mobile.p015wm.permission.androidsupport.FileProvider.ATTR_PATH);
                        if (p007cj.mobile.p015wm.permission.androidsupport.FileProvider.TAG_ROOT_PATH.equals(name)) {
                            if (".".equals(attributeValue)) {
                                z = true;
                            }
                        } else if (p007cj.mobile.p015wm.permission.androidsupport.FileProvider.TAG_EXTERNAL.equals(name)) {
                            if (".".equals(attributeValue)) {
                                z = true;
                            }
                        } else if (p007cj.mobile.p015wm.permission.androidsupport.FileProvider.TAG_EXTERNAL_FILES.equals(name) && (".".equals(attributeValue) || "Download".equalsIgnoreCase(attributeValue))) {
                            z = true;
                        }
                    }
                }
                xmlResourceParserLoadXmlMetaData.close();
                if (!z) {
                    LogUtil.m71806w("s", m71978a("cGxlYXNlIGFkZCA8ZXh0ZXJuYWwtZmlsZXMtcGF0aCBuYW1lPSJkb3dubG9hZCIgcGF0aD0iRG93bmxvYWQiLz4gaW4g") + "MeishuFileProvider");
                }
                return true;
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static String m71978a(String str) {
        try {
            return new String(C16083g1.m71890a(str));
        } catch (Throwable unused) {
            return "";
        }
    }
}
