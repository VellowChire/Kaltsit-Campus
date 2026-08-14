package com.taobao.android.dinamicx;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.alibaba.ability.IAbility;
import com.taobao.android.dinamic_v35.widget.DXNanoScrollerIndicatorComponentDesc;
import com.taobao.android.dinamic_v35.widget.DXNanoScrollerLayoutComponentDesc;
import com.taobao.android.dinamic_v35.widget.DXNanoSliderLayoutComponentDesc;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.bindingx.DXBindingXEventHandler;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.config.IDXConfigInterface;
import com.taobao.android.dinamicx.eventchain.DXEventChainEventHandler;
import com.taobao.android.dinamicx.eventchain.DXKtChainEventHandler;
import com.taobao.android.dinamicx.eventchain.DXLogAbility;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXAppLocalizedTextDataParser;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserAbilityHub;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserAbs;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserAdaptiveScreenConfig;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserAdd;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserAnd;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserApToNp;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserArrayConcat;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserArrayContains;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserArrayGet;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserArrayRemove;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserCeil;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserColorMap;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserContainsStr;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserDXEnv;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserDXVersionGreaterThanOrEqualTo;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserDataParserNotFound;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserDiv;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserDxAB;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserDxDefaultScale;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserDxDeviceLevel;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserDxEventProp;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserElse;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserEqual;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserEventHandlerNotFound;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserFind;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserFloor;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserFontSize;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserGet;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserGetChainStorage;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserGetEngineStorage;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserGetRecyclerStateDataSource;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserGetSubVariable;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserGetTemplateInfo;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserGetVariable;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserGreater;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserGreaterEqual;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserIf;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserIndexOf;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserIndexOfValues;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserIsDarkMode;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserIsElder;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserIsGp;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserIsRtl;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserKv;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserLength;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserLess;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserLessEqual;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserLinearGradient;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserMax;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserMegaAbilityHub;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserMergeObj;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserMin;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserMod;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserMul;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserNot;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserNotEqual;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserNp;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserNpToAp;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserOr;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserOrange;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserPlatform;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserPx;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserQueryRecyclerCellIndexByUserId;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserRecyclerCurrentPosition;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserRecyclerDataIndex;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserRound;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserScreenInfo;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserStrSplit;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserStringConcat;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserStringLowercase;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserStringSubstr;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserStringUppercase;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserSub;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserSubArray;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserTemplateData;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserToBindingXUnit;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserToDouble;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserToJSONArray;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserToJSONObject;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserToJSONString;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserToLong;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserToStr;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserTransformedDesignToken;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserTrim;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserTriple;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserTtid;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserUnicode;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserVideoControlConfig;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXGetWidgetPropertyValueDataParser;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXLocalizedTextDataParser;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.ParserIsLanguageDXDataParse;
import com.taobao.android.dinamicx.expression.parser.DXConstantParser;
import com.taobao.android.dinamicx.expression.parser.DXDataParserGetVisibleRect;
import com.taobao.android.dinamicx.expression.parser.DXEventChainDataDataParser;
import com.taobao.android.dinamicx.expression.parser.DXEventChainEventDataDataParser;
import com.taobao.android.dinamicx.expression.parser.DXExpressionParser;
import com.taobao.android.dinamicx.expression.parser.DXLastdataParser;
import com.taobao.android.dinamicx.expression.parser.DXListDataDataParser;
import com.taobao.android.dinamicx.expression.parser.DXParentSubDataParser;
import com.taobao.android.dinamicx.expression.parser.DXRootDataDataParser;
import com.taobao.android.dinamicx.expression.parser.DXSubDataParser;
import com.taobao.android.dinamicx.expression.parser.DXSubdataIndexDataParser;
import com.taobao.android.dinamicx.expression.parser.IDXDataParser;
import com.taobao.android.dinamicx.model.DXLongSparseArray;
import com.taobao.android.dinamicx.monitor.DXAppMonitor;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.template.download.IDXDownloader;
import com.taobao.android.dinamicx.template.download.IDXVirtualPriorityExecutor;
import com.taobao.android.dinamicx.template.loader.binary.DXHashConstant;
import com.taobao.android.dinamicx.view.DXNativeFrameLayout;
import com.taobao.android.dinamicx.view.DXNativeLinearLayout;
import com.taobao.android.dinamicx.view.DXNativeTextView;
import com.taobao.android.dinamicx.widget.DXAdaptiveLinearLayoutWidgetNode;
import com.taobao.android.dinamicx.widget.DXAnimatedViewWidgetNode;
import com.taobao.android.dinamicx.widget.DXCalendarViewWidgetNode;
import com.taobao.android.dinamicx.widget.DXCheckBoxWidgetNode;
import com.taobao.android.dinamicx.widget.DXCountDownTimerWidgetNode;
import com.taobao.android.dinamicx.widget.DXFastTextWidgetNode;
import com.taobao.android.dinamicx.widget.DXFrameLayoutWidgetNode;
import com.taobao.android.dinamicx.widget.DXGridItemWidgetNode;
import com.taobao.android.dinamicx.widget.DXGridLayoutWidgetNode;
import com.taobao.android.dinamicx.widget.DXImageWidgetNode;
import com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode;
import com.taobao.android.dinamicx.widget.DXListLayout;
import com.taobao.android.dinamicx.widget.DXPageIndicator;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import com.taobao.android.dinamicx.widget.DXScrollerIndicator;
import com.taobao.android.dinamicx.widget.DXScrollerLayout;
import com.taobao.android.dinamicx.widget.DXSectionLayout;
import com.taobao.android.dinamicx.widget.DXSliderLayout;
import com.taobao.android.dinamicx.widget.DXSwitchWidgetNode;
import com.taobao.android.dinamicx.widget.DXTabHeaderLayoutWidgetNode;
import com.taobao.android.dinamicx.widget.DXTemplateWidgetNode;
import com.taobao.android.dinamicx.widget.DXTextInputViewWidgetNode;
import com.taobao.android.dinamicx.widget.DXTextInputWidgetNode;
import com.taobao.android.dinamicx.widget.DXTextViewWidgetNode;
import com.taobao.android.dinamicx.widget.DXV3WrapperLayout;
import com.taobao.android.dinamicx.widget.DXV3WrapperWidgetNode;
import com.taobao.android.dinamicx.widget.DXViewPager;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.IDXAbTestInterface;
import com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode;
import com.taobao.android.dinamicx.widget.IDXLanguageInterface;
import com.taobao.android.dinamicx.widget.IDXNewRichTextImageInterface;
import com.taobao.android.dinamicx.widget.IDXRichTextImageInterface;
import com.taobao.android.dinamicx.widget.IDXWebImageInterface;
import com.taobao.android.dinamicx.widget.IDXWebImageUrlInterface;
import com.taobao.android.dinamicx.widget.logic.DXConditionalNodeWidgetNode;
import com.taobao.android.dinamicx.widget.richtext.DXGroupSpanWidgetNode;
import com.taobao.android.dinamicx.widget.richtext.DXImageSpanWidgetNode;
import com.taobao.android.dinamicx.widget.richtext.DXRichTextWidgetNode;
import com.taobao.android.dinamicx.widget.richtext.DXTextSpanWidgetNode;
import com.taobao.android.dinamicx.widget.viewpager.tab.DXTabItemWidgetNode;
import com.taobao.android.dinamicx_v4.expr.fuction.sys.DXScreenFunction;
import com.taobao.android.dxv4common.v4protocol.IDXV4Protocol;
import com.taobao.android.preview.DXShowDXPreviewUrlEventHandler;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class DXGlobalCenter {
    static IDXBuilderAbilityEngine builderAbilityEngine;
    static IDXAbTestInterface dxAbTestInterface;
    static IDXConfigInterface dxConfigInterface;
    static IDXDownloader dxDownloader;
    static IDXHardwareInterface dxHardwareInterface;
    static IDXWebImageInterface dxNewImageInterface;
    static IDXNewRichTextImageInterface dxNewRichTextImageInterface;
    static IDXRichTextImageInterface dxRichTextImageInterface;
    static IDXWebImageInterface dxWebImageInterface;
    static IDXWebImageUrlInterface dxWebImageUrlInterface;
    static IDXApmManager idxApmManager;
    static IDXAutoSizeInterface idxAutoSizeInterface;
    static IDXPerformanceInterface idxPerformanceInterface;
    static IDXVirtualPriorityExecutor idxVirtualPriorityExecutor;
    static IDXV4Protocol idxv4Protocol;
    static IDXLanguageInterface mIDXLanguageInterface;
    static DXLongSparseArray<IDXDataParser> globalParserMap = new DXLongSparseArray<>(150);
    static DXLongSparseArray<IDXEventHandler> globalEventHandlerMap = new DXLongSparseArray<>(10);
    static DXLongSparseArray<IDXBuilderWidgetNode> globalWidgetNodeMap = new DXLongSparseArray<>(50);
    static DXLongSparseArray<IDXBuilderWidgetNode> globalButterWidgetNodeMap = new DXLongSparseArray<>(50);
    static Map<String, IAbility> dxGlobalMegaAbility = new ConcurrentHashMap();

    static {
        new Thread(null, new Runnable() { // from class: com.taobao.android.dinamicx.DXGlobalCenter.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    new DXWidgetNode();
                    new DXFrameLayoutWidgetNode();
                    new DXLinearLayoutWidgetNode();
                    new DXSwitchWidgetNode();
                    new DXTextViewWidgetNode();
                    new DXCountDownTimerWidgetNode();
                    new DXListLayout();
                    new DXImageWidgetNode();
                    new DXAnimatedViewWidgetNode();
                    new DXNativeTextView(DinamicXEngine.getApplicationContext());
                    new DXNativeFrameLayout(DinamicXEngine.getApplicationContext());
                    new DXNativeLinearLayout(DinamicXEngine.getApplicationContext());
                    new DXScrollerLayout();
                    new DXSliderLayout();
                } catch (Throwable th) {
                    try {
                        DXError dXError = new DXError("dinamicx");
                        DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_ENGINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_ENGINE_INIT_ENV, DXError.DXERROR_ENGINE_CREATE_VIEW_IN_GLOBAL_CENTER);
                        dXErrorInfo.reason = DXExceptionUtil.getStackTrace(th);
                        dXError.dxErrorInfoList.add(dXErrorInfo);
                        DXAppMonitor.trackerError(dXError);
                    } catch (Throwable unused) {
                    }
                }
            }
        }, "DXGlobalCenter").start();
        try {
            globalParserMap.put(DXHashConstant.DX_DATAPARSER_DATA, new DXExpressionParser());
            globalParserMap.put(DXParentSubDataParser.DX_PARSER_PARENTSUBDATA, new DXParentSubDataParser());
            globalParserMap.put(DXHashConstant.DX_DATAPARSER_CONST, new DXConstantParser());
            globalParserMap.put(DXHashConstant.DX_DATAPARSER_SUBDATA, new DXSubDataParser());
            globalParserMap.put(DXHashConstant.DX_DATAPARSER_LASTDATA, new DXLastdataParser());
            globalParserMap.put(4399723831998020670L, new DXListDataDataParser());
            globalParserMap.put(1597069669224900237L, new DXEventChainDataDataParser());
            globalParserMap.put(5680234302234270868L, new DXEventChainEventDataDataParser());
            globalParserMap.put(6173462809577930310L, new DXRootDataDataParser());
            globalParserMap.put(DXHashConstant.DX_DATAPARSER_GET_ENGINE_STORAGE, new DXDataParserGetEngineStorage());
            globalParserMap.put(DXHashConstant.DX_DATAPARSER_GET_CHAIN_STORAGE, new DXDataParserGetChainStorage());
            globalParserMap.put(-7608311581340923672L, new DXSubdataIndexDataParser());
            globalParserMap.put(-1464634009013122078L, new DXDataParserTemplateData());
            globalParserMap.put(DXDataParserAbilityHub.DX_PARSER_ABILITYHUB, new DXDataParserAbilityHub());
            globalParserMap.put(DXDataParserDxEventProp.DX_PARSER_DXEVENTPROP, new DXDataParserDxEventProp());
            globalParserMap.put(DXScreenFunction.DX_PARSER_SCREEN, new DXScreenFunction());
            globalParserMap.put(DXHashConstant.DX_DATAPARSER_SUBSTR, new DXDataParserStringSubstr());
            globalParserMap.put(DXHashConstant.DX_DATAPARSER_LOWERCASE, new DXDataParserStringLowercase());
            globalParserMap.put(DXHashConstant.DX_DATAPARSER_UPPERCASE, new DXDataParserStringUppercase());
            globalParserMap.put(DXHashConstant.DX_DATAPARSER_CONCAT, new DXDataParserStringConcat());
            globalParserMap.put(DXHashConstant.DX_DATAPARSER_TRIM, new DXDataParserTrim());
            globalParserMap.put(DXHashConstant.DX_PARSER_STRSPLIT, new DXDataParserStrSplit());
            globalParserMap.put(DXHashConstant.DX_PARSER_UNICODE, new DXDataParserUnicode());
            globalParserMap.put(DXHashConstant.DX_DATAPARSER_LEN, new DXDataParserLength());
            globalParserMap.put(DXHashConstant.DX_DATAPARSER_EQUAL, new DXDataParserEqual());
            globalParserMap.put(DXHashConstant.DX_DATAPARSER_AND, new DXDataParserAnd());
            globalParserMap.put(DXHashConstant.DX_DATAPARSER_OR, new DXDataParserOr());
            globalParserMap.put(DXHashConstant.DX_DATAPARSER_NOT, new DXDataParserNot());
            globalParserMap.put(DXHashConstant.DX_DATAPARSER_TRIPLE, new DXDataParserTriple());
            globalParserMap.put(795925L, new DXDataParserIf());
            globalParserMap.put(DXHashConstant.DX_DATAPARSER_ELSE, new DXDataParserElse());
            globalParserMap.put(DXHashConstant.DX_DATAPARSER_ARRAY_GET, new DXDataParserArrayGet());
            globalParserMap.put(DXHashConstant.DX_PARSER_ARRAY_REMOVE, new DXDataParserArrayRemove());
            globalParserMap.put(DXHashConstant.DX_DATAPARSER_DICT_GET, new DXDataParserGet());
            globalParserMap.put(DXHashConstant.DX_DATAPARSER_ARRAY_FIND, new DXDataParserFind());
            globalParserMap.put(DXHashConstant.DX_DATAPARSER_ARRAY_CONTAINS, new DXDataParserArrayContains());
            globalParserMap.put(DXHashConstant.DX_DATAPARSER_INDEX_OF, new DXDataParserIndexOf());
            globalParserMap.put(DXHashConstant.DX_DATAPARSER_INDEX_OF_VALUE, new DXDataParserIndexOfValues());
            globalParserMap.put(DXHashConstant.DX_DATAPARSER_ISRTL, new DXDataParserIsRtl());
            globalParserMap.put(DXHashConstant.DX_DATAPARSER_PLATFORM, new DXDataParserPlatform());
            globalParserMap.put(DXDataParserDXEnv.DX_PARSER_DX_ENV, new DXDataParserDXEnv());
            globalParserMap.put(DXDataParserAdd.DX_PARSER_ADD, new DXDataParserAdd());
            globalParserMap.put(DXDataParserSub.DX_PARSER_SUB, new DXDataParserSub());
            globalParserMap.put(DXDataParserMul.DX_PARSER_MUL, new DXDataParserMul());
            globalParserMap.put(DXDataParserDiv.DX_PARSER_DIV, new DXDataParserDiv());
            globalParserMap.put(DXDataParserMod.DX_PARSER_MOD, new DXDataParserMod());
            globalParserMap.put(DXDataParserGreater.DX_PARSER_GREATER, new DXDataParserGreater());
            globalParserMap.put(DXDataParserGreaterEqual.DX_PARSER_GREATEREQUAL, new DXDataParserGreaterEqual());
            globalParserMap.put(DXDataParserLess.DX_PARSER_LESS, new DXDataParserLess());
            globalParserMap.put(DXDataParserLessEqual.DX_PARSER_LESSEQUAL, new DXDataParserLessEqual());
            globalParserMap.put(DXDataParserNotEqual.DX_PARSER_NOTEQUAL, new DXDataParserNotEqual());
            globalParserMap.put(DXDataParserToDouble.DX_PARSER_TODOUBLE, new DXDataParserToDouble());
            globalParserMap.put(DXDataParserToLong.DX_PARSER_TOLONG, new DXDataParserToLong());
            globalParserMap.put(DXDataParserToStr.DX_PARSER_TOSTR, new DXDataParserToStr());
            globalParserMap.put(DXDataParserCeil.DX_PARSER_CEIL, new DXDataParserCeil());
            globalParserMap.put(DXDataParserFloor.DX_PARSER_FLOOR, new DXDataParserFloor());
            globalParserMap.put(DXDataParserRound.DX_PARSER_ROUND, new DXDataParserRound());
            globalParserMap.put(DXDataParserOrange.DX_DATA_PARSER_ORANGE, new DXDataParserOrange());
            globalParserMap.put(DXDataParserAbs.DX_PARSER_ABS, new DXDataParserAbs());
            globalParserMap.put(DXDataParserLinearGradient.DX_PARSER_LINEAR_GRADIENT, new DXDataParserLinearGradient());
            globalParserMap.put(DXDataParserToBindingXUnit.DX_PARSER_TOBINDINGXUNIT, new DXDataParserToBindingXUnit());
            globalParserMap.put(DXDataParserMax.DX_PARSER_MAX, new DXDataParserMax());
            globalParserMap.put(DXDataParserMin.DX_PARSER_MIN, new DXDataParserMin());
            globalParserMap.put(DXDataParserGetVisibleRect.DX_PARSER_GETVISIBLERECT, new DXDataParserGetVisibleRect());
            globalParserMap.put(DXDataParserIsDarkMode.DX_PARSER_ISDARKMODE, new DXDataParserIsDarkMode());
            globalParserMap.put(DXDataParserColorMap.DX_PARSER_COLORMAP, new DXDataParserColorMap());
            globalParserMap.put(DXDataParserDataParserNotFound.DX_PARSER_DATAPARSERNOTFOUND, new DXDataParserDataParserNotFound());
            globalParserMap.put(DXDataParserEventHandlerNotFound.DX_PARSER_EVENTHANDLERNOTFOUND, new DXDataParserEventHandlerNotFound());
            globalParserMap.put(DXDataParserDXVersionGreaterThanOrEqualTo.DX_PARSER_DXVERSION_GREATERTHANOREQUALTO, new DXDataParserDXVersionGreaterThanOrEqualTo());
            globalParserMap.put(DXDataParserRecyclerDataIndex.DX_PARSER_RECYCLERDATAINDEX, new DXDataParserRecyclerDataIndex());
            globalParserMap.put(DXDataParserGetRecyclerStateDataSource.DX_PARSER_GETRECYCLERSTATEDATASOURCE, new DXDataParserGetRecyclerStateDataSource());
            globalParserMap.put(DXDataParserArrayConcat.DX_PARSER_ARRAY_CONCAT, new DXDataParserArrayConcat());
            globalParserMap.put(DXDataParserRecyclerCurrentPosition.DX_DATA_PARSER_RECYCLER_CURRENT_POSITION, new DXDataParserRecyclerCurrentPosition());
            globalParserMap.put(DXDataParserQueryRecyclerCellIndexByUserId.DX_PARSER_QUERYRECYCLERCELLINDEXBYUSERID, new DXDataParserQueryRecyclerCellIndexByUserId());
            globalParserMap.put(DXDataParserSubArray.DX_PARSER_SUB_ARRAY, new DXDataParserSubArray());
            globalParserMap.put(DXDataParserFontSize.DX_PARSER_SIZEBYFACTOR, new DXDataParserFontSize());
            globalParserMap.put(DXDataParserIsElder.DX_PARSER_ISELDER, new DXDataParserIsElder());
            globalParserMap.put(DXDataParserContainsStr.DX_PARSER_CONTAINSSTR, new DXDataParserContainsStr());
            globalParserMap.put(DXDataParserDxAB.DX_PARSER_DXAB, new DXDataParserDxAB());
            globalParserMap.put(DXDataParserKv.DX_PARSER_KV, new DXDataParserKv());
            globalParserMap.put(DXDataParserMergeObj.DX_PARSER_MERGEOBJ, new DXDataParserMergeObj());
            globalParserMap.put(DXDataParserGetTemplateInfo.DX_PARSER_GETTEMPLATEINFO, new DXDataParserGetTemplateInfo());
            globalParserMap.put(DXDataParserDxDeviceLevel.DX_PARSER_DXDEVICELEVEL, new DXDataParserDxDeviceLevel());
            globalParserMap.put(-7801350391660369312L, new DXDataParserVideoControlConfig());
            globalParserMap.put(DXGetWidgetPropertyValueDataParser.DX_PARSER_GETWIDGETPROPERTYVALUE, new DXGetWidgetPropertyValueDataParser());
            globalParserMap.put(DXDataParserDxDefaultScale.DX_PARSER_DXDEFAULTSCALE, new DXDataParserDxDefaultScale());
            globalParserMap.put(DXDataParserPx.DX_PARSER_PX, new DXDataParserPx());
            globalParserMap.put(DXDataParserApToNp.DX_PARSER_APTONP, new DXDataParserApToNp());
            globalParserMap.put(DXDataParserNpToAp.DX_PARSER_NPTOAP, new DXDataParserNpToAp());
            globalParserMap.put(DXDataParserNp.DX_PARSER_NP, new DXDataParserNp());
            globalParserMap.put(DXDataParserToJSONString.DX_PARSER_TOJSONSTRING, new DXDataParserToJSONString());
            globalParserMap.put(DXDataParserToJSONObject.DX_PARSER_TOJSONOBJECT, new DXDataParserToJSONObject());
            globalParserMap.put(DXDataParserToJSONArray.DX_PARSER_TOJSONARRAY, new DXDataParserToJSONArray());
            globalParserMap.put(DXDataParserTtid.DX_PARSER_TTID, new DXDataParserTtid());
            globalParserMap.put(DXDataParserIsGp.DX_PARSER_ISGP, new DXDataParserIsGp());
            globalParserMap.put(DXLocalizedTextDataParser.DX_PARSER_LOCALIZEDTEXT, new DXLocalizedTextDataParser());
            globalParserMap.put(DXAppLocalizedTextDataParser.DX_PARSER_APPLOCALIZEDTEXT, new DXAppLocalizedTextDataParser());
            globalParserMap.put(ParserIsLanguageDXDataParse.DX_PARSER_ISLANGUAGE, new ParserIsLanguageDXDataParse());
            globalParserMap.put(DXDataParserAdaptiveScreenConfig.DX_PARSER_ADAPTIVESCREENCONFIG, new DXDataParserAdaptiveScreenConfig());
            globalParserMap.put(DXDataParserScreenInfo.DX_PARSER_SCREENINFO, new DXDataParserScreenInfo());
            globalParserMap.put(DXDataParserMegaAbilityHub.DX_PARSER_MEGAABILITYHUB, new DXDataParserMegaAbilityHub());
            globalParserMap.put(DXDataParserGetVariable.DX_PARSER_GETVARIABLE, new DXDataParserGetVariable());
            globalParserMap.put(DXDataParserGetSubVariable.DX_PARSER_GET_SUB_VARIABLE, new DXDataParserGetSubVariable());
            globalParserMap.put(DXDataParserTransformedDesignToken.DX_PARSER_TRANSFORMEDDESIGNTOKEN, new DXDataParserTransformedDesignToken());
            globalWidgetNodeMap.put(DXHashConstant.DX_WIDGET_VIEW, new DXWidgetNode.Builder());
            globalWidgetNodeMap.put(DXHashConstant.DX_WIDGET_SWITCH, new DXSwitchWidgetNode.Builder());
            globalWidgetNodeMap.put(DXHashConstant.DX_WIDGET_CHECKBOX, new DXCheckBoxWidgetNode.Builder());
            globalWidgetNodeMap.put(DXHashConstant.DX_WIDGET_TEXTINPUT, new DXTextInputWidgetNode.Builder());
            globalWidgetNodeMap.put(DXHashConstant.DX_WIDGET_TEXTVIEW, new DXTextViewWidgetNode.Builder());
            globalWidgetNodeMap.put(DXHashConstant.DX_WIDGET_COUNTDOWNVIEW, new DXCountDownTimerWidgetNode.Builder());
            globalWidgetNodeMap.put(DXHashConstant.DX_WIDGET_IMAGEVIEW, new DXImageWidgetNode.Builder());
            globalWidgetNodeMap.put(DXHashConstant.DXIMAGEGIFVIEW_IMAGEGIFVIEW, new DXImageWidgetNode.Builder());
            globalWidgetNodeMap.put(DXAnimatedViewWidgetNode.DX_WIDGET_ANIMATEDVIEW, new DXAnimatedViewWidgetNode.Builder());
            globalWidgetNodeMap.put(DXHashConstant.DX_WIDGET_FASTTEXTVIEW, new DXFastTextWidgetNode.Builder());
            globalWidgetNodeMap.put(DXGridItemWidgetNode.DXGRIDITEM_GRIDITEM, new DXGridItemWidgetNode.Builder());
            globalWidgetNodeMap.put(DXTabHeaderLayoutWidgetNode.DXTABHEADERLAYOUT_TABHEADERLAYOUT, new DXTabHeaderLayoutWidgetNode.Builder());
            globalWidgetNodeMap.put(DXTabItemWidgetNode.DXTABITEM_TABITEM, new DXTabItemWidgetNode.Builder());
            globalWidgetNodeMap.put(DXTextInputViewWidgetNode.DXTEXTINPUTVIEW_TEXTINPUTVIEW, new DXTextInputViewWidgetNode.Builder());
            globalWidgetNodeMap.put(DXCalendarViewWidgetNode.DXCALENDARVIEW_CALENDARVIEW, new DXCalendarViewWidgetNode.Builder());
            globalWidgetNodeMap.put(DXSectionLayout.DXSECTIONLAYOUT_SECTIONLAYOUT, new DXSectionLayout.Builder());
            globalWidgetNodeMap.put(DXHashConstant.DX_WIDGET_FRAMELAYOUT, new DXFrameLayoutWidgetNode.Builder());
            globalWidgetNodeMap.put(DXHashConstant.DX_WIDGET_LINEARLAYOUT, new DXLinearLayoutWidgetNode.Builder());
            globalWidgetNodeMap.put(DXHashConstant.DX_WIDGET_LISTLAYOUT, new DXListLayout.Builder());
            globalWidgetNodeMap.put(DXHashConstant.DX_ADAPTIVELINEARLAYOUT, new DXAdaptiveLinearLayoutWidgetNode.Builder());
            globalWidgetNodeMap.put(DXScrollerLayout.DX_SCROLLER_LAYOUT, new DXScrollerLayout.Builder());
            globalWidgetNodeMap.put(DXRecyclerLayout.DXRECYCLERLAYOUT_RECYCLERLAYOUT, new DXRecyclerLayout.Builder());
            globalWidgetNodeMap.put(DXViewPager.DXVIEWPAGER_VIEWPAGER, new DXViewPager.Builder());
            globalWidgetNodeMap.put(DXTemplateWidgetNode.DXTEMPLATE_TEMPLATE, new DXTemplateWidgetNode.Builder());
            globalWidgetNodeMap.put(DXSliderLayout.DX_SLIDER_LAYOUT, new DXSliderLayout.Builder());
            globalWidgetNodeMap.put(DXPageIndicator.DX_PAGE_INDICATOR, new DXPageIndicator.Builder());
            globalWidgetNodeMap.put(DXScrollerIndicator.DX_SCROLLER_INDICATOR, new DXScrollerIndicator.Builder());
            globalWidgetNodeMap.put(DXGridLayoutWidgetNode.DX_GRID_LAYOUT, new DXGridLayoutWidgetNode.Builder());
            globalWidgetNodeMap.put(DXRichTextWidgetNode.DXRICHTEXT_RICHTEXT, new DXRichTextWidgetNode.Builder());
            globalWidgetNodeMap.put(DXTextSpanWidgetNode.DXTEXTSPAN_TEXTSPAN, new DXTextSpanWidgetNode.Builder());
            globalWidgetNodeMap.put(DXImageSpanWidgetNode.DXIMAGESPAN_IMAGESPAN, new DXImageSpanWidgetNode.Builder());
            globalWidgetNodeMap.put(DXGroupSpanWidgetNode.DXGROUPSPAN_GROUPSPAN, new DXGroupSpanWidgetNode.Builder());
            globalWidgetNodeMap.put(4861660327064501257L, new DXConditionalNodeWidgetNode.Builder());
            globalButterWidgetNodeMap.put(DXScrollerLayout.DX_SCROLLER_LAYOUT, new DXV3WrapperLayout.Builder(new DXNanoScrollerLayoutComponentDesc()));
            globalButterWidgetNodeMap.put(DXSliderLayout.DX_SLIDER_LAYOUT, new DXV3WrapperLayout.Builder(new DXNanoSliderLayoutComponentDesc()));
            globalButterWidgetNodeMap.put(DXScrollerIndicator.DX_SCROLLER_INDICATOR, new DXV3WrapperWidgetNode.Builder(new DXNanoScrollerIndicatorComponentDesc()));
            globalEventHandlerMap.put(DXBindingXEventHandler.DX_EVENT_BINDINGX, new DXBindingXEventHandler());
            globalEventHandlerMap.put(DXEventChainEventHandler.DX_EVENT_EVENTCHAIN, new DXEventChainEventHandler());
            globalEventHandlerMap.put(DXShowDXPreviewUrlEventHandler.DX_EVENT_SHOWDXPREVIEWURL, new DXShowDXPreviewUrlEventHandler());
            globalEventHandlerMap.put(DXKtChainEventHandler.DX_KT_EVENT_EVENTCHAIN, new DXKtChainEventHandler());
            dxGlobalMegaAbility.put("DXLog", new DXLogAbility());
        } catch (Throwable th) {
            try {
                DXError dXError = new DXError("dinamicx");
                DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_ENGINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_ENGINE_INIT_ENV, DXError.DXERROR_ENGINE_CREATE_VIEW_IN_GLOBAL_CENTER_MAP);
                dXErrorInfo.reason = DXExceptionUtil.getStackTrace(th);
                dXError.dxErrorInfoList.add(dXErrorInfo);
                DXAppMonitor.trackerError(dXError);
            } catch (Throwable unused) {
            }
        }
    }

    public static DXLongSparseArray<IDXDataParser> getGlobalParserMap() {
        return globalParserMap;
    }

    public static DXLongSparseArray<IDXEventHandler> getGlobalEventHandlerMap() {
        return globalEventHandlerMap;
    }

    public static DXLongSparseArray<IDXBuilderWidgetNode> getGlobalWidgetNodeMap() {
        return globalWidgetNodeMap;
    }

    public static IDXDownloader getDxDownloader() {
        return dxDownloader;
    }

    public static IDXWebImageInterface getDxWebImageInterface(DXRuntimeContext dXRuntimeContext) {
        if (DXConfigCenter.useNewImageInterface(dXRuntimeContext)) {
            IDXWebImageInterface iDXWebImageInterface = dxNewImageInterface;
            return iDXWebImageInterface != null ? iDXWebImageInterface : dxWebImageInterface;
        }
        return dxWebImageInterface;
    }

    public static IDXRichTextImageInterface getDxRichTextImageInterface(DXRuntimeContext dXRuntimeContext) {
        if (dxNewRichTextImageInterface != null && DXConfigCenter.isNewRichTextImageInterface()) {
            return dxNewRichTextImageInterface;
        }
        return dxRichTextImageInterface;
    }

    public static IDXAbTestInterface getDXAbTestInterface() {
        return dxAbTestInterface;
    }

    public static IDXWebImageInterface getDxWebImageInterface() {
        return dxWebImageInterface;
    }

    @Nullable
    public static IDXConfigInterface getDxConfigInterface() {
        return dxConfigInterface;
    }

    public static IDXBuilderAbilityEngine getBuilderAbilityEngine() {
        return builderAbilityEngine;
    }

    public static IDXWebImageUrlInterface getDxWebImageUrlInterface() {
        return dxWebImageUrlInterface;
    }

    public static IDXHardwareInterface getDxHardwareInterface() {
        return dxHardwareInterface;
    }

    @Nullable
    public static IDXAutoSizeInterface getIdxAutoSizeInterface() {
        return idxAutoSizeInterface;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static IDXV4Protocol getIdxv4Protocol() {
        return idxv4Protocol;
    }

    public static IDXApmManager getDxApmManager() {
        return idxApmManager;
    }

    public static DXLongSparseArray<IDXBuilderWidgetNode> getGlobalButterWidgetNodeMap() {
        return globalButterWidgetNodeMap;
    }

    public static IDXPerformanceInterface getIdxPerformanceInterface() {
        return idxPerformanceInterface;
    }

    public static IDXVirtualPriorityExecutor getIdxVirtualPriorityExecutor() {
        return idxVirtualPriorityExecutor;
    }

    public static IDXLanguageInterface getIDXLanguageInterface() {
        return mIDXLanguageInterface;
    }
}
