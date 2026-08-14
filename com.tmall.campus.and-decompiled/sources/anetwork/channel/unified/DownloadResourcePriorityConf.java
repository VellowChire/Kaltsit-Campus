package anetwork.channel.unified;

/* JADX INFO: loaded from: classes.dex */
public class DownloadResourcePriorityConf {
    public static DynamicResource[] GOLD_RESOURCE;
    public static DynamicResource[] GOLD_RESOURCE_PLAN_B;
    public static DynamicResource[] SLIVER_RESOURCES;
    public static DynamicResource[] SLIVER_RESOURCES_PLAN_B;

    public static class DynamicResource {
        public int bandWidthPriority;
        public String featureName;
        public String fileName;
        public boolean isDownloadRequired = true;
        public boolean isDownloadCompleted = false;

        public DynamicResource(String str, String str2, int i) {
            this.fileName = str;
            this.featureName = str2;
            this.bandWidthPriority = i;
        }
    }

    static {
        DynamicResource[] dynamicResourceArr = new DynamicResource[21];
        GOLD_RESOURCE = dynamicResourceArr;
        dynamicResourceArr[0] = new DynamicResource("taopai_business", "taopai_business", 0);
        GOLD_RESOURCE[1] = new DynamicResource("zstd", "zstd", 0);
        GOLD_RESOURCE[2] = new DynamicResource("themis_gfx", "themis_gfx", 0);
        GOLD_RESOURCE[3] = new DynamicResource("ratefeature", "rate", 0);
        GOLD_RESOURCE[4] = new DynamicResource("ugc_imagecontent_detailpage", "imagecontent", 0);
        GOLD_RESOURCE[5] = new DynamicResource("order_map", "amap", 0);
        GOLD_RESOURCE[6] = new DynamicResource("artc_engine", "artc_engine", 0);
        GOLD_RESOURCE[7] = new DynamicResource("ALBiometricsJni", "ALBiometricsJni", 0);
        GOLD_RESOURCE[8] = new DynamicResource("taopai_sdk", "taopai_sdk", 0);
        GOLD_RESOURCE[9] = new DynamicResource("PailitaoCUtil", "PailitaoCUtil", 0);
        GOLD_RESOURCE[10] = new DynamicResource("taobao_favorite_aar", "taobao_favorite_aar", 0);
        GOLD_RESOURCE[11] = new DynamicResource("lrc_core", "lrc_core", 0);
        GOLD_RESOURCE[12] = new DynamicResource("ipatch", "ipatch", 0);
        GOLD_RESOURCE[13] = new DynamicResource("taobao_weex_adapter", "taobao_weex_adapter", 0);
        GOLD_RESOURCE[14] = new DynamicResource("rxandroid", "rxandroid", 0);
        GOLD_RESOURCE[15] = new DynamicResource("litecreator", "litecreator", 0);
        GOLD_RESOURCE[16] = new DynamicResource("ugc_core", "ugc_core", 0);
        GOLD_RESOURCE[17] = new DynamicResource("ugc_component_rate", "ugc_component_rate", 0);
        GOLD_RESOURCE[18] = new DynamicResource("order_remote", "order_remote", 0);
        GOLD_RESOURCE[19] = new DynamicResource("ratefeaure", "ratefeaure", 0);
        GOLD_RESOURCE[20] = new DynamicResource("biometric", "biometric", 0);
        DynamicResource[] dynamicResourceArr2 = new DynamicResource[12];
        SLIVER_RESOURCES = dynamicResourceArr2;
        dynamicResourceArr2[0] = new DynamicResource("compressed_libwalle_base", "walle_base", 1);
        SLIVER_RESOURCES[1] = new DynamicResource("triver_taobao", "triver_taobao", 1);
        SLIVER_RESOURCES[2] = new DynamicResource("TBSubscribe", "TBSubscribe", 1);
        SLIVER_RESOURCES[3] = new DynamicResource("liveroom_android_plugin_BType", "liveroom_android_plugin_BType", 1);
        SLIVER_RESOURCES[4] = new DynamicResource("taobao_wangxin", "taobao_wangxin", 1);
        SLIVER_RESOURCES[5] = new DynamicResource("messagesdkwrapper", "messagesdkwrapper", 1);
        SLIVER_RESOURCES[6] = new DynamicResource("bhx_cxx", "bhx_cxx", 1);
        SLIVER_RESOURCES[7] = new DynamicResource("MNN", "MNN", 1);
        SLIVER_RESOURCES[8] = new DynamicResource("AliNNPython", "AliNNPython", 1);
        SLIVER_RESOURCES[9] = new DynamicResource("fcanvas_v8_jsi", "fcanvas_v8_jsi", 1);
        SLIVER_RESOURCES[10] = new DynamicResource("dwebp", "dwebp", 1);
        SLIVER_RESOURCES[11] = new DynamicResource("pexwebp", "pexwebp", 1);
        DynamicResource[] dynamicResourceArr3 = new DynamicResource[4];
        GOLD_RESOURCE_PLAN_B = dynamicResourceArr3;
        dynamicResourceArr3[0] = new DynamicResource("ratefeature", "rate", 0);
        GOLD_RESOURCE_PLAN_B[1] = new DynamicResource("ugc_imagecontent_detailpage", "imagecontent", 0);
        GOLD_RESOURCE_PLAN_B[2] = new DynamicResource("ipatch", "ipatch", 0);
        GOLD_RESOURCE_PLAN_B[3] = new DynamicResource("order_map", "amap", 0);
        DynamicResource[] dynamicResourceArr4 = new DynamicResource[3];
        SLIVER_RESOURCES_PLAN_B = dynamicResourceArr4;
        dynamicResourceArr4[0] = new DynamicResource("TBSubscribe", "TBSubscribe", 1);
        SLIVER_RESOURCES_PLAN_B[1] = new DynamicResource("liveroom_android_plugin_BType", "liveroom_android_plugin_BType", 1);
        SLIVER_RESOURCES_PLAN_B[2] = new DynamicResource("litecreator", "litecreator", 1);
    }

    public static DynamicResource getVIPDynamicResourceInfo(String str, boolean z) {
        if (str == null) {
            return null;
        }
        for (DynamicResource dynamicResource : z ? GOLD_RESOURCE_PLAN_B : GOLD_RESOURCE) {
            if (str.contains(dynamicResource.fileName)) {
                return dynamicResource;
            }
        }
        for (DynamicResource dynamicResource2 : z ? SLIVER_RESOURCES_PLAN_B : SLIVER_RESOURCES) {
            if (str.contains(dynamicResource2.fileName)) {
                return dynamicResource2;
            }
        }
        return null;
    }

    public static boolean isDownloadCompleted(int i, boolean z) {
        DynamicResource[] dynamicResourceArr;
        if (i == 0) {
            dynamicResourceArr = z ? GOLD_RESOURCE_PLAN_B : GOLD_RESOURCE;
        } else if (i == 1) {
            dynamicResourceArr = z ? SLIVER_RESOURCES_PLAN_B : SLIVER_RESOURCES;
        } else {
            dynamicResourceArr = null;
        }
        if (dynamicResourceArr != null) {
            for (DynamicResource dynamicResource : dynamicResourceArr) {
                if (!dynamicResource.isDownloadCompleted) {
                    return false;
                }
            }
        }
        return true;
    }

    public static int getResourceScene(String str) {
        if (str.contains("taobao_wangxin.so") || str.contains("messagesdkwrapper.so")) {
            return 1;
        }
        if (str.contains("triver_taobao.so") || str.contains("libkernelu4_7z_uc.so")) {
            return 2;
        }
        return (str.contains("taopai_business.so") || str.contains("libpixelai.so") || str.contains("libtaopai-jni.so")) ? 3 : 0;
    }
}
