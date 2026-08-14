package com.taobao.android.dinamicx.monitor;

import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.template.download.DXTemplateItem;

/* JADX INFO: loaded from: classes6.dex */
public class DXMetricKit {
    public static String BLOCK_STACK_ARG_TEMPLATE_IS_PRESET = "dinamicx_template_isPreset";
    public static String BLOCK_STACK_ARG_TEMPLATE_NAME = "dinamicx_template_name";
    public static String BLOCK_STACK_ARG_TEMPLATE_URL = "dinamicx_template_url";
    public static String BLOCK_STACK_ARG_TEMPLATE_VERSION = "dinamicx_template_version";
    private static IDXMetricKit dxMetricKit;

    public static void setDxMetricKit(IDXMetricKit iDXMetricKit) {
        if (DXConfigCenter.isEnableBlockMetric()) {
            dxMetricKit = iDXMetricKit;
        }
    }

    public static void putDxTemplateInfo(DXTemplateItem dXTemplateItem) {
        try {
            if (DXConfigCenter.isEnableBlockMetric() && dXTemplateItem != null) {
                putBlockStackHubArg(BLOCK_STACK_ARG_TEMPLATE_NAME, dXTemplateItem.getName());
                putBlockStackHubArg(BLOCK_STACK_ARG_TEMPLATE_VERSION, Long.valueOf(dXTemplateItem.getVersion()));
                putBlockStackHubArg(BLOCK_STACK_ARG_TEMPLATE_URL, dXTemplateItem.templateUrl);
                putBlockStackHubArg(BLOCK_STACK_ARG_TEMPLATE_IS_PRESET, Boolean.valueOf(dXTemplateItem.isPreset));
            }
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
        }
    }

    private static void putBlockStackHubArg(String str, Object obj) {
        IDXMetricKit iDXMetricKit = dxMetricKit;
        if (iDXMetricKit == null) {
            return;
        }
        iDXMetricKit.putBlockStackHubArg(str, obj);
    }
}
