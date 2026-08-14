package com.taobao.android.dinamicx.template.utils;

import android.text.TextUtils;
import com.taobao.android.dinamicx.template.download.DXTemplateItem;

/* JADX INFO: loaded from: classes6.dex */
public class DXTemplateNamePathUtil {
    public static final String ASSET_DIR = "template/";
    public static final String ASSET_PRESET_TEMPLATE_INFOLIST = "/presetTemplateInfos.json";
    public static final String ASSET_PRESET_TEMPLATE_OTHER = "other";
    public static final String ASSET_PRESET_TEMPLATE_VERSION = "version";
    public static final String ASSET_SUB_PRESET_TEMPLATE_INFOLIST = "/subPresetTemplateInfos.json";
    public static final String DB_NAME = "dinamicx";
    public static final String DEFAULT_ROOT_DIR = "dinamicx/";
    public static final char DIR = '/';
    public static final String DX_MAIN_TEMPLATE_NAME = "main.dx";

    public static boolean isValid(String str, DXTemplateItem dXTemplateItem) {
        return isValid(dXTemplateItem) && !TextUtils.isEmpty(str);
    }

    public static boolean isValid(DXTemplateItem dXTemplateItem) {
        return (dXTemplateItem == null || TextUtils.isEmpty(dXTemplateItem.name) || dXTemplateItem.version <= -1) ? false : true;
    }

    public static long findMaxVersion(String[] strArr) {
        long j = -1;
        if (strArr != null && strArr.length >= 1) {
            if (strArr.length == 1) {
                try {
                    return Long.valueOf(strArr[0]).longValue();
                } catch (NumberFormatException unused) {
                    return -1L;
                }
            }
            long jLongValue = -1;
            for (String str : strArr) {
                try {
                    jLongValue = Long.valueOf(str).longValue();
                } catch (NumberFormatException unused2) {
                }
                if (jLongValue > j) {
                    j = jLongValue;
                }
            }
        }
        return j;
    }
}
