package com.taobao.android.dinamicx.config;

import android.os.Build;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.DXABGlobalManager;
import com.taobao.android.dinamicx.DXGlobalCenter;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.util.DXSharedPreferenceUtil;
import com.taobao.android.dinamicx.util.OSUtils;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.richtext.DXGroupSpanWidgetNode;
import com.taobao.android.dinamicx.widget.richtext.DXImageSpanWidgetNode;
import com.taobao.android.dinamicx.widget.richtext.DXTextSpanWidgetNode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class DXConfigCenter {
    private static final String CACHE_COUNT_KEY = "dxCacheCount";
    private static final String CONFIG_CHECK_EVENT_CHAIN_EXECUTE_THREAD = "dinamic_checkEventChainExecuteThread";
    private static final String CONFIG_CONTAINER_EXPOSE_STATE_STORE = "config_container_expose_state_store";
    private static final String CONFIG_DIFF_RATE_FIX_KEY = "dinamic_diff_rate_fix";
    private static final String CONFIG_DX2_PRE_RENDER_BLACK_LIST = "dinamic_dx2_pre_render_black_list";
    private static final String CONFIG_DX3_PRE_RENDER_BLACK_LIST = "dinamic_dx3_pre_render_black_list";
    private static final String CONFIG_ENABLE_BLOCK_METRIC = "dinamic_enable_block_metric";
    private static final String CONFIG_ENABLE_DX2_PRE_RENDER = "dinamic_enable_dx2_pre_render";
    private static final String CONFIG_ENABLE_DX3_PRE_RENDER = "dinamic_enable_dx3_pre_render";
    private static final String CONFIG_ENABLE_ENGINE_LIFE_CYCLE_MONITOR = "dinamic_enable_enable_life_cycle_monitor";
    private static final String CONFIG_ENABLE_IMAGESPAN_ADAPTIVE_RADIO = "dinamic_enable_imageSpan_adaptive_radio";
    private static final String CONFIG_ENABLE_LOW_MEMORY_CALLBACK = "dinamic_enable_low_memory_callback";
    private static final String CONFIG_ENABLE_LOW_MEMORY_MONITOR = "dinamic_enable_low_memory_monitor";
    private static final String CONFIG_ENABLE_MEASURECACHE = "dinamic_enable_measurecache";
    private static final String CONFIG_ENABLE_OPEN_NEW_PIPELINE_CACHE = "dinamic_enable_open_pipline_cache";
    private static final String CONFIG_ENABLE_READ_WRITE_WIDGET_MAP = "dinamic_enable_read_write_widget_map";
    private static final String CONFIG_ENABLE_TEXTVIEW_FONT_PADDING = "dinamic_enable_textview_font_padding";
    private static final String CONFIG_ENABLE_VIDEO_PLAY_VALIDATE = "dinamic_enable_video_play_validate";
    private static final String CONFIG_ENABLE_WIDGET_VIEW_CREATE_NULL_KEY = "dinamic_enable_widget_view_create_null";
    private static final String CONFIG_EVENT_CHAIN_DATA_PARSER_REFLECTION = "dinamic_fix_event_chain_data_parser_reflection";
    private static final String CONFIG_FIX_DATASOURCE_MANAGER_CLONE = "config_fix_datasource_manager_clone";
    private static final String CONFIG_FIX_GIF_CORNER = "dinamic_fix_gif_corner";
    private static final String CONFIG_FIX_IMAGE_API_SEQUENCE = "dinamic_fix_image_api_sequence";
    private static final String CONFIG_FIX_IMAGE_CORNER = "dinamic_fix_image_corner";
    private static final String CONFIG_FIX_LOAD_MORE_STATE = "dinamic_fix_load_more_state";
    private static final String CONFIG_FIX_MEASURE_ON_LAYOUT = "config_fix_measure_on_layout";
    private static final String CONFIG_FIX_NESTED_SCROLL_STATE_BLACK_BIZ_LIST_KEY = "dinamic_fix_nested_scroll_state_black_biz_list";
    private static final String CONFIG_FIX_PART_REFRESH_ERROR = "dinamic_fix_part_refresh_error";
    private static final String CONFIG_FIX_SCROLL_CONFLICT_WITH_ANGLE_WHITE_LIST = "dinamic_fix_scroll_conflict_with_angle_white_list";
    private static final String CONFIG_FIX_SWIPE_REFRESH_REACH_TOP = "dinamic_fix_swipe_refresh_reach_top";
    private static final String CONFIG_FIX_TAB_RENDER_SCROLL_WHITE_LIST = "dinamic_fix_tab_render_scroll_white_list";
    private static final String CONFIG_FIX_TAB_STATE_KEY = "dinamic_fix_tab_state";
    private static final String CONFIG_FIX_TMALL_MULTI_TAB_STICKY = "dinamic_fix_tmall_multi_tab_sticky";
    private static final String CONFIG_FIX_VIEWPAGER_BROADCAST = "dinamic_fix_viewpager_broadcast";
    private static final String CONFIG_FIX_VIEW_REUSE_POOL_CONFIG_NULL = "dinamic_fix_view_reuse_pool_config_null";
    private static final String CONFIG_IMAGE_BLACK_LIST = "dinamic_image_black_list";
    private static final String CONFIG_IMAGE_DECIDE_URL_KEY = "dinamic_image_decide_url";
    private static final String CONFIG_IMAGE_ENABLE_SIZE_IN_LAYOUT_PARAMS = "config_image_enable_size_in_layout_params";
    private static final String CONFIG_IMAGE_KEY = "dinamic_image_impl";
    private static final String CONFIG_IMAGE_NEW_INTERFACE = "dinamic_image_new_interface";
    private static final String CONFIG_NEED_THROW_EXCEPTION = "dinamic_needThrowException";
    private static final String CONFIG_NEW_ORDER_SKIP_AUTO_SIZE_KEY = "dinamic_new_order_skip_auto_size";
    private static final String CONFIG_NEW_PIPELINE_CACHE_WHITE_LIST = "dinamic_new_pipeline_cache_white_list";
    private static final String CONFIG_NEW_QUERY_NODE_ID_BIZ_LIST = "dinamic_dx_new_query_node_by_id_white_biz_list";
    private static final String CONFIG_NEW_REFRESH_LAYOUT_WHITE_LIST = "dinamic_new_refresh_layout_white_list";
    private static final String CONFIG_OPEN_FIX_TMALL_TEMP_SCROLL = "dinamic_open_fix_tmall_temp_scroll";
    private static final String CONFIG_OPEN_LAYOUT_LISTDATA__PART_REFRESH = "open_layout_list_data_part_refresh";
    private static final String CONFIG_OPEN_RECYLERLAYOUT_PART_REFRESH = "open_recyclerlayout_part_refresh";
    private static final String CONFIG_OPTIMISE_UPDATE_WITH_ACTIONS = "dinamic_optimiseUpdateWithActions";
    private static final String CONFIG_OPT_EXPOSE_LOGIC = "dinamic_opt_expose_logic";
    private static final String CONFIG_ORIGINAL_WIDGET_CACHE_WHITE_LIST = "dinamic_original_widget_cache_white_list";
    private static final String CONFIG_PRE_RENDER_MIN_OS_VERSION = "dinamic_pre_render_min_os_version";
    private static final String CONFIG_RECYCLER_LAYOUT_PREFETCH_KEY = "dinamic_recycler_layout_prefetch_switch";
    private static final String CONFIG_RECYCLER_LAYOUT_STICKY_OFFSET = "dinamic_recycler_layout_sticky_offset";
    private static final String CONFIG_RELOAD_TEMP_ON_ROOT_NOT_LAYOUT_WHITE_LIST = "dinamic_reload_temp_root_not_layout_white_list";
    private static final String CONFIG_REMOVE_ALL_CHILDREN_KEY = "dinamic_remove_all_children";
    private static final String CONFIG_RENDER_VIEW_CHILD_EMPTY_MONITOR_WHITE_LIST = "dinamic_render_view_child_empty_monitor_white_list";
    private static final String CONFIG_REPORT_ROOT_NOT_LAYOUT = "dinamic_report_root_not_layout";
    private static final String CONFIG_REPORT_WIDGET_MAP = "dinamic_sync_report_widget_map";
    private static final String CONFIG_RL_CANCEL_OLD_EVENT_CHAIN = "dinamic_dx_cancel_old_event_chain";
    private static final String CONFIG_RL_LOAD_MORE_GONE_BLACK_BIZ_LIST_KEY = "dinamic_rl_load_more_gone_black_biz_list";
    private static final String CONFIG_RL_MEM_PERF_LRU_COUNT = "dinamic_rl_mem_perf_lru_count";
    private static final String CONFIG_RL_MEM_PERF_WHITE_LIST = "dinamic_rl_mem_perf_white_list";
    private static final String CONFIG_RL_REFRESH_PERF_WHITE_LIST = "dinamic_rl_refresh_perf_white_list";
    private static final String CONFIG_RRCYCLERLAYOUT_USE_NEW_INTERFACE = "dinamic_recyclerlayout_use_new_interface";
    private static final String CONFIG_SPACE_NAME = "group_dinamicX_common_android";
    private static final String CONFIG_SPACE_NAME_COMMON2 = "group_dinamicX_common_android_2";
    private static final String CONFIG_SPACE_NAME_ELDER = "group_dinamicx_elder";
    private static final String CONFIG_SPACE_NAME_IMAGE_CORNER = "group_dinamicx_image_corner";
    private static final String CONFIG_SPACE_NAME_NEW_PIPELINE_CACHE = "group_dinamicx_new_pipeline_cache";
    private static final String CONFIG_SPACE_NAME_NEW_REFRESH_LAYOUT = "group_dinamicx_new_refresh_layout";
    private static final String CONFIG_SPACE_NAME_REPORT_ROOT_NOT_LAYOUT_TRACE = "group_dinamicx_report_root_not_layout_trace";
    private static final String CONFIG_SPACE_NAME_RL_MEM_PERF = "group_dinamicx_rl_mem_perf";
    private static final String CONFIG_SPACE_NAME_STORAGE_PERF = "group_dinamicx_storage_perf";
    private static final String CONFIG_SPACE_NAME_TEXTVIEW = "group_dinamicx_textview";
    private static final String CONFIG_SUB_BIZTYPE_CONFIG = "dinamic_sub_biztype_config";
    private static final String CONFIG_SUPPORT_SOURCE_AUTO_ID = "supportSourceAutoId";
    private static final String CONFIG_SUPPORT_VIEW_REUSE_LIST = "dinamic_supportViewReuseList";
    private static final String CONFIG_SYNC_WIDGET_MAP_WHITE_LIST = "dinamic_sync_widget_map_white_list";
    private static final String CONFIG_USE_NEW_EVENT_CHAIN_LIST = "dinamic_use_new_eventchain_list";
    private static final String CONFIG_VIDEO_CONTROL_EXPAND_BLACK_BIZ_LIST_KEY = "dinamic_video_control_expand_black_biz_list";
    private static final String CONFIG_VIDEO_CONTROL_KEY = "dinamic_video_control_switch";
    private static final String CONFIG_VIDEO_VIEW_SWITCH_CONTROL = "dinamic_video_view_switch_control";
    private static final String CONFIG_VIEW_PAGER_LOW_MEMORY_KEEP_SIZE = "dinamic_viewpager_low_memory_keep_size";
    private static final String CONFIG_VM_BLACK_BIZ_LIST = "dinamic_dx_expr_vm_biz_list";
    private static final String CONFIG_ZOOMABLE_IMAGEVIEW_CONTROL = "dinamic_zoomable_imageview_control";
    private static final String DINAMIC_AUTO_LOOP_LONG_TIME = "dinamicAutoLoopLongTime";
    private static final String DINAMIC_BUGFIX_FOR_COUNTDOWN = "dinamic_bugfix_for_countdown";
    private static final String DINAMIC_BUGFIX_FOR_DOWNLOAD = "dinamic_bugfix_for_download";
    private static final String DINAMIC_BUGFIX_FOR_DOWNLOAD_FILE_WRITE = "dinamic_bugfix_for_download_file_write";
    private static final String DINAMIC_BUGFIX_FOR_POST_EVENT_CONCURRENT_MODIFY = "dinamic_bugfix_for_post_event_concurrent_modify";
    private static final String DINAMIC_BUGFIX_FOR_VIEW_PAGER = "dinamic_bugfix_for_viewpager";
    private static final String DINAMIC_CLEAR_TEXT_VIEW_LEAK_CACHE = "dinamic_clearTextViewLeakCache";
    private static final String DINAMIC_CLOSE_LOW_PHONE_APP_MONITOR = "dinamic_close_low_phone_app_monitor";
    private static final String DINAMIC_CLOSE_LOW_PHONE_APP_MONITOR_2 = "dinamic_close_low_phone_app_monitor_2";
    private static final String DINAMIC_CONST_FIX_REFRESH_VP_NEST = "dinamic_const_fix_refresh_vp_nest";
    private static final String DINAMIC_DATA_EXPRESSION_OPT = "dinamicDataExpressionOpt";
    private static final String DINAMIC_DEEP_CLONE_BINDINGX_ARGS = "dinamic_deep_clone_bindingx_args";
    private static final String DINAMIC_DOWNLOAD_OPTIMIZE = "dinamic_download_optimize";
    private static final String DINAMIC_DXAPPMONITOR_SAMPLE = "dinamic_dxappmonitor_sample";
    private static final String DINAMIC_ELDER_WHITE_LIST = "dinamic_elder_white_list";
    private static final String DINAMIC_EMBAD_TEMPLATE_BUGFIX = "dinamic_embad_template_bugfix";
    private static final String DINAMIC_ENABLE_AUTO_PLAY_CONTROL_FOR_RL_EVENT = "dinamic_enable_auto_play_control_for_rLEvent";
    private static final String DINAMIC_ENABLE_EVENTCHAIN_FULL_TRACE = "dinamic_enable_event_chain_full_trace";
    private static final String DINAMIC_ENABLE_REMOTE_DOWNLOAD_DISTINCT = "dinamic_enable_remote_download_distinct";
    private static final String DINAMIC_ENABLE_STORAGE_PERF = "dinamic_enable_storage_perf";
    private static final String DINAMIC_ENGINE_CONTEXT_WEAK = "dinamic_engineContextWeak";
    private static final String DINAMIC_FILTER_DIRTY_TEMPLATE = "dinamic_filter_dirty_template";
    private static final String DINAMIC_FIX_GRID_LAYOUT_PART_REFRESH = "dinamic_fixGridLayoutPartRefresh";
    private static final String DINAMIC_FIX_MEGA_THREAD = "dinamic_fix_mega_thread";
    private static final String DINAMIC_FIX_NESTEDSCORLLVIEW_SCROLL = "dinamic_fix_nestedscorllview_scroll";
    private static final String DINAMIC_FIX_PRE_RENDER_JUDGMENT = "dinamic_fix_preRender_judgment";
    private static final String DINAMIC_FIX_REFRESH_LAYOUT_LOAD_MORE_GESTURE = "dinamic_fix_refresh_layout_load_more_gesture";
    private static final String DINAMIC_FIX_REPEAT_RENDER = "dinamicFixRepeatRender";
    private static final String DINAMIC_FIX_RL_INSERT_USER_ID = "dinamicFixRLInsertUserId";
    private static final String DINAMIC_FIX_SCROLL_CHILD_VIDEO = "dinamicFixScrollChildVideo";
    private static final String DINAMIC_FIX_SCROLL_LISTENER_RL_INSTANCE = "dinamic_fix_scroll_listener_rl_instance";
    private static final String DINAMIC_FIX_SECURITY = "dinamic_fix_security";
    private static final String DINAMIC_FIX_SIMPLE_PARSE_BUG = "dinamic_fix_simple_parse_bug";
    private static final String DINAMIC_FIX_SLIDER_EXPOSE = "dinamicFixSliderExpose";
    private static final String DINAMIC_FIX_STICKY_BUG = "dinamic_fix_sticky_bug";
    private static final String DINAMIC_FIX_STICKY_HOLDER_SCRAP = "dinamic_fix_sticky_holder_scrap";
    private static final String DINAMIC_FIX_STICKY_NESTED_SCROLL = "dinamic_fix_sticky_nested_scroll";
    private static final String DINAMIC_FIX_THREAD_LOCAL_PIPELINE = "dinamicFixThreadLocalPipeline";
    private static final String DINAMIC_FIX_UPDATE_RL_GAP = "dinamic_fix_update_rl_gap";
    private static final String DINAMIC_FLATTEN_OPT = "dinamicFlattenOpt";
    private static final String DINAMIC_GLOBAL_CONFIG = "dinamic_global_config";
    private static final String DINAMIC_LANGUAGE_BUGFIX = "dinamicLanguagebugfix";
    private static final String DINAMIC_LANGUAGE_LOADER_SWITCH = "dinamicLanguageLoaderSwitch";
    private static final String DINAMIC_LANGUAGE_LOG_SWITCH = "dinamicLanguageLogSwitch";
    private static final String DINAMIC_LANGUAGE_OPT = "dinamicLanguageOpt";
    private static final String DINAMIC_LANGUAGE_PERF_OPT = "dinamicLanguagePerfOpt";
    private static final String DINAMIC_MERGE_DOWNLOAD_OPTIMIZE = "dinamic_merge_download_optimize";
    private static final String DINAMIC_NEED_CHECK_SDK_INIT = "dinamic_need_check_sdk_init";
    private static final String DINAMIC_NEED_CLOSE_PREFETCH = "dinamicNeedClosePrefetch";
    private static final String DINAMIC_NEW_RICH_TEXT_IMAGE_INTERFACE = "dinamic_new_rich_text_image_interface";
    private static final String DINAMIC_NODE_PARSER_ON_PROCESS_REMOTE_TEMPLTE = "dinamic_node_parser_on_process_remote_templte";
    private static final String DINAMIC_OPEN_FETCH_TEMPLATE_LOG = "dinamic_open_fetch_template_log";
    private static final String DINAMIC_OPEN_FOLD_DEVICES_SCREEN_TYPE = "dinamic_openFoldDevicesScreenType";
    private static final String DINAMIC_OPEN_GONE_VIEW_RECYCLE = "dinamic_openGoneViewRecycle";
    private static final String DINAMIC_OPEN_OPTIMIZE_AB = "dinamic_open_optimize_ab";
    private static final String DINAMIC_OPEN_OPTIMIZE_IMAGE_AB = "dinamic_open_optimize_image_ab";
    private static final String DINAMIC_OPEN_OPTIMIZE_LAUNCHER = "dinamic_open_optimize_launcher";
    private static final String DINAMIC_OPTIMISE_TEMPLATE_DATA = "dinamic_optimiseTemplateData";
    private static final String DINAMIC_OPTIMISE_TEMPLATE_MANAGER = "dinamic_optimiseTemplateManager";
    private static final String DINAMIC_OPTIMIZE_SCROLLERLAYOUT_TOUCH = "dinamic_optimizeScrollTouch";
    private static final String DINAMIC_PREDOWNLOAD_OPEN = "dinamicPreDownloadOpen";
    private static final String DINAMIC_PRERENDER_RECYCLERLAYOUT = "dinamic_prerender_recyclerlayout";
    private static final String DINAMIC_RECYCLERLAYOUT_SAVEINSTANCE_BUGFIX = "dinamicRecyclerlayoutSaveinstanceBugfix";
    private static final String DINAMIC_REMOVE_AK_DEPENDENCY = "dinamicRemoveAKDependency";
    private static final String DINAMIC_REMOVE_WHEN_FILE_IS_INVALID = "removeWhenFileIsInvalid";
    private static final String DINAMIC_RENDER_MANAGER_INDEX_OUT = "dinamic_renderManagerIndexOut";
    private static final String DINAMIC_RL_EVENT_CANCEL_NOT_SAME_NODE = "dinamic_rl_event_cancel_not_same_node";
    private static final String DINAMIC_STOP_SIGNAL_BACKGROUND = "dinamic_stop_signal_background";
    private static final String DINAMIC_STORAGE_PERF_BLACK_LIST = "dinamic_storage_perf_black_list";
    private static final String DINAMIC_STORAGE_PERF_CLEAN = "dinamic_storage_perf_clean";
    private static final String DINAMIC_STORAGE_PERF_DIRTY_BIZTYPE_WHITE_LIST = "dinamic_storage_perf_dirty_biztype_white_list";
    private static final String DINAMIC_STORAGE_PERF_WHITE_LIST = "dinamic_storage_perf_white_list";
    private static final String DINAMIC_STORAGE_TEMPLATE_REPORT_SIZE = "dinamic_storage_template_report_size";
    private static final String DINAMIC_SUPPORT_OTHER_CONTAINER_PARSER = "dinamic_supportOtherContainerParser";
    private static final String DINAMIC_SUPPORT_RL_UPDATE_ITEMS_REFRESH_PART = "dinamic_support_rl_update_items_refresh_part";
    private static final String DINAMIC_SUPPORT_UPDATE_ITEM_WITH_DATA_OPTION = "dinamic_supportUpdateItemWithDataOption";
    private static final String DINAMIC_TABHEADER_OPTIMIZE = "dinamic_tabheader_optimize";
    private static final String DINAMIC_TARGET_PERFORMANCE_TEMPLATE_LIST = "dinamic_target_performance_template_list";
    private static final String DINAMIC_TARGET_PERFORMANCE_TEMPLATE_SAMPLE = "dinamic_target_performance_template_sample";
    private static final String DINAMIC_TEMPLATE_CLEAR_WHITE_LIST = "dinamic_template_clear_white_list";
    private static final String DINAMIC_TEMPLATE_REUSE_AUTO_ID_WHITE_LIST = "dinamic_template_reuse_auto_white_list";
    private static final String DINAMIC_THREAD_OPTIMIZE = "dinamic_thread_optimize";
    private static final String DINAMIC_THROW_IMAGE_CRASH = "dinamicThrowImageCrash";
    private static final String DINAMIC_UIKIT_ICONFONT_MAPPING = "dinamic_uikit_iconfont_mapping";
    private static final String DINAMIC_VIRTUAL_THREAD_ACCESS = "dinamic_virtual_thread_access";
    private static final String DX_BUTTER_ENABLE = "dx_butter_enable";
    private static final String FIX_BUG_VP_REFRESH = "dinamic_fix_vp_refresh_bug";
    private static final String FIX_CONTROL_EVENT_CENTER_CRASH = "dinamic_fixControlEventCenterCrash";
    private static final String FIX_SIMPLE_PIPELINE_VIEW_REF = "dinamic_fixSimplePipelineViewRef";
    private static final String FIX_VIDEO_CONTROL_FIND_VIEW_POSITION_CRASH = "dinamic_fixVideoControlFindViewPositionCrash";
    private static final String NEED_CHECK_PRE_RENDER_MANUFACTURER = "needCheckPreRenderManufacturer";
    private static final String SUB_BIZ_KEY = "subBiz";
    private static final String TAG = "DXConfigCenter";
    private static final String TEXTVIEW_FONT_CONFIG = "dx_textview_font_config";
    private static final String TEXTVIEW_FONT_PHONE_CONFIG = "dx_textview_font_phone_config";
    private static final String TEXTVIEW_FONT_ROM_CONFIG = "dx_textview_font_rom_config";
    private static final String TEXTVIEW_FONT_SWITCH = "dx_textview_font_switch";
    private static final String TEXTVIEW_FONT_UT_SWITCH = "dx_textview_font_ut_switch";
    private static final String USE_NEW_EVENT_CHAIN_CONTEXT = "dinamic_useNewEventChainContext";
    private static boolean checkEventChainExecuteThread = true;
    private static Boolean dxEnableMeasureCache = null;
    private static List<String> dxExprVMBizList = null;
    private static List<String> dxUseNewQueryNodeByIdWhiteBizList = null;
    private static List<String> elderWhiteList = null;
    private static Boolean enableEngineLifeCycleMonitor = null;
    private static boolean enableEventChainFullTreace = true;
    private static boolean enableImageNewInterface = false;
    private static Boolean enableImageSpanAdaptiveRadio = null;
    private static Boolean enableLowMemoryCallback = null;
    private static Boolean enableLowMemoryMonitor = null;
    private static boolean enableOpenNewPipelineCache = false;
    private static boolean enableReadWriteWidgetMap = false;
    private static boolean enableRemoteDownloadDistinct = true;
    private static boolean enableReportRootNotLayout = false;
    private static boolean enableWidgetViewCreateNull = true;
    private static List<String> fixPartRefreshWhiteList = null;
    private static boolean fixRenderManagerIndexOut = true;
    private static List<String> fixScrollConflictWithAngleWhiteList = null;
    private static Boolean fixStickyHolderScrap = null;
    private static List<String> fixSwipeRefreshReachTop = null;
    private static List<String> fixTabRenderScrollWhiteList = null;
    private static List<String> imageBlackList = null;
    private static List<String> imageWhiteList = null;
    private static boolean isOpenRecyclerLayoutPrefetch = true;
    private static boolean isOpenVideoControl = true;
    private static Boolean isSwitchVideoViewControl = null;
    private static boolean isUseTypefaceFinal = false;
    private static List<String> newPipelineCacheWhiteList = null;
    private static List<String> newRefreshLayoutWhiteList = null;
    private static boolean openDiffRateFix = true;
    private static boolean openFixImageApiSequence = true;
    private static boolean openFixImageCorner = false;
    private static List<String> openFixNestedScrollStateBlackBizList = null;
    private static boolean openFixTabState = true;
    private static boolean openFixTmallTempScroll = true;
    private static boolean openImageDecideUrl = true;
    private static boolean openNewOrderSkipAutoSize = true;
    private static Map<String, Integer> originalWidgetCacheWhiteList = null;
    private static int recyclerLayoutStickyOffset = 5;
    private static boolean removeAllChildren = false;
    private static List<String> renderViewChildEmptyMonitorWhiteList = null;
    private static List<String> rlLoadMoreGoneBlackBizList = null;
    private static JSONObject subBizTypeConfig = null;
    private static List<String> supportViewReuseList = null;
    private static List<String> templateReuseAutoIdWhiteList = null;
    private static boolean textviewFontUTSwitch = false;
    private static boolean useNewEventChainContext = false;
    private static boolean useNewEventChainList = true;
    private static List<String> videoControlExpandBlackBizList;
    private static Boolean zoomableImageViewControl;
    private static List<String> rlMemPerfWhiteList = new ArrayList();
    private static int rlMemPerfLruCount = 30;
    private static boolean enableEventChainDataParserReflection = true;
    public static boolean needThrowException = false;
    private static boolean openFixViewPagerBroadcast = true;
    private static boolean enableTextViewFontPadding = true;
    private static boolean enableBlockMetric = false;
    private static boolean optimiseUpdateWithActions = true;
    private static boolean supportUpdateItemWithDataOption = true;
    private static boolean fixGridLayoutPartRefresh = true;
    private static boolean supportOtherContainerParser = true;
    private static boolean engineContextWeak = true;
    private static boolean optimiseTemplateManager = true;
    private static boolean optimiseTemplateData = true;
    private static boolean openGoneViewRecycle = false;
    private static boolean openFoldDevicesScreenType = true;
    private static boolean enableVideoPlayValidate = true;
    private static List<String> rlRefreshPerfWhiteList = new ArrayList();
    private static List<String> reloadTempRootNotLayoutWhiteList = new ArrayList();
    private static List<String> syncWidgetMapWhiteList = new ArrayList();
    private static boolean reportWidgetMap = true;
    private static List<String> dx2PreRenderBlackList = new ArrayList();
    private static boolean enableDx2PreRender = true;
    private static List<String> dx3PreRenderBlackList = new ArrayList();
    private static boolean enableDx3PreRender = true;
    private static int preRenderMinOSVersion = 28;
    private static boolean needOptExposeLogic = true;
    private static boolean clearTextViewLeakCache = true;
    private static boolean optimizeScrollTouch = true;
    private static Double dxAppMonitorSample = null;
    private static Set<String> targetPerformanceTemplateList = null;
    private static Double targetPerformanceTemplateSample = null;
    private static boolean fixGifCorner = true;
    private static boolean fixViewReusePoolConfigNull = true;
    private static boolean fixTmallMultiTabSticky = true;
    private static Boolean rlCancelOldEventChain = null;
    private static Boolean supportSourceAutoId = null;
    private static Boolean fixSecurity = null;
    private static Integer viewPagerLowMemoryKeepSize = 3;
    private static Boolean imageEnableSizeInLayoutParams = null;
    private static Boolean containerExposeStateStore = null;
    private static Boolean fixDatasourceManagerClone = null;
    private static Boolean fixMeasureOnLayout = null;
    private static Boolean fixControlEventCenterCrash = null;
    private static Boolean fixSimplePipelineViewRef = null;
    private static Boolean fixVideoControlFindViewPositionCrash = null;
    private static Boolean fixVPRefreshBug = null;
    private static Boolean dinamicFixSimpleParseBug = null;
    private static Boolean fixNestedscorllviewScroll = null;
    private static Boolean rlEventCancelNotSameNode = null;
    private static Boolean fixScrollListenerRLInstance = null;
    private static Boolean fixStickyBug = null;
    private static Boolean needCheckPreRenderManufacturer = null;
    private static Boolean isHuaWeiRom910 = null;
    private static Boolean enableAutoPlayControlForRLEvent = null;
    private static Boolean stopSignalBackground = null;
    private static Boolean fixRefreshLayoutLoadMoreGesture = null;
    private static Boolean fixStickyNestedScroll = null;
    private static Boolean enableStoragePerf = null;
    private static List<String> storagePerfWhiteList = null;
    private static List<String> storagePerfDirtyBizTypeWhiteList = null;
    private static JSONArray storagePerfBlackList = null;
    private static int storageTemplateReportSize = 20;
    private static Boolean storagePerfClean = null;
    private static JSONObject globalConfig = null;
    private static JSONArray templateClearWhiteList = null;
    private static Boolean filterDirtyTemplate = null;
    private static Boolean deepCloneBindingxArgs = null;
    private static Boolean supportRLUpdateItemsRefreshPart = null;
    private static Boolean bugfixForDownload = null;
    private static Boolean bugfixForViewPager = null;
    private static Boolean bugfixForPostEventConcurrentModify = null;
    private static Boolean fixRefreshVpNestError = null;
    private static Boolean newRichTextImageInterface = null;
    private static Boolean dinamicThreadOptimize = null;
    private static Boolean dinamicNodeParserOnProcessRemoteTemplte = null;
    private static Boolean dinamicNeedCheckSdkInit = null;
    private static Boolean dinamicOpenOptimizeAB = null;
    private static Boolean dinamicOpenOptimizeImageAB = null;
    private static Boolean dinamicOpenOptimizeLauncher = null;
    private static Boolean dinamicOpenFetchTemplateLog = null;
    private static Boolean dinamicCloseLowPhoneAppMonitor = null;
    private static Boolean dinamicCloseLowPhoneAppMonitor2 = null;
    private static Boolean dinamicBugfixForDownloadFileWrite = null;
    private static Boolean dinamicBugfixForCountdown = null;
    private static Boolean dinamicDownloadOptimize = null;
    private static Boolean dinamicPrerenderRecyclerlayout = null;
    private static Boolean dinamicMergeDownloadOptimize = null;
    private static Boolean dinamicVirtualThreadAccess = null;
    private static Boolean dinamicTabheaderOptimize = null;
    private static Boolean dinamicUikitIconfontMapping = null;
    private static Boolean dinamicFixMegaThread = null;
    private static Boolean dinamicEmbadTemplateBugfix = null;
    private static List<String> fixUpdateRLGapWhiteList = null;
    private static Boolean dinamicPreRenderJudgmentBugfix = null;
    private static Boolean dinamicRecyclerlayoutSaveinstanceBugfix = null;
    private static Boolean dinamicFixThreadLocalPipeline = null;
    private static Boolean dinamicNeedClosePrefetch = null;
    private static Boolean dinamicAutoLoopLongTime = null;
    private static Boolean dinamicFixRepeatRender = null;
    private static Boolean dinamicFixRLInsertUserId = null;
    private static Boolean dinamicFixSliderExpose = null;
    private static Boolean dinamicFlattenOpt = null;
    private static Boolean dinamicFixScrollChildVideo = null;
    private static Boolean dinamicLanguageOpt = null;
    private static Boolean dinamicDataExpressionOpt = null;
    private static Boolean dinamicLanguageBugfix = null;
    private static Boolean dinamicLanguagePerfOpt = null;
    private static Boolean dinamicLanguageLogSwitch = null;
    private static Boolean dinamicLanguageLoaderSwitch = null;
    private static Boolean throwImageCrash = null;
    private static Boolean removeAKDependency = null;
    private static Boolean preDownloadOpen = null;
    private static Boolean removeWhenFileIsInvalid = null;
    public static boolean fixOpen = true;
    private static Boolean dxButterEnable = null;

    public static boolean isFixDatasourceManagerClone() {
        return false;
    }

    public static void registerConfigListener() {
        final DXConfigProxy dXConfigProxy = new DXConfigProxy();
        dXConfigProxy.registerListener(new String[]{CONFIG_SPACE_NAME}, new IConfigChangeListener() { // from class: com.taobao.android.dinamicx.config.DXConfigCenter.1
            @Override // com.taobao.android.dinamicx.config.IConfigChangeListener
            public void onConfigUpdate(String str, Map<String, String> map) {
                if (DXConfigCenter.CONFIG_SPACE_NAME.equals(str)) {
                    try {
                        List unused = DXConfigCenter.imageWhiteList = Arrays.asList(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_IMAGE_KEY, "subscription").trim().split(SymbolExpUtil.SYMBOL_COMMA));
                        boolean unused2 = DXConfigCenter.enableImageNewInterface = Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_IMAGE_NEW_INTERFACE, "false").trim());
                        DXConfigCenter.initTextViewFontConfig();
                        boolean unused3 = DXConfigCenter.enableRemoteDownloadDistinct = Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_ENABLE_REMOTE_DOWNLOAD_DISTINCT, "true").trim());
                        boolean unused4 = DXConfigCenter.enableEventChainFullTreace = Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_ENABLE_EVENTCHAIN_FULL_TRACE, "true").trim());
                        boolean unused5 = DXConfigCenter.isOpenVideoControl = Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_VIDEO_CONTROL_KEY, "true").trim());
                        boolean unused6 = DXConfigCenter.removeAllChildren = Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_REMOVE_ALL_CHILDREN_KEY, "false").trim());
                        boolean unused7 = DXConfigCenter.isOpenRecyclerLayoutPrefetch = Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_RECYCLER_LAYOUT_PREFETCH_KEY, "true").trim());
                        boolean unused8 = DXConfigCenter.openImageDecideUrl = Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_IMAGE_DECIDE_URL_KEY, "true").trim());
                        boolean unused9 = DXConfigCenter.openNewOrderSkipAutoSize = Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_NEW_ORDER_SKIP_AUTO_SIZE_KEY, "true").trim());
                        int unused10 = DXConfigCenter.recyclerLayoutStickyOffset = Integer.parseInt(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_RECYCLER_LAYOUT_STICKY_OFFSET, "5").trim());
                        List unused11 = DXConfigCenter.dxExprVMBizList = Arrays.asList(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_VM_BLACK_BIZ_LIST, "guangguang").trim().split(SymbolExpUtil.SYMBOL_COMMA));
                        boolean unused12 = DXConfigCenter.enableWidgetViewCreateNull = Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_ENABLE_WIDGET_VIEW_CREATE_NULL_KEY, "true").trim());
                        List unused13 = DXConfigCenter.dxUseNewQueryNodeByIdWhiteBizList = Arrays.asList(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_NEW_QUERY_NODE_ID_BIZ_LIST, "subscription").trim().split(SymbolExpUtil.SYMBOL_COMMA));
                        boolean unused14 = DXConfigCenter.openFixTmallTempScroll = Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_OPEN_FIX_TMALL_TEMP_SCROLL, "true").trim());
                        boolean unused15 = DXConfigCenter.openDiffRateFix = Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_DIFF_RATE_FIX_KEY, "true").trim());
                        boolean unused16 = DXConfigCenter.openFixTabState = Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_FIX_TAB_STATE_KEY, "true").trim());
                        List unused17 = DXConfigCenter.rlLoadMoreGoneBlackBizList = Arrays.asList(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_RL_LOAD_MORE_GONE_BLACK_BIZ_LIST_KEY, "").trim().split(SymbolExpUtil.SYMBOL_COMMA));
                        List unused18 = DXConfigCenter.videoControlExpandBlackBizList = Arrays.asList(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_VIDEO_CONTROL_EXPAND_BLACK_BIZ_LIST_KEY, "guess,homepage,mytaobao").trim().split(SymbolExpUtil.SYMBOL_COMMA));
                        boolean unused19 = DXConfigCenter.openFixImageApiSequence = Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_FIX_IMAGE_API_SEQUENCE, "true").trim());
                        List unused20 = DXConfigCenter.openFixNestedScrollStateBlackBizList = Arrays.asList(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_FIX_NESTED_SCROLL_STATE_BLACK_BIZ_LIST_KEY, "").trim().split(SymbolExpUtil.SYMBOL_COMMA));
                        boolean unused21 = DXConfigCenter.fixRenderManagerIndexOut = Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_RENDER_MANAGER_INDEX_OUT, "true").trim());
                        boolean unused22 = DXConfigCenter.useNewEventChainContext = Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.USE_NEW_EVENT_CHAIN_CONTEXT, "false").trim());
                        boolean unused23 = DXConfigCenter.useNewEventChainList = Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_USE_NEW_EVENT_CHAIN_LIST, "true").trim());
                        boolean unused24 = DXConfigCenter.enableEventChainDataParserReflection = Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_EVENT_CHAIN_DATA_PARSER_REFLECTION, "true").trim());
                        boolean unused25 = DXConfigCenter.checkEventChainExecuteThread = Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_CHECK_EVENT_CHAIN_EXECUTE_THREAD, "true").trim());
                        DXConfigCenter.needThrowException = Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_NEED_THROW_EXCEPTION, "false").trim());
                        boolean unused26 = DXConfigCenter.openFixViewPagerBroadcast = Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_FIX_VIEWPAGER_BROADCAST, "true").trim());
                        boolean unused27 = DXConfigCenter.enableTextViewFontPadding = Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_ENABLE_TEXTVIEW_FONT_PADDING, "true").trim());
                        boolean unused28 = DXConfigCenter.enableBlockMetric = Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_ENABLE_BLOCK_METRIC, "false").trim());
                        boolean unused29 = DXConfigCenter.optimiseUpdateWithActions = Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_OPTIMISE_UPDATE_WITH_ACTIONS, "true").trim());
                        boolean unused30 = DXConfigCenter.supportUpdateItemWithDataOption = Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_SUPPORT_UPDATE_ITEM_WITH_DATA_OPTION, "true").trim());
                        boolean unused31 = DXConfigCenter.fixGridLayoutPartRefresh = Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_FIX_GRID_LAYOUT_PART_REFRESH, "true").trim());
                        boolean unused32 = DXConfigCenter.supportOtherContainerParser = Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_SUPPORT_OTHER_CONTAINER_PARSER, "true").trim());
                        boolean unused33 = DXConfigCenter.engineContextWeak = Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_ENGINE_CONTEXT_WEAK, "true").trim());
                        boolean unused34 = DXConfigCenter.optimiseTemplateManager = Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_OPTIMISE_TEMPLATE_MANAGER, "true").trim());
                        boolean unused35 = DXConfigCenter.optimiseTemplateData = Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_OPTIMISE_TEMPLATE_DATA, "true").trim());
                        boolean unused36 = DXConfigCenter.openGoneViewRecycle = Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_OPEN_GONE_VIEW_RECYCLE, "false").trim());
                        boolean unused37 = DXConfigCenter.openFoldDevicesScreenType = Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_OPEN_FOLD_DEVICES_SCREEN_TYPE, "true").trim());
                        List unused38 = DXConfigCenter.supportViewReuseList = Arrays.asList(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_SUPPORT_VIEW_REUSE_LIST, "subscription,alimp_message,iCart,mytaobao,live_channel_flexalocal,live_channel_flexaremote").trim().split(SymbolExpUtil.SYMBOL_COMMA));
                        boolean unused39 = DXConfigCenter.enableVideoPlayValidate = Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_ENABLE_VIDEO_PLAY_VALIDATE, "true").trim());
                        List unused40 = DXConfigCenter.rlRefreshPerfWhiteList = Arrays.asList(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_RL_REFRESH_PERF_WHITE_LIST, "alimp_message").trim().split(SymbolExpUtil.SYMBOL_COMMA));
                        List unused41 = DXConfigCenter.reloadTempRootNotLayoutWhiteList = Arrays.asList(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_RELOAD_TEMP_ON_ROOT_NOT_LAYOUT_WHITE_LIST, "").trim().split(SymbolExpUtil.SYMBOL_COMMA));
                        boolean unused42 = DXConfigCenter.enableReportRootNotLayout = Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_REPORT_ROOT_NOT_LAYOUT, "false").trim());
                        List unused43 = DXConfigCenter.syncWidgetMapWhiteList = Arrays.asList(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_SYNC_WIDGET_MAP_WHITE_LIST, "").trim().split(SymbolExpUtil.SYMBOL_COMMA));
                        boolean unused44 = DXConfigCenter.enableReadWriteWidgetMap = Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_ENABLE_READ_WRITE_WIDGET_MAP, "false").trim());
                        boolean unused45 = DXConfigCenter.reportWidgetMap = Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_REPORT_WIDGET_MAP, "true").trim());
                        List unused46 = DXConfigCenter.dx2PreRenderBlackList = Arrays.asList(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_DX2_PRE_RENDER_BLACK_LIST, "").trim().split(SymbolExpUtil.SYMBOL_COMMA));
                        List unused47 = DXConfigCenter.dx3PreRenderBlackList = Arrays.asList(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_DX3_PRE_RENDER_BLACK_LIST, "").trim().split(SymbolExpUtil.SYMBOL_COMMA));
                        boolean unused48 = DXConfigCenter.enableDx2PreRender = Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_ENABLE_DX2_PRE_RENDER, "true").trim());
                        boolean unused49 = DXConfigCenter.enableDx3PreRender = Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_ENABLE_DX3_PRE_RENDER, "true").trim());
                        boolean unused50 = DXConfigCenter.clearTextViewLeakCache = Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_CLEAR_TEXT_VIEW_LEAK_CACHE, "true").trim());
                        int unused51 = DXConfigCenter.preRenderMinOSVersion = Integer.parseInt(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_PRE_RENDER_MIN_OS_VERSION, String.valueOf(28)).trim());
                        boolean unused52 = DXConfigCenter.needOptExposeLogic = Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_OPT_EXPOSE_LOGIC, "true").trim());
                        boolean unused53 = DXConfigCenter.optimizeScrollTouch = Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_OPTIMIZE_SCROLLERLAYOUT_TOUCH, "true").trim());
                        List unused54 = DXConfigCenter.fixTabRenderScrollWhiteList = Arrays.asList(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_FIX_TAB_RENDER_SCROLL_WHITE_LIST, "subscription").trim().split(SymbolExpUtil.SYMBOL_COMMA));
                        boolean unused55 = DXConfigCenter.fixGifCorner = Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_FIX_GIF_CORNER, "true").trim());
                        List unused56 = DXConfigCenter.fixScrollConflictWithAngleWhiteList = Arrays.asList(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_FIX_SCROLL_CONFLICT_WITH_ANGLE_WHITE_LIST, "subscription").trim().split(SymbolExpUtil.SYMBOL_COMMA));
                        boolean unused57 = DXConfigCenter.fixTmallMultiTabSticky = Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_FIX_TMALL_MULTI_TAB_STICKY, "true").trim());
                        List unused58 = DXConfigCenter.renderViewChildEmptyMonitorWhiteList = Arrays.asList(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_RENDER_VIEW_CHILD_EMPTY_MONITOR_WHITE_LIST, "subscription").trim().split(SymbolExpUtil.SYMBOL_COMMA));
                        List unused59 = DXConfigCenter.fixPartRefreshWhiteList = Arrays.asList(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_FIX_PART_REFRESH_ERROR, "subscription").trim().split(SymbolExpUtil.SYMBOL_COMMA));
                        Boolean unused60 = DXConfigCenter.rlCancelOldEventChain = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_RL_CANCEL_OLD_EVENT_CHAIN, "true").trim()));
                        Boolean unused61 = DXConfigCenter.supportSourceAutoId = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_SUPPORT_SOURCE_AUTO_ID, "true").trim()));
                        DXSharedPreferenceUtil.putString(DinamicXEngine.getApplicationContext(), DXConfigCenter.CONFIG_ORIGINAL_WIDGET_CACHE_WHITE_LIST, dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_ORIGINAL_WIDGET_CACHE_WHITE_LIST, "").trim());
                        boolean unused62 = DXConfigCenter.fixViewReusePoolConfigNull = Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_FIX_VIEW_REUSE_POOL_CONFIG_NULL, "true").trim());
                        Boolean unused63 = DXConfigCenter.fixSecurity = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_FIX_SECURITY, "true").trim()));
                        Integer unused64 = DXConfigCenter.viewPagerLowMemoryKeepSize = Integer.valueOf(Integer.parseInt(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_VIEW_PAGER_LOW_MEMORY_KEEP_SIZE, "3").trim()));
                        Boolean unused65 = DXConfigCenter.imageEnableSizeInLayoutParams = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_IMAGE_ENABLE_SIZE_IN_LAYOUT_PARAMS, "false").trim()));
                        Boolean unused66 = DXConfigCenter.containerExposeStateStore = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_CONTAINER_EXPOSE_STATE_STORE, "true").trim()));
                        Boolean unused67 = DXConfigCenter.fixDatasourceManagerClone = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_FIX_DATASOURCE_MANAGER_CLONE, "true").trim()));
                        Boolean unused68 = DXConfigCenter.fixMeasureOnLayout = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_FIX_MEASURE_ON_LAYOUT, "true").trim()));
                        List unused69 = DXConfigCenter.fixSwipeRefreshReachTop = Arrays.asList(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_FIX_SWIPE_REFRESH_REACH_TOP, "live_channel").trim().split(SymbolExpUtil.SYMBOL_COMMA));
                        Boolean unused70 = DXConfigCenter.fixControlEventCenterCrash = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.FIX_CONTROL_EVENT_CENTER_CRASH, "true").trim()));
                        Boolean unused71 = DXConfigCenter.fixSimplePipelineViewRef = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.FIX_SIMPLE_PIPELINE_VIEW_REF, "true").trim()));
                        Boolean unused72 = DXConfigCenter.fixVideoControlFindViewPositionCrash = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.FIX_VIDEO_CONTROL_FIND_VIEW_POSITION_CRASH, "true").trim()));
                        Boolean unused73 = DXConfigCenter.fixVPRefreshBug = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.FIX_BUG_VP_REFRESH, "true").trim()));
                        Boolean unused74 = DXConfigCenter.dinamicFixSimpleParseBug = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_FIX_SIMPLE_PARSE_BUG, "true").trim()));
                        Boolean unused75 = DXConfigCenter.fixNestedscorllviewScroll = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_FIX_NESTEDSCORLLVIEW_SCROLL, "true").trim()));
                        Boolean unused76 = DXConfigCenter.rlEventCancelNotSameNode = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_RL_EVENT_CANCEL_NOT_SAME_NODE, "true").trim()));
                        Boolean unused77 = DXConfigCenter.fixScrollListenerRLInstance = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_FIX_SCROLL_LISTENER_RL_INSTANCE, "true").trim()));
                        Boolean unused78 = DXConfigCenter.fixStickyBug = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_FIX_STICKY_BUG, "true").trim()));
                        Boolean unused79 = DXConfigCenter.needCheckPreRenderManufacturer = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.NEED_CHECK_PRE_RENDER_MANUFACTURER, "true").trim()));
                        List unused80 = DXConfigCenter.templateReuseAutoIdWhiteList = Arrays.asList(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_TEMPLATE_REUSE_AUTO_ID_WHITE_LIST, "alimp_message").trim().split(SymbolExpUtil.SYMBOL_COMMA));
                        Boolean unused81 = DXConfigCenter.fixRefreshLayoutLoadMoreGesture = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_FIX_REFRESH_LAYOUT_LOAD_MORE_GESTURE, "true").trim()));
                        Boolean unused82 = DXConfigCenter.fixStickyNestedScroll = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_FIX_STICKY_NESTED_SCROLL, "true").trim()));
                        Boolean unused83 = DXConfigCenter.stopSignalBackground = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_STOP_SIGNAL_BACKGROUND, "true").trim()));
                        Boolean unused84 = DXConfigCenter.enableAutoPlayControlForRLEvent = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_ENABLE_AUTO_PLAY_CONTROL_FOR_RL_EVENT, "true").trim()));
                        Boolean unused85 = DXConfigCenter.deepCloneBindingxArgs = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_DEEP_CLONE_BINDINGX_ARGS, "true").trim()));
                        Boolean unused86 = DXConfigCenter.supportRLUpdateItemsRefreshPart = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_SUPPORT_RL_UPDATE_ITEMS_REFRESH_PART, "true").trim()));
                        Boolean unused87 = DXConfigCenter.bugfixForDownload = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_BUGFIX_FOR_DOWNLOAD, "true").trim()));
                        Boolean unused88 = DXConfigCenter.bugfixForViewPager = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_BUGFIX_FOR_VIEW_PAGER, "true").trim()));
                        Boolean unused89 = DXConfigCenter.bugfixForPostEventConcurrentModify = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_BUGFIX_FOR_POST_EVENT_CONCURRENT_MODIFY, "true").trim()));
                        Boolean unused90 = DXConfigCenter.fixRefreshVpNestError = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_CONST_FIX_REFRESH_VP_NEST, "true").trim()));
                        Boolean unused91 = DXConfigCenter.dinamicThreadOptimize = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_THREAD_OPTIMIZE, "true").trim()));
                        Boolean unused92 = DXConfigCenter.newRichTextImageInterface = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_NEW_RICH_TEXT_IMAGE_INTERFACE, "true").trim()));
                        Boolean unused93 = DXConfigCenter.dinamicNodeParserOnProcessRemoteTemplte = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_NODE_PARSER_ON_PROCESS_REMOTE_TEMPLTE, "true").trim()));
                        Boolean unused94 = DXConfigCenter.dinamicNeedCheckSdkInit = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_NEED_CHECK_SDK_INIT, "true").trim()));
                        Boolean unused95 = DXConfigCenter.dinamicOpenOptimizeAB = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_OPEN_OPTIMIZE_AB, "true").trim()));
                        Boolean unused96 = DXConfigCenter.dinamicOpenOptimizeImageAB = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_OPEN_OPTIMIZE_AB, "true").trim()));
                        Boolean unused97 = DXConfigCenter.dinamicOpenOptimizeLauncher = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_OPEN_OPTIMIZE_LAUNCHER, "true").trim()));
                        Boolean unused98 = DXConfigCenter.dinamicOpenFetchTemplateLog = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_OPEN_FETCH_TEMPLATE_LOG, "true").trim()));
                        Boolean unused99 = DXConfigCenter.fixStickyHolderScrap = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_FIX_STICKY_HOLDER_SCRAP, "true").trim()));
                        Boolean unused100 = DXConfigCenter.dinamicCloseLowPhoneAppMonitor = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_CLOSE_LOW_PHONE_APP_MONITOR, "true").trim()));
                        Boolean unused101 = DXConfigCenter.dinamicCloseLowPhoneAppMonitor2 = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_CLOSE_LOW_PHONE_APP_MONITOR_2, "false").trim()));
                        Boolean unused102 = DXConfigCenter.dinamicBugfixForDownloadFileWrite = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_BUGFIX_FOR_DOWNLOAD_FILE_WRITE, "true").trim()));
                        Boolean unused103 = DXConfigCenter.dinamicBugfixForCountdown = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_BUGFIX_FOR_COUNTDOWN, "true").trim()));
                        Boolean unused104 = DXConfigCenter.dinamicDownloadOptimize = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_DOWNLOAD_OPTIMIZE, "true").trim()));
                        Boolean unused105 = DXConfigCenter.dinamicPrerenderRecyclerlayout = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_PRERENDER_RECYCLERLAYOUT, "true").trim()));
                        Boolean unused106 = DXConfigCenter.enableImageSpanAdaptiveRadio = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_ENABLE_IMAGESPAN_ADAPTIVE_RADIO, "true").trim()));
                        Boolean unused107 = DXConfigCenter.dinamicMergeDownloadOptimize = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_MERGE_DOWNLOAD_OPTIMIZE, "true").trim()));
                        Boolean unused108 = DXConfigCenter.dinamicVirtualThreadAccess = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_VIRTUAL_THREAD_ACCESS, "true").trim()));
                        Boolean unused109 = DXConfigCenter.dinamicTabheaderOptimize = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_TABHEADER_OPTIMIZE, "true").trim()));
                        Boolean unused110 = DXConfigCenter.dinamicEmbadTemplateBugfix = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_EMBAD_TEMPLATE_BUGFIX, "true").trim()));
                        List unused111 = DXConfigCenter.fixUpdateRLGapWhiteList = Arrays.asList(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_FIX_UPDATE_RL_GAP, "live_channel_flexaremote,live_channel_flexalocal,live_channel").trim().split(SymbolExpUtil.SYMBOL_COMMA));
                        Boolean unused112 = DXConfigCenter.dinamicRecyclerlayoutSaveinstanceBugfix = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_RECYCLERLAYOUT_SAVEINSTANCE_BUGFIX, "true").trim()));
                        Boolean unused113 = DXConfigCenter.dinamicFixThreadLocalPipeline = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_FIX_THREAD_LOCAL_PIPELINE, "true").trim()));
                        Boolean unused114 = DXConfigCenter.dinamicPreRenderJudgmentBugfix = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_FIX_PRE_RENDER_JUDGMENT, "true").trim()));
                        Boolean unused115 = DXConfigCenter.dinamicNeedClosePrefetch = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_NEED_CLOSE_PREFETCH, "true").trim()));
                        Boolean unused116 = DXConfigCenter.dinamicAutoLoopLongTime = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_AUTO_LOOP_LONG_TIME, "true").trim()));
                        DXSharedPreferenceUtil.putString(DinamicXEngine.getApplicationContext(), DXConfigCenter.DX_BUTTER_ENABLE, dXConfigProxy.getConfig(str, DXConfigCenter.DX_BUTTER_ENABLE, "true").trim());
                    } catch (Throwable th) {
                        DXExceptionUtil.printStack(th);
                    }
                }
            }
        }, true);
        dXConfigProxy.registerListener(new String[]{CONFIG_SPACE_NAME_TEXTVIEW}, new IConfigChangeListener() { // from class: com.taobao.android.dinamicx.config.DXConfigCenter.2
            @Override // com.taobao.android.dinamicx.config.IConfigChangeListener
            public void onConfigUpdate(String str, Map<String, String> map) {
                if (DXConfigCenter.CONFIG_SPACE_NAME_TEXTVIEW.equals(str)) {
                    boolean unused = DXConfigCenter.textviewFontUTSwitch = Boolean.parseBoolean(dXConfigProxy.getConfig(DXConfigCenter.CONFIG_SPACE_NAME_TEXTVIEW, DXConfigCenter.TEXTVIEW_FONT_UT_SWITCH, "false"));
                }
            }
        }, true);
        dXConfigProxy.registerListener(new String[]{CONFIG_SPACE_NAME_ELDER}, new IConfigChangeListener() { // from class: com.taobao.android.dinamicx.config.DXConfigCenter.3
            @Override // com.taobao.android.dinamicx.config.IConfigChangeListener
            public void onConfigUpdate(String str, Map<String, String> map) {
                if (DXConfigCenter.CONFIG_SPACE_NAME_ELDER.equals(str)) {
                    try {
                        List unused = DXConfigCenter.elderWhiteList = Arrays.asList(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_ELDER_WHITE_LIST, "purchase").trim().split(SymbolExpUtil.SYMBOL_COMMA));
                    } catch (Throwable th) {
                        DXExceptionUtil.printStack(th);
                    }
                }
            }
        }, true);
        dXConfigProxy.registerListener(new String[]{CONFIG_SPACE_NAME_IMAGE_CORNER}, new IConfigChangeListener() { // from class: com.taobao.android.dinamicx.config.DXConfigCenter.4
            @Override // com.taobao.android.dinamicx.config.IConfigChangeListener
            public void onConfigUpdate(String str, Map<String, String> map) {
                if (DXConfigCenter.CONFIG_SPACE_NAME_IMAGE_CORNER.equals(str)) {
                    try {
                        boolean unused = DXConfigCenter.openFixImageCorner = Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_FIX_IMAGE_CORNER, "false").trim());
                    } catch (Throwable th) {
                        DXExceptionUtil.printStack(th);
                    }
                }
            }
        }, true);
        dXConfigProxy.registerListener(new String[]{CONFIG_SPACE_NAME_RL_MEM_PERF}, new IConfigChangeListener() { // from class: com.taobao.android.dinamicx.config.DXConfigCenter.5
            @Override // com.taobao.android.dinamicx.config.IConfigChangeListener
            public void onConfigUpdate(String str, Map<String, String> map) {
                if (DXConfigCenter.CONFIG_SPACE_NAME_RL_MEM_PERF.equals(str)) {
                    try {
                        List unused = DXConfigCenter.rlMemPerfWhiteList = Arrays.asList(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_RL_MEM_PERF_WHITE_LIST, "").trim().split(SymbolExpUtil.SYMBOL_COMMA));
                        int unused2 = DXConfigCenter.rlMemPerfLruCount = Integer.parseInt(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_RL_MEM_PERF_LRU_COUNT, "30").trim());
                        DXSharedPreferenceUtil.putString(DinamicXEngine.getApplicationContext(), DXConfigCenter.CONFIG_ENABLE_ENGINE_LIFE_CYCLE_MONITOR, dXConfigProxy.getConfig(DXConfigCenter.CONFIG_SPACE_NAME_RL_MEM_PERF, DXConfigCenter.CONFIG_ENABLE_ENGINE_LIFE_CYCLE_MONITOR, "false").trim());
                        DXSharedPreferenceUtil.putString(DinamicXEngine.getApplicationContext(), DXConfigCenter.CONFIG_ENABLE_LOW_MEMORY_MONITOR, dXConfigProxy.getConfig(DXConfigCenter.CONFIG_SPACE_NAME_RL_MEM_PERF, DXConfigCenter.CONFIG_ENABLE_LOW_MEMORY_MONITOR, "false").trim());
                        DXSharedPreferenceUtil.putString(DinamicXEngine.getApplicationContext(), DXConfigCenter.CONFIG_ENABLE_LOW_MEMORY_CALLBACK, dXConfigProxy.getConfig(DXConfigCenter.CONFIG_SPACE_NAME_RL_MEM_PERF, DXConfigCenter.CONFIG_ENABLE_LOW_MEMORY_CALLBACK, "false").trim());
                    } catch (Throwable th) {
                        DXExceptionUtil.printStack(th);
                    }
                }
            }
        }, true);
        dXConfigProxy.registerListener(new String[]{CONFIG_SPACE_NAME_NEW_REFRESH_LAYOUT}, new IConfigChangeListener() { // from class: com.taobao.android.dinamicx.config.DXConfigCenter.6
            @Override // com.taobao.android.dinamicx.config.IConfigChangeListener
            public void onConfigUpdate(String str, Map<String, String> map) {
                if (DXConfigCenter.CONFIG_SPACE_NAME_NEW_REFRESH_LAYOUT.equals(str)) {
                    try {
                        List unused = DXConfigCenter.newRefreshLayoutWhiteList = Arrays.asList(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_NEW_REFRESH_LAYOUT_WHITE_LIST, "alimp_message").trim().split(SymbolExpUtil.SYMBOL_COMMA));
                    } catch (Throwable th) {
                        DXExceptionUtil.printStack(th);
                    }
                }
            }
        }, true);
        dXConfigProxy.registerListener(new String[]{CONFIG_SPACE_NAME_NEW_PIPELINE_CACHE}, new IConfigChangeListener() { // from class: com.taobao.android.dinamicx.config.DXConfigCenter.7
            @Override // com.taobao.android.dinamicx.config.IConfigChangeListener
            public void onConfigUpdate(String str, Map<String, String> map) {
                if (DXConfigCenter.CONFIG_SPACE_NAME_NEW_PIPELINE_CACHE.equals(str)) {
                    try {
                        boolean unused = DXConfigCenter.enableOpenNewPipelineCache = Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_ENABLE_OPEN_NEW_PIPELINE_CACHE, "false").trim());
                        List unused2 = DXConfigCenter.newPipelineCacheWhiteList = Arrays.asList(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_NEW_PIPELINE_CACHE_WHITE_LIST, "").trim().split(SymbolExpUtil.SYMBOL_COMMA));
                        String strTrim = dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_SUB_BIZTYPE_CONFIG, "").trim();
                        if (TextUtils.isEmpty(strTrim)) {
                            return;
                        }
                        JSONObject unused3 = DXConfigCenter.subBizTypeConfig = JSON.parseObject(strTrim);
                    } catch (Throwable th) {
                        DXExceptionUtil.printStack(th);
                    }
                }
            }
        }, true);
        dXConfigProxy.registerListener(new String[]{CONFIG_SPACE_NAME_STORAGE_PERF}, new IConfigChangeListener() { // from class: com.taobao.android.dinamicx.config.DXConfigCenter.8
            @Override // com.taobao.android.dinamicx.config.IConfigChangeListener
            public void onConfigUpdate(String str, Map<String, String> map) {
                if (DXConfigCenter.CONFIG_SPACE_NAME_STORAGE_PERF.equals(str)) {
                    try {
                        Boolean unused = DXConfigCenter.enableStoragePerf = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_ENABLE_STORAGE_PERF, "false").trim()));
                        List unused2 = DXConfigCenter.storagePerfWhiteList = Arrays.asList(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_STORAGE_PERF_WHITE_LIST, "").trim().split(SymbolExpUtil.SYMBOL_COMMA));
                        List unused3 = DXConfigCenter.storagePerfDirtyBizTypeWhiteList = Arrays.asList(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_STORAGE_PERF_DIRTY_BIZTYPE_WHITE_LIST, "").trim().split(SymbolExpUtil.SYMBOL_COMMA));
                        Boolean unused4 = DXConfigCenter.filterDirtyTemplate = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_FILTER_DIRTY_TEMPLATE, "true").trim()));
                        JSONObject unused5 = DXConfigCenter.globalConfig = JSON.parseObject(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_GLOBAL_CONFIG, "{}").trim());
                        String strTrim = dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_STORAGE_PERF_BLACK_LIST, "{}").trim();
                        if (strTrim != null) {
                            JSONArray unused6 = DXConfigCenter.storagePerfBlackList = JSON.parseArray(strTrim);
                        }
                        String strTrim2 = dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_TEMPLATE_CLEAR_WHITE_LIST, "{}").trim();
                        if (strTrim2 != null) {
                            JSONArray unused7 = DXConfigCenter.templateClearWhiteList = JSON.parseArray(strTrim2);
                        }
                        int unused8 = DXConfigCenter.storageTemplateReportSize = Integer.parseInt(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_STORAGE_TEMPLATE_REPORT_SIZE, "20").trim());
                        Boolean unused9 = DXConfigCenter.storagePerfClean = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_STORAGE_PERF_CLEAN, "false").trim()));
                    } catch (Throwable th) {
                        DXExceptionUtil.printStack(th);
                    }
                }
            }
        }, true);
        dXConfigProxy.registerListener(new String[]{CONFIG_SPACE_NAME_COMMON2}, new IConfigChangeListener() { // from class: com.taobao.android.dinamicx.config.DXConfigCenter.9
            @Override // com.taobao.android.dinamicx.config.IConfigChangeListener
            public void onConfigUpdate(String str, Map<String, String> map) {
                if (DXConfigCenter.CONFIG_SPACE_NAME_COMMON2.equals(str)) {
                    Boolean unused = DXConfigCenter.dinamicFixRepeatRender = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_FIX_REPEAT_RENDER, "false").trim()));
                    Boolean unused2 = DXConfigCenter.dinamicFixRLInsertUserId = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_FIX_RL_INSERT_USER_ID, "true").trim()));
                    Double unused3 = DXConfigCenter.dxAppMonitorSample = Double.valueOf(Double.parseDouble(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_DXAPPMONITOR_SAMPLE, "0.001").trim()));
                    Set unused4 = DXConfigCenter.targetPerformanceTemplateList = new HashSet(Arrays.asList(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_TARGET_PERFORMANCE_TEMPLATE_LIST, "").trim().split(SymbolExpUtil.SYMBOL_COMMA)));
                    Double unused5 = DXConfigCenter.targetPerformanceTemplateSample = Double.valueOf(Double.parseDouble(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_TARGET_PERFORMANCE_TEMPLATE_SAMPLE, "0.001").trim()));
                    Boolean unused6 = DXConfigCenter.dinamicFixSliderExpose = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_FIX_SLIDER_EXPOSE, "true").trim()));
                    Boolean unused7 = DXConfigCenter.dinamicFlattenOpt = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_FLATTEN_OPT, "true").trim()));
                    Boolean unused8 = DXConfigCenter.dinamicLanguageOpt = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_LANGUAGE_OPT, "false").trim()));
                    Boolean unused9 = DXConfigCenter.dinamicFixScrollChildVideo = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_FIX_SCROLL_CHILD_VIDEO, "true").trim()));
                    Boolean unused10 = DXConfigCenter.dinamicLanguageBugfix = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_LANGUAGE_BUGFIX, "true").trim()));
                    Boolean unused11 = DXConfigCenter.dinamicLanguagePerfOpt = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_LANGUAGE_PERF_OPT, "true").trim()));
                    Boolean unused12 = DXConfigCenter.dinamicLanguageLogSwitch = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_LANGUAGE_LOG_SWITCH, "false").trim()));
                    Boolean unused13 = DXConfigCenter.dinamicLanguageLoaderSwitch = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_LANGUAGE_LOADER_SWITCH, "false").trim()));
                    Boolean unused14 = DXConfigCenter.throwImageCrash = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_THROW_IMAGE_CRASH, "true").trim()));
                    List unused15 = DXConfigCenter.imageBlackList = Arrays.asList(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_IMAGE_BLACK_LIST, "informationFlow,homepage,live_channel_flexalocal,live_channel_flexaremote").trim().split(SymbolExpUtil.SYMBOL_COMMA));
                    Boolean unused16 = DXConfigCenter.dxEnableMeasureCache = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_ENABLE_MEASURECACHE, "true").trim()));
                    Boolean unused17 = DXConfigCenter.dinamicUikitIconfontMapping = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_UIKIT_ICONFONT_MAPPING, "true").trim()));
                    Boolean unused18 = DXConfigCenter.dinamicFixMegaThread = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_FIX_MEGA_THREAD, "true").trim()));
                    Boolean unused19 = DXConfigCenter.dinamicDataExpressionOpt = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_DATA_EXPRESSION_OPT, "true").trim()));
                    Boolean unused20 = DXConfigCenter.isSwitchVideoViewControl = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_VIDEO_VIEW_SWITCH_CONTROL, "false").trim()));
                    Boolean unused21 = DXConfigCenter.zoomableImageViewControl = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.CONFIG_ZOOMABLE_IMAGEVIEW_CONTROL, "true").trim()));
                    Boolean unused22 = DXConfigCenter.removeAKDependency = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_REMOVE_AK_DEPENDENCY, "true").trim()));
                    Boolean unused23 = DXConfigCenter.preDownloadOpen = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_PREDOWNLOAD_OPEN, "true").trim()));
                    Boolean unused24 = DXConfigCenter.removeWhenFileIsInvalid = Boolean.valueOf(Boolean.parseBoolean(dXConfigProxy.getConfig(str, DXConfigCenter.DINAMIC_REMOVE_WHEN_FILE_IS_INVALID, "true").trim()));
                }
            }
        }, true);
    }

    public static void initConfig() {
        try {
            if (DXGlobalCenter.getDxConfigInterface() != null) {
                Boolean.parseBoolean(DXGlobalCenter.getDxConfigInterface().getConfig(CONFIG_SPACE_NAME_TEXTVIEW, TEXTVIEW_FONT_UT_SWITCH, "false"));
                initTextViewFontConfig();
            }
        } catch (Throwable th) {
            if (DinamicXEngine.isDebug()) {
                th.printStackTrace();
            }
        }
    }

    public static boolean isUseTypefaceFinal() {
        return isUseTypefaceFinal;
    }

    public static boolean isTextviewFontUTSwitch() {
        return textviewFontUTSwitch;
    }

    public static boolean isRemoveAllChildren() {
        return removeAllChildren;
    }

    public static boolean useNewImageInterface(DXRuntimeContext dXRuntimeContext) {
        if (dXRuntimeContext == null) {
            return false;
        }
        if (imageWhiteList == null) {
            ArrayList arrayList = new ArrayList();
            imageWhiteList = arrayList;
            arrayList.add("subscription");
        }
        return imageWhiteList.contains(dXRuntimeContext.getBizType()) || enableImageNewInterface;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void initTextViewFontConfig() {
        IDXConfigInterface dxConfigInterface = DXGlobalCenter.getDxConfigInterface();
        if (dxConfigInterface == null) {
            return;
        }
        boolean z = Boolean.parseBoolean(dxConfigInterface.getConfig(CONFIG_SPACE_NAME, TEXTVIEW_FONT_SWITCH, "false"));
        Map<String, Set<Object>> mapConvertToObjectSetMap = convertToObjectSetMap(dxConfigInterface.getConfig(CONFIG_SPACE_NAME, TEXTVIEW_FONT_CONFIG, ""));
        Map<String, Set<Object>> mapConvertToObjectSetMap2 = convertToObjectSetMap(dxConfigInterface.getConfig(CONFIG_SPACE_NAME, TEXTVIEW_FONT_ROM_CONFIG, ""));
        Set<String> setConvertToStringSet = convertToStringSet(dxConfigInterface.getConfig(CONFIG_SPACE_NAME, TEXTVIEW_FONT_PHONE_CONFIG, ""));
        boolean z2 = true;
        if (z) {
            isUseTypefaceFinal = true;
            return;
        }
        if (setConvertToStringSet != null && (setConvertToStringSet.contains(OSUtils.getManufacturer()) || setConvertToStringSet.contains("ALL"))) {
            if (mapConvertToObjectSetMap2 == null || mapConvertToObjectSetMap2.size() <= 0) {
                isUseTypefaceFinal = true;
                return;
            } else if (mapConvertToObjectSetMap2.containsKey(OSUtils.getRomName()) && mapConvertToObjectSetMap2.get(OSUtils.getRomName()).contains(OSUtils.getRomVersionName())) {
                isUseTypefaceFinal = true;
                return;
            }
        }
        if (mapConvertToObjectSetMap != null && mapConvertToObjectSetMap.containsKey(OSUtils.getSystemModel()) && mapConvertToObjectSetMap.get(OSUtils.getSystemModel()) != null) {
            Set<Object> set = mapConvertToObjectSetMap.get(OSUtils.getSystemModel());
            if (!set.contains("ALL") && !set.contains(OSUtils.getMiuiVersionIncremental())) {
                z2 = false;
            }
            isUseTypefaceFinal = z2;
            return;
        }
        isUseTypefaceFinal = false;
    }

    private static Map<String, Set<Object>> convertToObjectSetMap(String str) {
        ConcurrentHashMap concurrentHashMap = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject object = JSON.parseObject(str);
            if (object == null && object.size() <= 0) {
                return null;
            }
            ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
            try {
                for (String str2 : object.keySet()) {
                    JSONArray jSONArray = object.getJSONArray(str2);
                    if (jSONArray != null && jSONArray.size() > 0) {
                        concurrentHashMap2.put(str2, new HashSet(jSONArray));
                    }
                }
                return concurrentHashMap2;
            } catch (Throwable th) {
                th = th;
                concurrentHashMap = concurrentHashMap2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        DXLog.m78477e(TAG, "convertToMapSet error" + th.getMessage());
        return concurrentHashMap;
    }

    private static Set<String> convertToStringSet(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            List array = JSON.parseArray(str, String.class);
            if (array == null || array.size() <= 0) {
                return null;
            }
            return new HashSet(array);
        } catch (Throwable th) {
            DXLog.m78477e(TAG, "convertToStringSet error" + th.getMessage());
            return null;
        }
    }

    public static boolean isInWhitelistUsers(String str) {
        List<String> list = elderWhiteList;
        if (list == null) {
            IDXConfigInterface dxConfigInterface = DXGlobalCenter.getDxConfigInterface();
            if (dxConfigInterface == null) {
                return false;
            }
            elderWhiteList = Arrays.asList(dxConfigInterface.getConfig(CONFIG_SPACE_NAME_ELDER, DINAMIC_ELDER_WHITE_LIST, "purchase").trim().split(SymbolExpUtil.SYMBOL_COMMA));
            return false;
        }
        return list.contains(str);
    }

    public static int getRecyclerLayoutStickyOffset() {
        return recyclerLayoutStickyOffset;
    }

    public static boolean isEnableRemoteDownloadDistinct() {
        return enableRemoteDownloadDistinct;
    }

    public static boolean isEnableEventChainFullTreace() {
        return enableEventChainFullTreace;
    }

    public static boolean isOpenVideoControl() {
        return isOpenVideoControl;
    }

    public static boolean isOpenRecyclerLayoutPrefetch() {
        return isOpenRecyclerLayoutPrefetch;
    }

    public static boolean isOpenImageDecideUrl() {
        return openImageDecideUrl;
    }

    public static boolean isOpenNewOrderSkipAutoSize() {
        return openNewOrderSkipAutoSize;
    }

    public static boolean isBlackVMBiz(String str) {
        if (str == null) {
            return false;
        }
        if (dxExprVMBizList == null) {
            ArrayList arrayList = new ArrayList();
            dxExprVMBizList = arrayList;
            arrayList.add("guangguang");
        }
        return dxExprVMBizList.contains(str);
    }

    public static boolean isEnableWidgetViewCreateNull(DXWidgetNode dXWidgetNode) {
        if (dXWidgetNode == null) {
            return false;
        }
        if ((dXWidgetNode instanceof DXTextSpanWidgetNode) || (dXWidgetNode instanceof DXImageSpanWidgetNode) || (dXWidgetNode instanceof DXGroupSpanWidgetNode)) {
            return enableWidgetViewCreateNull;
        }
        return false;
    }

    public static boolean isRichTextBindChildEvent() {
        return enableWidgetViewCreateNull;
    }

    public static boolean useNewQueryNodeByIdBiztype(DXRuntimeContext dXRuntimeContext) {
        if (dXRuntimeContext == null || dXRuntimeContext.getEngineContext() == null) {
            return false;
        }
        return dXRuntimeContext.getEngineContext().isUseNewQueryNodeById();
    }

    public static boolean initUseNewQueryNodeByIdBiztype(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (dxUseNewQueryNodeByIdWhiteBizList == null) {
            ArrayList arrayList = new ArrayList();
            dxUseNewQueryNodeByIdWhiteBizList = arrayList;
            arrayList.add("subscription");
        }
        return dxUseNewQueryNodeByIdWhiteBizList.contains(str);
    }

    public static boolean isOpenFixTmallTempScroll() {
        return openFixTmallTempScroll;
    }

    public static boolean isOpenDiffRateFix() {
        return openDiffRateFix;
    }

    public static boolean isOpenFixTabState() {
        return openFixTabState;
    }

    public static boolean isOpenRLLoadViewGone(String str) {
        List<String> list;
        if (TextUtils.isEmpty(str) || (list = rlLoadMoreGoneBlackBizList) == null || list.isEmpty()) {
            return true;
        }
        return !rlLoadMoreGoneBlackBizList.contains(str);
    }

    public static boolean isVideoControlNotifyExpandWT(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (videoControlExpandBlackBizList == null) {
            ArrayList arrayList = new ArrayList();
            videoControlExpandBlackBizList = arrayList;
            arrayList.add("guess");
            videoControlExpandBlackBizList.add("homepage");
            videoControlExpandBlackBizList.add("mytaobao");
        }
        return !videoControlExpandBlackBizList.contains(str);
    }

    public static boolean isOpenFixNestedScrollState(String str) {
        if (DXABGlobalManager.isDxScrollHitchRateDinamicX() || TextUtils.isEmpty(str)) {
            return true;
        }
        if (openFixNestedScrollStateBlackBizList == null) {
            openFixNestedScrollStateBlackBizList = new ArrayList();
        }
        return !openFixNestedScrollStateBlackBizList.contains(str);
    }

    public static boolean isFixRenderManagerIndexOut() {
        return fixRenderManagerIndexOut;
    }

    public static boolean useNewEventChainList() {
        return useNewEventChainList;
    }

    public static boolean useNewEventChainContext() {
        return useNewEventChainContext;
    }

    public static boolean useRLLruDataSource(String str) {
        List<String> list;
        if (TextUtils.isEmpty(str) || (list = rlMemPerfWhiteList) == null || list.isEmpty()) {
            return false;
        }
        return rlMemPerfWhiteList.contains(str);
    }

    public static int getRLLruMaxSize() {
        return rlMemPerfLruCount;
    }

    public static boolean isEnableEventChainDataParserReflection() {
        return enableEventChainDataParserReflection;
    }

    public static boolean checkEventChainExecuteThread() {
        return checkEventChainExecuteThread;
    }

    public static boolean isNeedThrowException() {
        return needThrowException;
    }

    public static boolean isOpenFixViewPagerBroadcast() {
        return openFixViewPagerBroadcast;
    }

    public static boolean isEnableTextViewFontPadding() {
        return enableTextViewFontPadding;
    }

    public static boolean isEnableBlockMetric() {
        return enableBlockMetric;
    }

    public static boolean isSupportViewReuse(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (supportViewReuseList == null) {
            supportViewReuseList = Arrays.asList(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, CONFIG_SUPPORT_VIEW_REUSE_LIST, "subscription,alimp_message,iCart,mytaobao,live_channel_flexalocal,live_channel_flexaremote").trim().split(SymbolExpUtil.SYMBOL_COMMA));
        }
        return supportViewReuseList.contains(str);
    }

    public static boolean isOpenFoldDevicesScreenType() {
        return openFoldDevicesScreenType;
    }

    public static boolean optimiseUpdateWithActions() {
        return optimiseUpdateWithActions;
    }

    public static boolean supportUpdateItemWithDataOption() {
        return supportUpdateItemWithDataOption;
    }

    public static boolean fixGridLayoutPartRefresh() {
        return fixGridLayoutPartRefresh;
    }

    public static boolean supportOtherContainerParser() {
        return supportOtherContainerParser;
    }

    public static boolean optimiseTemplateManager() {
        return optimiseTemplateManager;
    }

    public static boolean optimiseTemplateData() {
        return optimiseTemplateData;
    }

    public static boolean isEnableVideoPlayValidate() {
        return enableVideoPlayValidate;
    }

    public static boolean isRlRefreshPerfWhiteList(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (rlRefreshPerfWhiteList == null) {
            ArrayList arrayList = new ArrayList();
            rlRefreshPerfWhiteList = arrayList;
            arrayList.add("alimp_message");
        }
        return rlRefreshPerfWhiteList.contains(str);
    }

    public static boolean isEnableReportRootNotLayout() {
        return enableReportRootNotLayout;
    }

    public static boolean isReloadTemplateOnRootNotLayout(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (reloadTempRootNotLayoutWhiteList == null) {
            reloadTempRootNotLayoutWhiteList = new ArrayList();
        }
        return reloadTempRootNotLayoutWhiteList.contains(str);
    }

    public static boolean isEnableSyncWidgetMap(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (syncWidgetMapWhiteList == null) {
            syncWidgetMapWhiteList = new ArrayList();
        }
        return syncWidgetMapWhiteList.contains(str);
    }

    public static boolean isEnableReadWriteWidgetMap(String str) {
        return isEnableSyncWidgetMap(str) && enableReadWriteWidgetMap;
    }

    public static boolean isReportWidgetMap() {
        return reportWidgetMap;
    }

    public static boolean isEnableDx2PreRender(String str) {
        if (Build.VERSION.SDK_INT >= preRenderMinOSVersion) {
            return true;
        }
        if (TextUtils.isEmpty(str)) {
            return enableDx2PreRender;
        }
        if (dx2PreRenderBlackList == null) {
            dx2PreRenderBlackList = new ArrayList();
        }
        return enableDx2PreRender && !dx2PreRenderBlackList.contains(str);
    }

    public static boolean isEnableDx3PreRender(String str) {
        if (Build.VERSION.SDK_INT >= preRenderMinOSVersion) {
            return true;
        }
        if (TextUtils.isEmpty(str)) {
            return enableDx3PreRender;
        }
        if (dx3PreRenderBlackList == null) {
            dx3PreRenderBlackList = new ArrayList();
        }
        return enableDx3PreRender && !dx3PreRenderBlackList.contains(str);
    }

    public static boolean useNewRefreshLayout(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (newRefreshLayoutWhiteList == null) {
            ArrayList arrayList = new ArrayList();
            newRefreshLayoutWhiteList = arrayList;
            arrayList.add("alimp_message");
        }
        return newRefreshLayoutWhiteList.contains(str);
    }

    public static boolean clearTextViewLeakCache() {
        return clearTextViewLeakCache;
    }

    public static boolean isNeedOptExposeLogic() {
        return needOptExposeLogic;
    }

    public static boolean isOptimizeScrollTouch() {
        return optimizeScrollTouch;
    }

    public static boolean isFixTabRenderScroll(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (fixTabRenderScrollWhiteList == null) {
            ArrayList arrayList = new ArrayList();
            fixTabRenderScrollWhiteList = arrayList;
            arrayList.add("subscription");
        }
        return fixTabRenderScrollWhiteList.contains(str);
    }

    public static boolean isEnableNewPipelineCache(String str) {
        List<String> list;
        if (enableOpenNewPipelineCache) {
            return true;
        }
        if (TextUtils.isEmpty(str) || (list = newPipelineCacheWhiteList) == null) {
            return false;
        }
        return list.contains(str);
    }

    public static JSONObject getBizTypeConfig(String str) {
        JSONObject jSONObject;
        if (TextUtils.isEmpty(str) || (jSONObject = subBizTypeConfig) == null || !jSONObject.containsKey(str)) {
            return null;
        }
        try {
            return subBizTypeConfig.getJSONObject(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean hasSubBizTypeConfig(String str, String str2) {
        JSONObject jSONObject;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                JSONObject bizTypeConfig = getBizTypeConfig(str);
                if (bizTypeConfig == null || !bizTypeConfig.containsKey(SUB_BIZ_KEY) || (jSONObject = bizTypeConfig.getJSONObject(SUB_BIZ_KEY)) == null) {
                    return false;
                }
                return jSONObject.containsKey(str2);
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static JSONObject getSubBizTypeConfig(String str, String str2) {
        JSONObject jSONObject;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                JSONObject bizTypeConfig = getBizTypeConfig(str);
                if (bizTypeConfig == null || !bizTypeConfig.containsKey(SUB_BIZ_KEY) || (jSONObject = bizTypeConfig.getJSONObject(SUB_BIZ_KEY)) == null) {
                    return null;
                }
                return jSONObject.getJSONObject(str2);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public static int getPipelineCacheMaxSize(String str, String str2) {
        try {
            JSONObject bizTypeConfig = getBizTypeConfig(str);
            if (bizTypeConfig == null) {
                return 100;
            }
            int intValue = bizTypeConfig.getIntValue(CACHE_COUNT_KEY);
            if (intValue <= 0) {
                intValue = 100;
            }
            JSONObject subBizTypeConfig2 = getSubBizTypeConfig(str, str2);
            if (subBizTypeConfig2 == null) {
                return intValue;
            }
            int intValue2 = subBizTypeConfig2.getIntValue(CACHE_COUNT_KEY);
            return intValue2 > 0 ? intValue2 : intValue;
        } catch (Throwable unused) {
            return 100;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Map<String, Integer> getOriginalWidgetNodeCacheWhiteList() {
        Integer numValueOf;
        Map<String, Integer> map = originalWidgetCacheWhiteList;
        if (map != null) {
            return map;
        }
        try {
            List listAsList = Arrays.asList(DXSharedPreferenceUtil.getString(DinamicXEngine.getApplicationContext(), CONFIG_ORIGINAL_WIDGET_CACHE_WHITE_LIST, "").split(SymbolExpUtil.SYMBOL_COMMA));
            if (listAsList.isEmpty()) {
                return null;
            }
            originalWidgetCacheWhiteList = new HashMap();
            for (int i = 0; i < listAsList.size(); i += 2) {
                String str = (String) listAsList.get(i);
                int i2 = i + 1;
                if (i2 < listAsList.size()) {
                    String str2 = (String) listAsList.get(i2);
                    numValueOf = !TextUtils.isEmpty(str2) ? Integer.valueOf(Integer.parseInt(str2)) : null;
                }
                if (!TextUtils.isEmpty(str)) {
                    originalWidgetCacheWhiteList.put(str, numValueOf);
                }
            }
            return originalWidgetCacheWhiteList;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean isValidSubBizType(String str, String str2) {
        return hasSubBizTypeConfig(str, str2);
    }

    public static boolean isFixGifCorner() {
        return fixGifCorner;
    }

    public static boolean isFixScrollConflictWithAngle(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (fixScrollConflictWithAngleWhiteList == null) {
            ArrayList arrayList = new ArrayList();
            fixScrollConflictWithAngleWhiteList = arrayList;
            arrayList.add("subscription");
        }
        return fixScrollConflictWithAngleWhiteList.contains(str);
    }

    public static boolean isEnableLowMemoryCallback() {
        Boolean bool = enableLowMemoryCallback;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            Boolean boolValueOf = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getString(DinamicXEngine.getApplicationContext(), CONFIG_ENABLE_LOW_MEMORY_CALLBACK, "false")));
            enableLowMemoryCallback = boolValueOf;
            return boolValueOf.booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean isEnableLowMemoryMonitor() {
        Boolean bool = enableLowMemoryMonitor;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            Boolean boolValueOf = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getString(DinamicXEngine.getApplicationContext(), CONFIG_ENABLE_LOW_MEMORY_MONITOR, "false")));
            enableLowMemoryMonitor = boolValueOf;
            return boolValueOf.booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean isEnableEngineLifeCycleMonitor() {
        Boolean bool = enableEngineLifeCycleMonitor;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            Boolean boolValueOf = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getString(DinamicXEngine.getApplicationContext(), CONFIG_ENABLE_ENGINE_LIFE_CYCLE_MONITOR, "false")));
            enableEngineLifeCycleMonitor = boolValueOf;
            return boolValueOf.booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean isFixViewReusePoolConfigNull() {
        return fixViewReusePoolConfigNull;
    }

    public static boolean isFixTmallMultiTabSticky() {
        return fixTmallMultiTabSticky;
    }

    public static boolean enableFixPartRefresh(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (fixPartRefreshWhiteList == null) {
            ArrayList arrayList = new ArrayList();
            fixPartRefreshWhiteList = arrayList;
            arrayList.add("subscription");
        }
        return fixPartRefreshWhiteList.contains(str);
    }

    public static boolean isEnableRenderViewChildEmptyMonitor(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (renderViewChildEmptyMonitorWhiteList == null) {
            renderViewChildEmptyMonitorWhiteList = Arrays.asList(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, CONFIG_RENDER_VIEW_CHILD_EMPTY_MONITOR_WHITE_LIST, "subscription").trim().split(SymbolExpUtil.SYMBOL_COMMA));
        }
        return renderViewChildEmptyMonitorWhiteList.contains(str);
    }

    public static boolean fixRefreshVpNestError() {
        if (fixRefreshVpNestError == null) {
            fixRefreshVpNestError = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, DINAMIC_CONST_FIX_REFRESH_VP_NEST, "true").trim()));
        }
        return fixRefreshVpNestError.booleanValue();
    }

    public static boolean isRlCancelOldEventChain() {
        if (rlCancelOldEventChain == null) {
            rlCancelOldEventChain = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, CONFIG_RL_CANCEL_OLD_EVENT_CHAIN, "true").trim()));
        }
        return rlCancelOldEventChain.booleanValue();
    }

    public static boolean supportSourceAutoId() {
        if (supportSourceAutoId == null) {
            supportSourceAutoId = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, CONFIG_SUPPORT_SOURCE_AUTO_ID, "true").trim()));
        }
        return supportSourceAutoId.booleanValue();
    }

    public static boolean fixSecurity() {
        if (fixSecurity == null) {
            fixSecurity = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, DINAMIC_FIX_SECURITY, "true").trim()));
        }
        return fixSecurity.booleanValue();
    }

    public static int getViewPagerLowMemoryKeepSize() {
        if (viewPagerLowMemoryKeepSize == null) {
            viewPagerLowMemoryKeepSize = Integer.valueOf(Integer.parseInt(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, CONFIG_VIEW_PAGER_LOW_MEMORY_KEEP_SIZE, "3").trim()));
        }
        return viewPagerLowMemoryKeepSize.intValue();
    }

    public static boolean isImageEnableSizeInLayoutParams() {
        if (imageEnableSizeInLayoutParams == null) {
            imageEnableSizeInLayoutParams = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, CONFIG_IMAGE_ENABLE_SIZE_IN_LAYOUT_PARAMS, "false").trim()));
        }
        return imageEnableSizeInLayoutParams.booleanValue();
    }

    public static boolean isContainerExposeStateStore() {
        if (containerExposeStateStore == null) {
            containerExposeStateStore = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, CONFIG_CONTAINER_EXPOSE_STATE_STORE, "true").trim()));
        }
        return containerExposeStateStore.booleanValue();
    }

    public static boolean isFixMeasureOnLayout() {
        if (fixMeasureOnLayout == null) {
            fixMeasureOnLayout = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, CONFIG_FIX_MEASURE_ON_LAYOUT, "true").trim()));
        }
        return fixMeasureOnLayout.booleanValue();
    }

    public static boolean isFixSwipeRefreshReachTop(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (fixSwipeRefreshReachTop == null) {
            fixSwipeRefreshReachTop = Arrays.asList(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, CONFIG_FIX_SWIPE_REFRESH_REACH_TOP, "live_channel").trim().split(SymbolExpUtil.SYMBOL_COMMA));
        }
        return fixSwipeRefreshReachTop.contains(str);
    }

    public static boolean isFixControlEventCenterCrash() {
        if (fixControlEventCenterCrash == null) {
            fixControlEventCenterCrash = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, FIX_CONTROL_EVENT_CENTER_CRASH, "true").trim()));
        }
        return fixControlEventCenterCrash.booleanValue();
    }

    public static boolean isFixSimplePipelineViewRef() {
        if (fixSimplePipelineViewRef == null) {
            fixSimplePipelineViewRef = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, FIX_SIMPLE_PIPELINE_VIEW_REF, "true").trim()));
        }
        return fixSimplePipelineViewRef.booleanValue();
    }

    public static boolean getFixVideoControlFindViewPositionCrash() {
        if (fixVideoControlFindViewPositionCrash == null) {
            fixVideoControlFindViewPositionCrash = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, FIX_VIDEO_CONTROL_FIND_VIEW_POSITION_CRASH, "true").trim()));
        }
        return fixVideoControlFindViewPositionCrash.booleanValue();
    }

    public static boolean getFixVPRefreshBug() {
        if (fixVPRefreshBug == null) {
            fixVPRefreshBug = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, FIX_BUG_VP_REFRESH, "true").trim()));
        }
        return fixVPRefreshBug.booleanValue();
    }

    public static boolean fixSimpleParseBug() {
        if (dinamicFixSimpleParseBug == null) {
            dinamicFixSimpleParseBug = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, DINAMIC_FIX_SIMPLE_PARSE_BUG, "true").trim()));
        }
        return dinamicFixSimpleParseBug.booleanValue();
    }

    public static boolean fixNestedscorllviewScroll() {
        if (fixNestedscorllviewScroll == null) {
            fixNestedscorllviewScroll = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, DINAMIC_FIX_NESTEDSCORLLVIEW_SCROLL, "true").trim()));
        }
        return fixNestedscorllviewScroll.booleanValue();
    }

    public static boolean isRlEventCancelNotSameNode() {
        if (rlEventCancelNotSameNode == null) {
            rlEventCancelNotSameNode = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, DINAMIC_RL_EVENT_CANCEL_NOT_SAME_NODE, "true").trim()));
        }
        return rlEventCancelNotSameNode.booleanValue();
    }

    public static boolean isFixScrollListenerRLInstance() {
        if (fixScrollListenerRLInstance == null) {
            fixScrollListenerRLInstance = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, DINAMIC_FIX_SCROLL_LISTENER_RL_INSTANCE, "true").trim()));
        }
        return fixScrollListenerRLInstance.booleanValue();
    }

    public static boolean fixStickyBug() {
        if (fixStickyBug == null) {
            fixStickyBug = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, DINAMIC_FIX_STICKY_BUG, "true").trim()));
        }
        return fixStickyBug.booleanValue();
    }

    public static boolean fixStickyViewHolderScrapBug() {
        if (fixStickyHolderScrap == null) {
            fixStickyHolderScrap = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, DINAMIC_FIX_STICKY_HOLDER_SCRAP, "true").trim()));
        }
        return fixStickyHolderScrap.booleanValue();
    }

    public static boolean isHuaWeiPreRenderRom910() {
        if (needCheckPreRenderManufacturer == null) {
            needCheckPreRenderManufacturer = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, NEED_CHECK_PRE_RENDER_MANUFACTURER, "true").trim()));
        }
        if (!needCheckPreRenderManufacturer.booleanValue()) {
            return false;
        }
        Boolean bool = isHuaWeiRom910;
        if (bool != null) {
            return bool.booleanValue();
        }
        int i = Build.VERSION.SDK_INT;
        if ((i == 28 || i == 29) && "HUAWEI".equalsIgnoreCase(OSUtils.getManufacturer())) {
            isHuaWeiRom910 = Boolean.TRUE;
            return true;
        }
        isHuaWeiRom910 = Boolean.FALSE;
        return false;
    }

    public static boolean isTemplateReuseAutoId(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (templateReuseAutoIdWhiteList == null) {
            templateReuseAutoIdWhiteList = Arrays.asList(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, DINAMIC_TEMPLATE_REUSE_AUTO_ID_WHITE_LIST, "alimp_message").trim().split(SymbolExpUtil.SYMBOL_COMMA));
        }
        return templateReuseAutoIdWhiteList.contains(str);
    }

    public static boolean fixRefreshLayoutLoadMoreGesture() {
        if (fixRefreshLayoutLoadMoreGesture == null) {
            fixRefreshLayoutLoadMoreGesture = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, DINAMIC_FIX_REFRESH_LAYOUT_LOAD_MORE_GESTURE, "true").trim()));
        }
        return fixRefreshLayoutLoadMoreGesture.booleanValue();
    }

    public static boolean fixStickyNestedScroll() {
        if (fixStickyNestedScroll == null) {
            fixStickyNestedScroll = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, DINAMIC_FIX_STICKY_NESTED_SCROLL, "true").trim()));
        }
        return fixStickyNestedScroll.booleanValue();
    }

    public static boolean isStopSignalBackground() {
        if (stopSignalBackground == null) {
            stopSignalBackground = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, DINAMIC_STOP_SIGNAL_BACKGROUND, "true").trim()));
        }
        return stopSignalBackground.booleanValue();
    }

    public static boolean enableAutoPlayControlForRLEvent() {
        if (enableAutoPlayControlForRLEvent == null) {
            enableAutoPlayControlForRLEvent = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, DINAMIC_ENABLE_AUTO_PLAY_CONTROL_FOR_RL_EVENT, "true").trim()));
        }
        return enableAutoPlayControlForRLEvent.booleanValue();
    }

    public static JSONObject getGlobalStoragePerfConfig() {
        if (globalConfig == null) {
            try {
                globalConfig = JSON.parseObject(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME_STORAGE_PERF, DINAMIC_GLOBAL_CONFIG, "{}").trim());
            } catch (Throwable unused) {
                globalConfig = new JSONObject();
            }
        }
        return globalConfig;
    }

    public static JSONArray getTemplateClearWhiteList() {
        if (templateClearWhiteList == null) {
            try {
                templateClearWhiteList = JSON.parseArray(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME_STORAGE_PERF, DINAMIC_TEMPLATE_CLEAR_WHITE_LIST, "{}").trim());
            } catch (Throwable unused) {
                templateClearWhiteList = new JSONArray();
            }
        }
        return templateClearWhiteList;
    }

    public static boolean isEnableStoragePerf(String str) {
        if (enableStoragePerf == null) {
            enableStoragePerf = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME_STORAGE_PERF, DINAMIC_ENABLE_STORAGE_PERF, "true").trim()));
        }
        if (storagePerfWhiteList == null) {
            storagePerfWhiteList = Arrays.asList(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME_STORAGE_PERF, DINAMIC_STORAGE_PERF_WHITE_LIST, "").trim().split(SymbolExpUtil.SYMBOL_COMMA));
        }
        return enableStoragePerf.booleanValue() || storagePerfWhiteList.contains(str);
    }

    public static boolean isEnableDirtyStoragePerf(String str) {
        if (storagePerfDirtyBizTypeWhiteList == null) {
            storagePerfDirtyBizTypeWhiteList = Arrays.asList(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME_STORAGE_PERF, DINAMIC_STORAGE_PERF_DIRTY_BIZTYPE_WHITE_LIST, "").trim().split(SymbolExpUtil.SYMBOL_COMMA));
        }
        return storagePerfDirtyBizTypeWhiteList.contains(str);
    }

    public static JSONArray getStoragePerfBlackList() {
        if (storagePerfBlackList == null) {
            try {
                storagePerfBlackList = JSON.parseArray(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME_STORAGE_PERF, DINAMIC_STORAGE_PERF_BLACK_LIST, "{}").trim());
            } catch (Throwable unused) {
                storagePerfBlackList = new JSONArray();
            }
        }
        return storagePerfBlackList;
    }

    public static int getStorageTemplateReportSize() {
        return storageTemplateReportSize;
    }

    public static boolean isStoragePerfClean() {
        if (storagePerfClean == null) {
            storagePerfClean = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME_STORAGE_PERF, DINAMIC_STORAGE_PERF_CLEAN, "false").trim()));
        }
        return storagePerfClean.booleanValue();
    }

    public static JSONObject getStoragePerfConfig(String str) {
        return getGlobalStoragePerfConfig();
    }

    public static boolean isFilterDirtyTemplate() {
        if (filterDirtyTemplate == null) {
            filterDirtyTemplate = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME_STORAGE_PERF, DINAMIC_FILTER_DIRTY_TEMPLATE, "true").trim()));
        }
        return filterDirtyTemplate.booleanValue();
    }

    public static boolean isDeepCloneBindingxArgs() {
        if (deepCloneBindingxArgs == null) {
            deepCloneBindingxArgs = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, DINAMIC_DEEP_CLONE_BINDINGX_ARGS, "true").trim()));
        }
        return deepCloneBindingxArgs.booleanValue();
    }

    public static boolean isSupportRLUpdateItemsRefreshPart() {
        if (supportRLUpdateItemsRefreshPart == null) {
            supportRLUpdateItemsRefreshPart = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, DINAMIC_SUPPORT_RL_UPDATE_ITEMS_REFRESH_PART, "true").trim()));
        }
        return supportRLUpdateItemsRefreshPart.booleanValue();
    }

    public static boolean isBugfixForDownload() {
        if (bugfixForDownload == null) {
            bugfixForDownload = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, DINAMIC_BUGFIX_FOR_DOWNLOAD, "true").trim()));
        }
        return bugfixForDownload.booleanValue();
    }

    public static boolean isBugfixForViewPager() {
        if (bugfixForViewPager == null) {
            bugfixForViewPager = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, DINAMIC_BUGFIX_FOR_VIEW_PAGER, "true").trim()));
        }
        return bugfixForViewPager.booleanValue();
    }

    public static boolean isBugfixForPostEventConcurrentModify() {
        if (bugfixForPostEventConcurrentModify == null) {
            bugfixForPostEventConcurrentModify = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, DINAMIC_BUGFIX_FOR_POST_EVENT_CONCURRENT_MODIFY, "true").trim()));
        }
        return bugfixForPostEventConcurrentModify.booleanValue();
    }

    public static boolean isDinamicThreadOptimize() {
        if (dinamicThreadOptimize == null) {
            dinamicThreadOptimize = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, DINAMIC_THREAD_OPTIMIZE, "true").trim()));
        }
        return dinamicThreadOptimize.booleanValue();
    }

    public static boolean isNewRichTextImageInterface() {
        if (newRichTextImageInterface == null) {
            newRichTextImageInterface = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, DINAMIC_NEW_RICH_TEXT_IMAGE_INTERFACE, "true").trim()));
        }
        return newRichTextImageInterface.booleanValue();
    }

    public static boolean isDinamicNodeParserOnProcessRemoteTemplte() {
        if (dinamicNodeParserOnProcessRemoteTemplte == null) {
            dinamicNodeParserOnProcessRemoteTemplte = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, DINAMIC_NODE_PARSER_ON_PROCESS_REMOTE_TEMPLTE, "true").trim()));
        }
        return dinamicNodeParserOnProcessRemoteTemplte.booleanValue();
    }

    public static boolean needCheckSdkInit() {
        if (dinamicNeedCheckSdkInit == null) {
            dinamicNeedCheckSdkInit = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, DINAMIC_NEED_CHECK_SDK_INIT, "true").trim()));
        }
        return dinamicNeedCheckSdkInit.booleanValue();
    }

    public static final boolean dinamicOpenOptimizeAB() {
        if (dinamicOpenOptimizeAB == null) {
            dinamicOpenOptimizeAB = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, DINAMIC_OPEN_OPTIMIZE_AB, "true").trim()));
        }
        return dinamicOpenOptimizeAB.booleanValue();
    }

    public static final boolean dinamicOpenOptimizeImageAB() {
        if (dinamicOpenOptimizeImageAB == null) {
            dinamicOpenOptimizeImageAB = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, DINAMIC_OPEN_OPTIMIZE_IMAGE_AB, "true").trim()));
        }
        return dinamicOpenOptimizeImageAB.booleanValue();
    }

    public static final boolean dinamicOpenOptimizeLauncher() {
        if (dinamicOpenOptimizeLauncher == null) {
            dinamicOpenOptimizeLauncher = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, DINAMIC_OPEN_OPTIMIZE_LAUNCHER, "true").trim()));
        }
        return dinamicOpenOptimizeLauncher.booleanValue();
    }

    public static final boolean dinamicOpenFetchTemplateLog() {
        if (dinamicOpenFetchTemplateLog == null) {
            dinamicOpenFetchTemplateLog = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, DINAMIC_OPEN_FETCH_TEMPLATE_LOG, "true").trim()));
        }
        return dinamicOpenFetchTemplateLog.booleanValue();
    }

    public static final boolean dinamicCloseLowPhoneAppMonitor() {
        if (dinamicCloseLowPhoneAppMonitor == null) {
            dinamicCloseLowPhoneAppMonitor = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, DINAMIC_CLOSE_LOW_PHONE_APP_MONITOR, "true").trim()));
        }
        return dinamicCloseLowPhoneAppMonitor.booleanValue();
    }

    public static final boolean dinamicCloseLowPhoneAppMonitor2() {
        if (dinamicCloseLowPhoneAppMonitor2 == null) {
            dinamicCloseLowPhoneAppMonitor2 = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, DINAMIC_CLOSE_LOW_PHONE_APP_MONITOR_2, "false").trim()));
        }
        return dinamicCloseLowPhoneAppMonitor2.booleanValue();
    }

    public static final boolean dinamicBugfixForDownloadFileWrite() {
        if (dinamicBugfixForDownloadFileWrite == null) {
            dinamicBugfixForDownloadFileWrite = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, DINAMIC_BUGFIX_FOR_DOWNLOAD_FILE_WRITE, "true").trim()));
        }
        return dinamicBugfixForDownloadFileWrite.booleanValue();
    }

    public static final boolean dinamicBugfixForCountdown() {
        if (dinamicBugfixForCountdown == null) {
            dinamicBugfixForCountdown = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, DINAMIC_BUGFIX_FOR_COUNTDOWN, "true").trim()));
        }
        return dinamicBugfixForCountdown.booleanValue();
    }

    public static boolean isDxEnableMeasureCache() {
        if (dxEnableMeasureCache == null) {
            dxEnableMeasureCache = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME_COMMON2, CONFIG_ENABLE_MEASURECACHE, "true").trim()));
        }
        return dxEnableMeasureCache.booleanValue();
    }

    public static final boolean downloadOptimize() {
        if (dinamicDownloadOptimize == null) {
            dinamicDownloadOptimize = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, DINAMIC_DOWNLOAD_OPTIMIZE, "true").trim()));
        }
        return dinamicDownloadOptimize.booleanValue();
    }

    public static final boolean dinamicPrerenderRecyclerlayout() {
        if (dinamicPrerenderRecyclerlayout == null) {
            dinamicPrerenderRecyclerlayout = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, DINAMIC_PRERENDER_RECYCLERLAYOUT, "true").trim()));
        }
        return dinamicPrerenderRecyclerlayout.booleanValue();
    }

    public static boolean isEnableImageSpanAdaptiveRadio() {
        if (enableImageSpanAdaptiveRadio == null) {
            enableImageSpanAdaptiveRadio = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, CONFIG_ENABLE_IMAGESPAN_ADAPTIVE_RADIO, "true").trim()));
        }
        return enableImageSpanAdaptiveRadio.booleanValue();
    }

    public static boolean mergeDownload() {
        if (dinamicMergeDownloadOptimize == null) {
            dinamicMergeDownloadOptimize = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, DINAMIC_MERGE_DOWNLOAD_OPTIMIZE, "true").trim()));
        }
        return dinamicMergeDownloadOptimize.booleanValue();
    }

    public static boolean isVirtualThreadAccess() {
        if (dinamicVirtualThreadAccess == null) {
            dinamicVirtualThreadAccess = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, DINAMIC_VIRTUAL_THREAD_ACCESS, "true").trim()));
        }
        return dinamicVirtualThreadAccess.booleanValue();
    }

    public static boolean tabheaderOptimze() {
        if (dinamicTabheaderOptimize == null) {
            dinamicTabheaderOptimize = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, DINAMIC_TABHEADER_OPTIMIZE, "true").trim()));
        }
        return dinamicTabheaderOptimize.booleanValue();
    }

    public static boolean dinamicEmbadTemplateBugfix() {
        if (dinamicEmbadTemplateBugfix == null) {
            dinamicEmbadTemplateBugfix = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, DINAMIC_EMBAD_TEMPLATE_BUGFIX, "true").trim()));
        }
        return dinamicEmbadTemplateBugfix.booleanValue();
    }

    public static boolean fixUpdateRLGap(String str) {
        if (fixUpdateRLGapWhiteList == null) {
            fixUpdateRLGapWhiteList = Arrays.asList(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, DINAMIC_FIX_UPDATE_RL_GAP, "live_channel_flexaremote,live_channel_flexalocal,live_channel").trim().split(SymbolExpUtil.SYMBOL_COMMA));
        }
        return fixUpdateRLGapWhiteList.contains(str);
    }

    public static boolean dinamicRecyclerlayoutSaveinstanceBugfix() {
        if (dinamicRecyclerlayoutSaveinstanceBugfix == null) {
            dinamicRecyclerlayoutSaveinstanceBugfix = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, DINAMIC_RECYCLERLAYOUT_SAVEINSTANCE_BUGFIX, "true").trim()));
        }
        return dinamicRecyclerlayoutSaveinstanceBugfix.booleanValue();
    }

    public static boolean fixThreadLocalPipeline() {
        if (dinamicFixThreadLocalPipeline == null) {
            dinamicFixThreadLocalPipeline = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, DINAMIC_FIX_THREAD_LOCAL_PIPELINE, "true").trim()));
        }
        return dinamicFixThreadLocalPipeline.booleanValue();
    }

    public static boolean isFixPreRenderJudgment() {
        if (dinamicPreRenderJudgmentBugfix == null) {
            dinamicPreRenderJudgmentBugfix = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, DINAMIC_FIX_PRE_RENDER_JUDGMENT, "true").trim()));
        }
        return dinamicPreRenderJudgmentBugfix.booleanValue();
    }

    public static boolean isDinamicNeedClosePrefetch() {
        if (dinamicNeedClosePrefetch == null) {
            dinamicNeedClosePrefetch = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, DINAMIC_NEED_CLOSE_PREFETCH, "true").trim()));
        }
        return dinamicNeedClosePrefetch.booleanValue();
    }

    public static boolean isDinamicAutoLoopLongTime() {
        if (dinamicAutoLoopLongTime == null) {
            dinamicAutoLoopLongTime = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, DINAMIC_AUTO_LOOP_LONG_TIME, "true").trim()));
        }
        return dinamicAutoLoopLongTime.booleanValue();
    }

    public static boolean isDinamicFixRepeatRender() {
        if (dinamicFixRepeatRender == null) {
            dinamicFixRepeatRender = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME_COMMON2, DINAMIC_FIX_REPEAT_RENDER, "false").trim()));
        }
        return dinamicFixRepeatRender.booleanValue();
    }

    public static boolean isDinamicFixRLInsertUserId() {
        if (dinamicFixRLInsertUserId == null) {
            dinamicFixRLInsertUserId = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME_COMMON2, DINAMIC_FIX_RL_INSERT_USER_ID, "true").trim()));
        }
        return dinamicFixRLInsertUserId.booleanValue();
    }

    public static Double getDxAppMonitorSample() {
        try {
            if (dxAppMonitorSample == null) {
                dxAppMonitorSample = Double.valueOf(Double.parseDouble(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME_COMMON2, DINAMIC_DXAPPMONITOR_SAMPLE, "0.001").trim()));
            }
            if (dxAppMonitorSample.doubleValue() < 0.0d || dxAppMonitorSample.doubleValue() > 1.0d) {
                dxAppMonitorSample = Double.valueOf(0.001d);
            }
        } catch (Throwable unused) {
            dxAppMonitorSample = Double.valueOf(0.001d);
        }
        return dxAppMonitorSample;
    }

    public static Double getTargetPerformanceTemplateSample() {
        try {
            if (targetPerformanceTemplateSample == null) {
                targetPerformanceTemplateSample = Double.valueOf(Double.parseDouble(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME_COMMON2, DINAMIC_TARGET_PERFORMANCE_TEMPLATE_SAMPLE, "0.001").trim()));
            }
            if (targetPerformanceTemplateSample.doubleValue() < 0.0d || targetPerformanceTemplateSample.doubleValue() > 1.0d) {
                targetPerformanceTemplateSample = Double.valueOf(0.001d);
            }
        } catch (Throwable unused) {
            targetPerformanceTemplateSample = Double.valueOf(0.001d);
        }
        return targetPerformanceTemplateSample;
    }

    public static boolean isTargetPerformanceTemplates(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (targetPerformanceTemplateList == null) {
            targetPerformanceTemplateList = new HashSet(Arrays.asList(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME_COMMON2, DINAMIC_TARGET_PERFORMANCE_TEMPLATE_LIST, "").trim().split(SymbolExpUtil.SYMBOL_COMMA)));
        }
        return targetPerformanceTemplateList.contains(str);
    }

    public static boolean isDinamicFixSliderExpose() {
        if (dinamicFixSliderExpose == null) {
            dinamicFixSliderExpose = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME_COMMON2, DINAMIC_FIX_SLIDER_EXPOSE, "true").trim()));
        }
        return dinamicFixSliderExpose.booleanValue();
    }

    public static boolean isEnableButter() {
        if (dxButterEnable == null) {
            dxButterEnable = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME, DX_BUTTER_ENABLE, "true").trim()));
        }
        return dxButterEnable.booleanValue();
    }

    public static boolean isDinamicFlattenOpt() {
        if (dinamicFlattenOpt == null) {
            dinamicFlattenOpt = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME_COMMON2, DINAMIC_FLATTEN_OPT, "true").trim()));
        }
        return dinamicFlattenOpt.booleanValue();
    }

    public static boolean isDinamicFixScrollChildVideo() {
        if (dinamicFixScrollChildVideo == null) {
            dinamicFixScrollChildVideo = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME_COMMON2, DINAMIC_FIX_SCROLL_CHILD_VIDEO, "true").trim()));
        }
        return dinamicFixScrollChildVideo.booleanValue();
    }

    public static boolean isDinamicLanguageOpt() {
        if (dinamicLanguageOpt == null) {
            dinamicLanguageOpt = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME_COMMON2, DINAMIC_LANGUAGE_OPT, "false").trim()));
        }
        return dinamicLanguageOpt.booleanValue();
    }

    public static boolean isDinamicLanguageBugfix() {
        if (dinamicLanguageBugfix == null) {
            dinamicLanguageBugfix = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME_COMMON2, DINAMIC_LANGUAGE_BUGFIX, "true").trim()));
        }
        return dinamicLanguageBugfix.booleanValue();
    }

    public static boolean isDinamicOptLanguagePerfOpt() {
        if (dinamicLanguagePerfOpt == null) {
            dinamicLanguagePerfOpt = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME_COMMON2, DINAMIC_LANGUAGE_PERF_OPT, "true").trim()));
        }
        return dinamicLanguagePerfOpt.booleanValue();
    }

    public static boolean isDinamicOptLanguageLogSwitch() {
        if (dinamicLanguageLogSwitch == null) {
            dinamicLanguageLogSwitch = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME_COMMON2, DINAMIC_LANGUAGE_LOG_SWITCH, "false").trim()));
        }
        return dinamicLanguageLogSwitch.booleanValue();
    }

    public static boolean isdinamicLanguageLoaderSwitch() {
        if (dinamicLanguageLoaderSwitch == null) {
            dinamicLanguageLoaderSwitch = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME_COMMON2, DINAMIC_LANGUAGE_LOADER_SWITCH, "false").trim()));
        }
        return dinamicLanguageLoaderSwitch.booleanValue();
    }

    public static boolean isThrowException() {
        if (throwImageCrash == null) {
            throwImageCrash = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME_COMMON2, DINAMIC_THROW_IMAGE_CRASH, "true").trim()));
        }
        return throwImageCrash.booleanValue();
    }

    public static boolean isInImageBlackList(String str) {
        if (imageBlackList != null) {
            return false;
        }
        List<String> listAsList = Arrays.asList(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME_COMMON2, CONFIG_IMAGE_BLACK_LIST, "informationFlow,homepage,live_channel_flexalocal,live_channel_flexaremote").trim().split(SymbolExpUtil.SYMBOL_COMMA));
        imageBlackList = listAsList;
        return listAsList.contains(str);
    }

    public static boolean isDinamicUikitIconfontMapping() {
        if (dinamicUikitIconfontMapping == null) {
            dinamicUikitIconfontMapping = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME_COMMON2, DINAMIC_UIKIT_ICONFONT_MAPPING, "true").trim()));
        }
        return dinamicUikitIconfontMapping.booleanValue();
    }

    public static boolean fixMegaThread() {
        if (dinamicFixMegaThread == null) {
            dinamicFixMegaThread = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME_COMMON2, DINAMIC_FIX_MEGA_THREAD, "true").trim()));
        }
        return dinamicFixMegaThread.booleanValue();
    }

    public static boolean isEnableDataExpressionOpt() {
        if (dinamicDataExpressionOpt == null) {
            dinamicDataExpressionOpt = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME_COMMON2, DINAMIC_DATA_EXPRESSION_OPT, "true").trim()));
        }
        return dinamicDataExpressionOpt.booleanValue();
    }

    public static boolean isSwitchVideoViewControl() {
        if (isSwitchVideoViewControl == null) {
            isSwitchVideoViewControl = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME_COMMON2, CONFIG_VIDEO_VIEW_SWITCH_CONTROL, "false").trim()));
        }
        return isSwitchVideoViewControl.booleanValue();
    }

    public static boolean isZoomableImageViewControl() {
        if (zoomableImageViewControl == null) {
            zoomableImageViewControl = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME_COMMON2, CONFIG_ZOOMABLE_IMAGEVIEW_CONTROL, "true").trim()));
        }
        return zoomableImageViewControl.booleanValue();
    }

    public static boolean isRemoveAKDependency() {
        if (removeAKDependency == null) {
            removeAKDependency = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME_COMMON2, DINAMIC_REMOVE_AK_DEPENDENCY, "true").trim()));
        }
        return removeAKDependency.booleanValue();
    }

    public static boolean preDownloadOpen() {
        if (preDownloadOpen == null) {
            preDownloadOpen = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME_COMMON2, DINAMIC_PREDOWNLOAD_OPEN, "true").trim()));
        }
        return preDownloadOpen.booleanValue();
    }

    public static boolean removeWhenFileIsInvalid() {
        if (removeWhenFileIsInvalid == null) {
            removeWhenFileIsInvalid = Boolean.valueOf(Boolean.parseBoolean(DXSharedPreferenceUtil.getConfig(CONFIG_SPACE_NAME_COMMON2, DINAMIC_REMOVE_WHEN_FILE_IS_INVALID, "true").trim()));
        }
        return removeWhenFileIsInvalid.booleanValue();
    }
}
