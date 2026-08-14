package com.alipay.mobile.bqcscanservice;

import android.text.TextUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class BQCCameraParam {
    public static final int CAMERA_FACING_BACK = 0;
    public static final int CAMERA_FACING_FRONT = 1;
    public static final String EXPOSURE_INDEX = "index";
    public static final String EXPOSURE_OFF = "close";
    public static final String EXPOSURE_ON = "open";
    public static final String FOCUS_AREA_OFF = "close";
    public static final String FOCUS_AREA_ON = "open";
    public static final String FOCUS_AREA_RADIUS = "radius";
    public static final String FOCUS_ONCE = "once";
    public static final String FOCUS_TYPE_AI = "ai";
    public static final String FOCUS_TYPE_AUTO = "auto";
    public static final String FOCUS_TYPE_C_PICTURE = "c_picture";
    public static final String FOCUS_TYPE_C_VIDEO = "c_video";
    public static final String FOCUS_TYPE_EDOF = "edof";
    public static final String FOCUS_TYPE_MACRO = "macro";
    public static final String FOCUS_TYPE_WX = "wx";
    private static final HashMap<String, Integer> FocusValueMap;
    public static final String SCENE_ACTION = "action";
    public static final String SCENE_AUTO = "auto";
    public static final String SCENE_BARCODE = "barcode";
    public static final String SCENE_BEACH = "beach";
    public static final String SCENE_CANDLE = "candle";
    public static final String SCENE_FIREWORKS = "fireworks";
    public static final String SCENE_LANDSCAPE = "landscape";
    public static final String SCENE_NIGHT = "night";
    public static final String SCENE_NIGHT_P = "night_p";
    public static final String SCENE_PARTY = "party";
    public static final String SCENE_PORTRAIT = "portrait";
    public static final String SCENE_SNOW = "snow";
    public static final String SCENE_SPORTS = "sports";
    public static final String SCENE_ST_PHOTO = "st_photo";
    public static final String SCENE_SUNSET = "sunset";
    public static final String SCENE_THEATRE = "theatre";
    public static final String SWITCH_AUTO = "auto";
    public static final String SWITCH_OFF = "close";
    public static final String SWITCH_ON = "open";
    public static final String VALUE_NO = "no";
    public static final String VALUE_YES = "yes";

    public enum CameraConfigType {
    }

    public enum CameraOperationInstruction {
        FOCUS_MODE,
        FOCUS_MANUAL,
        SCENE_MODE,
        FOCUS_AREA,
        EXPOSURE_STATE
    }

    public static class CameraPropertyParam {
        public static final String BACK_CAMERA_INDEX = "Back_Camera_Index";
        public static final String MAX_EXPOSURE_INDEX = "Max_Exposure_Index";
        public static final String MAX_PICUTRE_SIZE_VALID = "Max_Picture_Size_Valid";
        public static final String MIN_EXPOSURE_INDEX = "Min_Exposure_Index";
        public static final String PREVIEW_HEIGHT = "Preview_Height";
        public static final String PREVIEW_WIDTH = "Preview_Width";
    }

    public static class ConfigParam {
        public static final String KEY_CAMERA_FINGERPRINT = "camera_fingerprint";
        public static final String KEY_CAMERA_ID_BACKUP = "key_camera_id_backup";
        public static final String KEY_CAMERA_PERMISSION_DETECT = "key_camera_permission_detect";
        public static final String KEY_DYNAMICAL_PREVIEWSIZE = "key_dynamical_previewSize";
        public static final String KEY_ENABLE_COMPATIBLE = "enable_compatible";
        public static final String KEY_MAX_PREVIEW = "key_max_preview";
        public static final String KEY_MERGE_CAMERA_PARAM = "merge_camera_param";
        public static final String KEY_MIN_PREVIEW = "key_min_preview";
        public static final String KEY_NEW_FOCUS_CONFIG = "new_focus_config";
        public static final String KEY_OPEN_CAMERA_FAULT_TOLERANT = "useCameraFaultTolerant";
        public static final String KEY_OPEN_CAMERA_RETRY_TIME = "open_camera_retry_num";
        public static final String KEY_PREVIEW_SIZE_AB_TEST_RULE = "preview_size_ab_test_rule";
        public static final String KEY_STOP_CANCEL_FOCUS = "stop_cancel_focus";
        public static final String KEY_SUPPORT_FRAME_CALLBACK = "key_support_frame_callback";
        public static final String KEY_SUPPORT_MANUAL_FOCUS = "key_support_manual_focus";
        public static final String KEY_SUPPORT_PICTURE_SIZE = "support_picture_size";
        public static final String LOCAL_MAX_PICTURE_VALID = "local_max_picture_valid";
    }

    public static final class ServicePropertyParam {
        public static final String CAMERA_FRAME_DELAY = "camera_frame_delay";
        public static final String NOT_SELF_DIAGNOSE = "not_self_diagnose";
        public static final String SERVICE_IN_DEBUG = "debug";
        public static final String SERVICE_OPERATION_CONFIG = "service_operation_configs";
        public static final String SERVICE_PPS_CONFIG = "service_pps_config";
        public static final String SERVICE_STATISTICS_CAMERA = "service_statistics_camera";
        public static final String USE_FRAME_AHEAD = "use_frame_ahead";
        public static final String USE_NEW_SCAN_EXECUTOR = "scan_new_executor";
        public static final String USE_NEW_SURFACE = "scan_use_new_surface";
    }

    public enum MaEngineType {
        ALL(0),
        BAR(1),
        QRCODE(2),
        DEFAULT(3),
        LOTTERY(4);

        public int type;

        MaEngineType(int i) {
            this.type = i;
        }

        public int getType() {
            return this.type;
        }
    }

    static {
        HashMap<String, Integer> map = new HashMap<>();
        FocusValueMap = map;
        map.put("auto", 0);
        map.put(FOCUS_TYPE_C_VIDEO, 1);
        map.put(FOCUS_TYPE_C_PICTURE, 2);
    }

    public static boolean validFocusConfigType(String str) {
        return "auto".equalsIgnoreCase(str) || FOCUS_TYPE_C_PICTURE.equalsIgnoreCase(str) || FOCUS_TYPE_C_VIDEO.equalsIgnoreCase(str) || FOCUS_TYPE_WX.equalsIgnoreCase(str) || "ai".equalsIgnoreCase(str) || FOCUS_TYPE_EDOF.equalsIgnoreCase(str) || FOCUS_TYPE_MACRO.equalsIgnoreCase(str);
    }

    public static String mergeFocusParams(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            HashMap<String, Integer> map = FocusValueMap;
            Integer num = map.get(str);
            Integer num2 = map.get(str2);
            if (num != null && num2 != null && num2.intValue() < num.intValue()) {
                return str2;
            }
        }
        return str;
    }
}
