package com.taobao.android.dinamicx.template.loader;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.DXABGlobalManager;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.eventchain.DXEventChains;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.expression.DXExprNode;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.log.DXRemoteLog;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.template.DXTemplateInfoManager;
import com.taobao.android.dinamicx.template.loader.binary.DXBigStringLoader;
import com.taobao.android.dinamicx.template.loader.binary.DXChildTemplateLoader;
import com.taobao.android.dinamicx.template.loader.binary.DXCodeReader;
import com.taobao.android.dinamicx.template.loader.binary.DXEnumLoader;
import com.taobao.android.dinamicx.template.loader.binary.DXEventChainLoader;
import com.taobao.android.dinamicx.template.loader.binary.DXExprCodeLoader;
import com.taobao.android.dinamicx.template.loader.binary.DXExprV2CodeLoader;
import com.taobao.android.dinamicx.template.loader.binary.DXExtensionLoader;
import com.taobao.android.dinamicx.template.loader.binary.DXScriptCodeLoader;
import com.taobao.android.dinamicx.template.loader.binary.DXSlotLoaderUtil;
import com.taobao.android.dinamicx.template.loader.binary.DXStringLoader;
import com.taobao.android.dinamicx.template.loader.binary.DXUiCodeLoader;
import com.taobao.android.dinamicx.widget.DXLayout;
import com.taobao.android.dinamicx.widget.DXOriginTreeProperty;
import com.taobao.android.dinamicx.widget.DXTemplateWidgetNode;
import com.taobao.android.dinamicx.widget.DXUnKnownNode;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode;
import com.taobao.android.dinamicx.widget.utils.DXScreenTool;
import com.taobao.android.dxcommon.DXNanoEventLoader;
import com.taobao.android.dxv4common.v4protocol.IDXBinaryLoader;
import java.util.HashMap;
import java.util.Stack;

/* JADX INFO: loaded from: classes6.dex */
public class DXBinaryLoader implements IDXBinaryLoader {
    protected static final int DEFAULT_AUTO_ID = 1000;
    public static final int EVENTCHAIN_MINOR_VERSION = 7;
    static final String FILE_START_TAG = "ALIDX";
    public static final int MAJOR_VERSION = 3;
    public static final int MINOR_VERSION_0 = 0;
    public static final int MINOR_VERSION_1 = 1;
    public static final int MINOR_VERSION_10 = 10;
    public static final int MINOR_VERSION_12 = 12;
    public static final int MINOR_VERSION_13 = 13;
    public static final int MINOR_VERSION_8 = 8;
    public static final int MINOR_VERSION_9 = 9;
    public static final int STATE_continue = 0;
    public static final int STATE_failed = 2;
    public static final int STATE_successful = 1;
    private static final String TAG = "BinaryLoader_TMTEST";
    public static final short TYPE_ADAPTIVE_UNIT = 32;
    public static final short TYPE_BIG_STRING = 2048;
    public static final short TYPE_COLOR = 16;
    public static final short TYPE_DOUBLE = 4;
    public static final short TYPE_ENUM = 512;
    public static final short TYPE_INT = 1;
    public static final short TYPE_LIST = 128;
    public static final short TYPE_LONG = 2;
    public static final short TYPE_MAP = 256;
    public static final short TYPE_NATIVE_UNIT = 64;
    public static final short TYPE_OBJECT = 1024;
    public static final short TYPE_STRING = 8;
    protected DXBigStringLoader bigStringLoader;
    protected DXChildTemplateLoader dxChildTemplateLoader;
    protected DXExprV2CodeLoader dxExprScriptCodeLoader;
    protected DXExtensionLoader dxExtensionLoader;
    protected DXScriptCodeLoader dxScriptCodeLoader;
    private DXSlotLoaderUtil dxSlotLoader;
    protected DXEnumLoader enumLoader;
    protected DXEventChainLoader eventChainLoader;
    protected DXExprCodeLoader exprCodeLoader;
    protected int minorVersion;
    DXNanoEventLoader nanoEventLoader;
    protected DXUiCodeLoader uiCodeLoader;
    protected DXStringLoader varStringLoader;
    protected Stack<DXWidgetNode> nodeStack = new Stack<>();
    protected int autoId = 1000;
    protected DXStringLoader stringLoader = new DXStringLoader();

    public DXBinaryLoader() {
        DXStringLoader dXStringLoader = new DXStringLoader();
        this.varStringLoader = dXStringLoader;
        this.exprCodeLoader = new DXExprCodeLoader(dXStringLoader);
        this.uiCodeLoader = new DXUiCodeLoader();
        this.enumLoader = new DXEnumLoader(this.varStringLoader);
        DXExtensionLoader dXExtensionLoader = new DXExtensionLoader();
        this.dxExtensionLoader = dXExtensionLoader;
        this.eventChainLoader = new DXEventChainLoader(dXExtensionLoader);
        this.dxExprScriptCodeLoader = new DXExprV2CodeLoader();
        this.dxScriptCodeLoader = new DXScriptCodeLoader();
        this.dxChildTemplateLoader = new DXChildTemplateLoader();
        this.dxSlotLoader = new DXSlotLoaderUtil();
        this.bigStringLoader = new DXBigStringLoader();
        this.nanoEventLoader = new DXNanoEventLoader();
    }

    @Override // com.taobao.android.dxv4common.v4protocol.IDXBinaryLoader
    public DXWidgetNode loadFromBuffer(byte[] bArr, DXRuntimeContext dXRuntimeContext, Context context, boolean z) {
        DXEventChains dXEventChainsCreateEventChain;
        if (bArr == null) {
            dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_BINARY_FILE_EMPTY));
            DXRemoteLog.remoteLoge("DXBinaryLoader loadFromBuffer null == buf");
            return null;
        }
        DXCodeReader dXCodeReaderLoadFromBufferInternally = loadFromBufferInternally(bArr, dXRuntimeContext, z, context);
        DXWidgetNode dXWidgetNodeCreateWidgetTree = createWidgetTree(dXCodeReaderLoadFromBufferInternally, dXRuntimeContext, context);
        if (dXWidgetNodeCreateWidgetTree == null) {
            DXRemoteLog.remoteLoge("DXBinaryLoader loadFromBuffer dxWidgetNode == null!");
            return null;
        }
        if (this.minorVersion >= 7 && (dXEventChainsCreateEventChain = createEventChain(dXCodeReaderLoadFromBufferInternally, dXRuntimeContext, context)) != null) {
            dXWidgetNodeCreateWidgetTree.setDxEventChains(dXEventChainsCreateEventChain);
        }
        if (this.minorVersion >= 8) {
            dXWidgetNodeCreateWidgetTree.setDxExprBytes(this.dxExprScriptCodeLoader.getExprBytes());
            if (this.dxExprScriptCodeLoader.getExprBytes() != null && this.dxExprScriptCodeLoader.getExprBytes().length > 0 && dXRuntimeContext.getEngineContext().getDXExprEngine() != null) {
                dXRuntimeContext.getEngineContext().getDXExprEngine().decode(dXRuntimeContext.getDxTemplateItem().getIdentifier(), this.dxExprScriptCodeLoader.getExprBytes(), 0);
            }
            this.dxScriptCodeLoader.loadBytes(dXRuntimeContext, z);
        }
        if (this.minorVersion >= 8 && z) {
            processChildTemplate(dXWidgetNodeCreateWidgetTree, dXWidgetNodeCreateWidgetTree);
        }
        if (this.minorVersion >= 9) {
            dXWidgetNodeCreateWidgetTree.setCodeMap(this.exprCodeLoader.getCodeMap());
        }
        return dXWidgetNodeCreateWidgetTree;
    }

    private void processChildTemplate(DXWidgetNode dXWidgetNode, DXWidgetNode dXWidgetNode2) {
        if (dXWidgetNode2 == null) {
            return;
        }
        if (dXWidgetNode2 instanceof DXTemplateWidgetNode) {
            DXTemplateWidgetNode dXTemplateWidgetNode = (DXTemplateWidgetNode) dXWidgetNode2;
            if (dXTemplateWidgetNode.get__StorageType() == 2) {
                dXWidgetNode = this.dxChildTemplateLoader.getTemplateWidget(dXTemplateWidgetNode.getName() + "_" + dXTemplateWidgetNode.getVersion());
                if (dXWidgetNode != null) {
                    if (DXConfigCenter.dinamicEmbadTemplateBugfix()) {
                        if (DXABGlobalManager.isOpenOnBeforeDeepCloneOpt()) {
                            dXTemplateWidgetNode.addChild(dXWidgetNode.deepCloneForEmbed(dXWidgetNode.getDXRuntimeContext()), false);
                        } else {
                            dXTemplateWidgetNode.addChild(dXWidgetNode.deepClone(dXWidgetNode.getDXRuntimeContext()), false);
                        }
                    } else {
                        dXTemplateWidgetNode.addChild(dXWidgetNode, false);
                    }
                }
            } else if (dXTemplateWidgetNode.get__StorageType() == 1) {
                if (dXTemplateWidgetNode.getChildrenCount() != 1) {
                    DXLog.m78477e("DinamicX", "内联的子模版有问题，其getChildrenCount() != 1");
                } else {
                    DXWidgetNode childAt = dXTemplateWidgetNode.getChildAt(0);
                    childAt.setDxEventChains(dXWidgetNode.getDxEventChains());
                    childAt.setAnimation(dXWidgetNode.getAnimation());
                    childAt.setDxExprBytes(dXWidgetNode.getDxExprBytes());
                    dXWidgetNode = childAt;
                }
            } else {
                dXTemplateWidgetNode.isRemote();
            }
        }
        if ((dXWidgetNode2 instanceof DXLayout) || dXWidgetNode2.getChildrenCount() > 0) {
            for (int i = 0; i < dXWidgetNode2.getChildrenCount(); i++) {
                processChildTemplate(dXWidgetNode, dXWidgetNode2.getChildAt(i));
            }
        }
    }

    private DXCodeReader loadFromBufferInternally(byte[] bArr, DXRuntimeContext dXRuntimeContext, boolean z, Context context) {
        int i;
        DXCodeReader dXCodeReader = new DXCodeReader();
        String str = new String(bArr, 0, 5);
        if (!FILE_START_TAG.equals(str)) {
            Log.e(TAG, "loadFromBuffer failed tag is invalidate:" + str);
            dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_BINARY_FILE_TAG_ERROR));
            if (DXConfigCenter.removeWhenFileIsInvalid()) {
                DXTemplateInfoManager.removeWhenFileIsInvalid(dXRuntimeContext.getBizType(), dXRuntimeContext.getDxTemplateItem(), "remove loadFromBuffer failed tag is invalidate:");
            }
            return null;
        }
        dXCodeReader.setCode(bArr);
        dXCodeReader.seekBy(5);
        if (dXCodeReader.readByte() != 3) {
            dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_BINARY_MAJOR_VERSION_ERROR));
            return null;
        }
        this.minorVersion = dXCodeReader.readShort();
        short s = dXCodeReader.readShort();
        String str2 = new String(dXCodeReader.getCode(), dXCodeReader.getPos(), (int) s);
        dXCodeReader.seekBy(s);
        dXCodeReader.setVersion(dXCodeReader.readShort());
        int i2 = dXCodeReader.readInt();
        int i3 = dXCodeReader.readInt();
        int i4 = dXCodeReader.readInt();
        int i5 = dXCodeReader.readInt();
        int i6 = dXCodeReader.readInt();
        int i7 = dXCodeReader.readInt();
        int i8 = dXCodeReader.readInt();
        int i9 = dXCodeReader.readInt();
        int i10 = dXCodeReader.readInt();
        int i11 = dXCodeReader.readInt();
        int i12 = this.minorVersion;
        if (i12 >= 7) {
            this.eventChainLoader.setMinorVersion(i12);
            this.eventChainLoader.setEventChainCodeStartPos(dXCodeReader.readInt());
            this.eventChainLoader.setEventChainCodeLength(dXCodeReader.readInt());
            this.eventChainLoader.setEventChainStringStartPos(dXCodeReader.readInt());
            this.eventChainLoader.setEventChainStringLength(dXCodeReader.readInt());
            this.eventChainLoader.setEventChainExprStartPos(dXCodeReader.readInt());
            this.eventChainLoader.setEventChainExprLength(dXCodeReader.readInt());
        }
        if (this.minorVersion >= 8) {
            this.dxExprScriptCodeLoader.setStartPos(dXCodeReader.readInt());
            this.dxExprScriptCodeLoader.setLength(dXCodeReader.readInt());
            this.dxChildTemplateLoader.setChildTemplateStartPos(dXCodeReader.readInt());
            this.dxChildTemplateLoader.setChildTemplateLength(dXCodeReader.readInt());
        }
        if (this.minorVersion >= 10) {
            int i13 = dXCodeReader.readInt();
            i = i9;
            this.bigStringLoader.setBigStringLength(dXCodeReader.readInt());
            this.bigStringLoader.setBigStringStartPos(i13);
        } else {
            i = i9;
        }
        if (this.minorVersion >= 12) {
            this.dxExtensionLoader.setStartPos(dXCodeReader.readInt());
            this.dxExtensionLoader.setLength(dXCodeReader.readInt());
        }
        if (this.minorVersion >= 13) {
            this.nanoEventLoader.setStart(dXCodeReader.readInt());
            this.nanoEventLoader.setLen(dXCodeReader.readInt());
        }
        try {
            if (this.minorVersion >= 13) {
                this.nanoEventLoader.loadFromBuffer(dXCodeReader);
            }
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
        }
        if (this.minorVersion >= 10) {
            this.bigStringLoader.loadFromBuffer(dXCodeReader, dXRuntimeContext);
        }
        if (this.minorVersion >= 12) {
            this.dxExtensionLoader.loadFromBuffer(dXCodeReader, dXRuntimeContext);
        }
        if (this.minorVersion >= 8) {
            this.dxChildTemplateLoader.loadChildTemplates(dXCodeReader, dXRuntimeContext, context);
        }
        if (dXCodeReader.seek(i2)) {
            this.uiCodeLoader.loadFromBuffer(str2, i3, dXCodeReader);
            if (dXCodeReader.getPos() == i4) {
                if (!this.stringLoader.loadFromBuffer(i5, dXCodeReader, dXRuntimeContext)) {
                    DXRemoteLog.remoteLoge("string loadFromBuffer error!");
                }
            } else {
                dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_BINARY_FILE_STRING_LOADER_POSITION_ERROR, "string pos error:" + i4 + "  read pos:" + dXCodeReader.getPos()));
            }
            if (dXCodeReader.getPos() == i6) {
                if (!this.varStringLoader.loadFromBuffer(i7, dXCodeReader, dXRuntimeContext)) {
                    DXRemoteLog.remoteLoge("var string loadFromBuffer error!");
                }
            } else {
                dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_BINARY_FILE_VARSTRING_LOADER_POSITION_ERROR, "var string pos error:" + i4 + "  read pos:" + dXCodeReader.getPos()));
            }
            if (dXCodeReader.getPos() == i8) {
                if (!this.exprCodeLoader.loadFromBuffer(i, dXCodeReader, dXRuntimeContext)) {
                    DXRemoteLog.remoteLoge("expr loadFromBuffer error!");
                }
            } else {
                dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_BINARY_FILE_EXPR_LOADER_POSITION_ERROR, "expr pos error:" + i8 + "  read pos:" + dXCodeReader.getPos()));
            }
            if (dXCodeReader.getPos() == i10) {
                if (!this.enumLoader.loadFromBuffer(i11, dXCodeReader, dXRuntimeContext)) {
                    DXRemoteLog.remoteLoge("enum loadFromBuffer error!");
                }
            } else {
                dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_BINARY_FILE_ENUM_LOADER_POSITION_ERROR, "enum pos error:" + i8 + "  read pos:" + dXCodeReader.getPos()));
            }
        } else {
            dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_BINARY_FILE_UI_LOADER_POSITION_ERROR));
        }
        try {
            if (this.minorVersion >= 7 && !this.eventChainLoader.loadFromBuffer(dXCodeReader, dXRuntimeContext)) {
                DXRemoteLog.remoteLoge("event chain loadFromBuffer error!");
            }
        } catch (Exception e) {
            DXExceptionUtil.printStack(e);
            dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_PIPELINE_STAGE_LOAD_EVENT_CHIAN_BINARY, DXError.DXERROR_PIPELINE_BINARY_FILE_EVENT_CHAIN_LOADER_EVENTCHIAN, DXExceptionUtil.getStackTrace(e)));
        }
        try {
            if (this.minorVersion >= 8 && !this.dxExprScriptCodeLoader.loadFromBuffer(dXCodeReader, dXRuntimeContext)) {
                DXRemoteLog.remoteLoge("Expr Script loadFromBuffer error!");
            }
        } catch (Throwable th2) {
            DXExceptionUtil.printStack(th2);
            dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_CREATE_LOAD_DX_EXPR_SCRIPT, DXExceptionUtil.getStackTrace(th2)));
        }
        dXCodeReader.seek(i2);
        return dXCodeReader;
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x0401 A[Catch: Exception -> 0x009c, TRY_LEAVE, TryCatch #0 {Exception -> 0x009c, blocks: (B:10:0x0068, B:14:0x007d, B:229:0x0622, B:234:0x0632, B:245:0x066c, B:17:0x009f, B:19:0x00a7, B:21:0x00bc, B:23:0x00c6, B:25:0x00df, B:45:0x0131, B:48:0x013b, B:50:0x0143, B:52:0x017b, B:54:0x0195, B:58:0x01a1, B:144:0x03ea, B:81:0x01d9, B:83:0x01ea, B:85:0x01f6, B:87:0x0223, B:88:0x0228, B:90:0x0239, B:91:0x023e, B:100:0x0265, B:103:0x029c, B:95:0x0259, B:97:0x025f, B:104:0x02a1, B:113:0x02c8, B:116:0x02f1, B:108:0x02bc, B:110:0x02c2, B:117:0x02f6, B:119:0x030c, B:120:0x0311, B:122:0x032f, B:124:0x033b, B:125:0x0348, B:127:0x0359, B:128:0x035e, B:130:0x036f, B:132:0x037b, B:134:0x03a8, B:135:0x03ac, B:137:0x03bd, B:138:0x03c1, B:140:0x03d2, B:141:0x03d6, B:143:0x03e7, B:147:0x0401, B:150:0x0407, B:152:0x0410, B:153:0x0454, B:155:0x046a, B:157:0x0470, B:158:0x0477, B:162:0x048d, B:164:0x0493, B:165:0x0498, B:168:0x04a0, B:170:0x04a6, B:173:0x04b0, B:175:0x04bb, B:177:0x04c4, B:181:0x04d9, B:183:0x04df, B:185:0x04e9, B:187:0x0518, B:189:0x0528, B:191:0x0530, B:193:0x053e, B:195:0x0544, B:196:0x0547, B:198:0x055b, B:199:0x0565, B:202:0x0571, B:204:0x0577, B:207:0x057d, B:209:0x0587, B:211:0x058f, B:213:0x05c4, B:214:0x05cb, B:215:0x05ce, B:217:0x05d4, B:220:0x05dc, B:222:0x05e2, B:37:0x010a, B:39:0x0110, B:41:0x0115, B:43:0x012b, B:105:0x02b0, B:92:0x024d), top: B:249:0x0068, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x048d A[Catch: Exception -> 0x009c, TryCatch #0 {Exception -> 0x009c, blocks: (B:10:0x0068, B:14:0x007d, B:229:0x0622, B:234:0x0632, B:245:0x066c, B:17:0x009f, B:19:0x00a7, B:21:0x00bc, B:23:0x00c6, B:25:0x00df, B:45:0x0131, B:48:0x013b, B:50:0x0143, B:52:0x017b, B:54:0x0195, B:58:0x01a1, B:144:0x03ea, B:81:0x01d9, B:83:0x01ea, B:85:0x01f6, B:87:0x0223, B:88:0x0228, B:90:0x0239, B:91:0x023e, B:100:0x0265, B:103:0x029c, B:95:0x0259, B:97:0x025f, B:104:0x02a1, B:113:0x02c8, B:116:0x02f1, B:108:0x02bc, B:110:0x02c2, B:117:0x02f6, B:119:0x030c, B:120:0x0311, B:122:0x032f, B:124:0x033b, B:125:0x0348, B:127:0x0359, B:128:0x035e, B:130:0x036f, B:132:0x037b, B:134:0x03a8, B:135:0x03ac, B:137:0x03bd, B:138:0x03c1, B:140:0x03d2, B:141:0x03d6, B:143:0x03e7, B:147:0x0401, B:150:0x0407, B:152:0x0410, B:153:0x0454, B:155:0x046a, B:157:0x0470, B:158:0x0477, B:162:0x048d, B:164:0x0493, B:165:0x0498, B:168:0x04a0, B:170:0x04a6, B:173:0x04b0, B:175:0x04bb, B:177:0x04c4, B:181:0x04d9, B:183:0x04df, B:185:0x04e9, B:187:0x0518, B:189:0x0528, B:191:0x0530, B:193:0x053e, B:195:0x0544, B:196:0x0547, B:198:0x055b, B:199:0x0565, B:202:0x0571, B:204:0x0577, B:207:0x057d, B:209:0x0587, B:211:0x058f, B:213:0x05c4, B:214:0x05cb, B:215:0x05ce, B:217:0x05d4, B:220:0x05dc, B:222:0x05e2, B:37:0x010a, B:39:0x0110, B:41:0x0115, B:43:0x012b, B:105:0x02b0, B:92:0x024d), top: B:249:0x0068, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x049e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x04b0 A[Catch: Exception -> 0x009c, TryCatch #0 {Exception -> 0x009c, blocks: (B:10:0x0068, B:14:0x007d, B:229:0x0622, B:234:0x0632, B:245:0x066c, B:17:0x009f, B:19:0x00a7, B:21:0x00bc, B:23:0x00c6, B:25:0x00df, B:45:0x0131, B:48:0x013b, B:50:0x0143, B:52:0x017b, B:54:0x0195, B:58:0x01a1, B:144:0x03ea, B:81:0x01d9, B:83:0x01ea, B:85:0x01f6, B:87:0x0223, B:88:0x0228, B:90:0x0239, B:91:0x023e, B:100:0x0265, B:103:0x029c, B:95:0x0259, B:97:0x025f, B:104:0x02a1, B:113:0x02c8, B:116:0x02f1, B:108:0x02bc, B:110:0x02c2, B:117:0x02f6, B:119:0x030c, B:120:0x0311, B:122:0x032f, B:124:0x033b, B:125:0x0348, B:127:0x0359, B:128:0x035e, B:130:0x036f, B:132:0x037b, B:134:0x03a8, B:135:0x03ac, B:137:0x03bd, B:138:0x03c1, B:140:0x03d2, B:141:0x03d6, B:143:0x03e7, B:147:0x0401, B:150:0x0407, B:152:0x0410, B:153:0x0454, B:155:0x046a, B:157:0x0470, B:158:0x0477, B:162:0x048d, B:164:0x0493, B:165:0x0498, B:168:0x04a0, B:170:0x04a6, B:173:0x04b0, B:175:0x04bb, B:177:0x04c4, B:181:0x04d9, B:183:0x04df, B:185:0x04e9, B:187:0x0518, B:189:0x0528, B:191:0x0530, B:193:0x053e, B:195:0x0544, B:196:0x0547, B:198:0x055b, B:199:0x0565, B:202:0x0571, B:204:0x0577, B:207:0x057d, B:209:0x0587, B:211:0x058f, B:213:0x05c4, B:214:0x05cb, B:215:0x05ce, B:217:0x05d4, B:220:0x05dc, B:222:0x05e2, B:37:0x010a, B:39:0x0110, B:41:0x0115, B:43:0x012b, B:105:0x02b0, B:92:0x024d), top: B:249:0x0068, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x056f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:207:0x057d A[Catch: Exception -> 0x009c, TryCatch #0 {Exception -> 0x009c, blocks: (B:10:0x0068, B:14:0x007d, B:229:0x0622, B:234:0x0632, B:245:0x066c, B:17:0x009f, B:19:0x00a7, B:21:0x00bc, B:23:0x00c6, B:25:0x00df, B:45:0x0131, B:48:0x013b, B:50:0x0143, B:52:0x017b, B:54:0x0195, B:58:0x01a1, B:144:0x03ea, B:81:0x01d9, B:83:0x01ea, B:85:0x01f6, B:87:0x0223, B:88:0x0228, B:90:0x0239, B:91:0x023e, B:100:0x0265, B:103:0x029c, B:95:0x0259, B:97:0x025f, B:104:0x02a1, B:113:0x02c8, B:116:0x02f1, B:108:0x02bc, B:110:0x02c2, B:117:0x02f6, B:119:0x030c, B:120:0x0311, B:122:0x032f, B:124:0x033b, B:125:0x0348, B:127:0x0359, B:128:0x035e, B:130:0x036f, B:132:0x037b, B:134:0x03a8, B:135:0x03ac, B:137:0x03bd, B:138:0x03c1, B:140:0x03d2, B:141:0x03d6, B:143:0x03e7, B:147:0x0401, B:150:0x0407, B:152:0x0410, B:153:0x0454, B:155:0x046a, B:157:0x0470, B:158:0x0477, B:162:0x048d, B:164:0x0493, B:165:0x0498, B:168:0x04a0, B:170:0x04a6, B:173:0x04b0, B:175:0x04bb, B:177:0x04c4, B:181:0x04d9, B:183:0x04df, B:185:0x04e9, B:187:0x0518, B:189:0x0528, B:191:0x0530, B:193:0x053e, B:195:0x0544, B:196:0x0547, B:198:0x055b, B:199:0x0565, B:202:0x0571, B:204:0x0577, B:207:0x057d, B:209:0x0587, B:211:0x058f, B:213:0x05c4, B:214:0x05cb, B:215:0x05ce, B:217:0x05d4, B:220:0x05dc, B:222:0x05e2, B:37:0x010a, B:39:0x0110, B:41:0x0115, B:43:0x012b, B:105:0x02b0, B:92:0x024d), top: B:249:0x0068, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x05d4 A[Catch: Exception -> 0x009c, TryCatch #0 {Exception -> 0x009c, blocks: (B:10:0x0068, B:14:0x007d, B:229:0x0622, B:234:0x0632, B:245:0x066c, B:17:0x009f, B:19:0x00a7, B:21:0x00bc, B:23:0x00c6, B:25:0x00df, B:45:0x0131, B:48:0x013b, B:50:0x0143, B:52:0x017b, B:54:0x0195, B:58:0x01a1, B:144:0x03ea, B:81:0x01d9, B:83:0x01ea, B:85:0x01f6, B:87:0x0223, B:88:0x0228, B:90:0x0239, B:91:0x023e, B:100:0x0265, B:103:0x029c, B:95:0x0259, B:97:0x025f, B:104:0x02a1, B:113:0x02c8, B:116:0x02f1, B:108:0x02bc, B:110:0x02c2, B:117:0x02f6, B:119:0x030c, B:120:0x0311, B:122:0x032f, B:124:0x033b, B:125:0x0348, B:127:0x0359, B:128:0x035e, B:130:0x036f, B:132:0x037b, B:134:0x03a8, B:135:0x03ac, B:137:0x03bd, B:138:0x03c1, B:140:0x03d2, B:141:0x03d6, B:143:0x03e7, B:147:0x0401, B:150:0x0407, B:152:0x0410, B:153:0x0454, B:155:0x046a, B:157:0x0470, B:158:0x0477, B:162:0x048d, B:164:0x0493, B:165:0x0498, B:168:0x04a0, B:170:0x04a6, B:173:0x04b0, B:175:0x04bb, B:177:0x04c4, B:181:0x04d9, B:183:0x04df, B:185:0x04e9, B:187:0x0518, B:189:0x0528, B:191:0x0530, B:193:0x053e, B:195:0x0544, B:196:0x0547, B:198:0x055b, B:199:0x0565, B:202:0x0571, B:204:0x0577, B:207:0x057d, B:209:0x0587, B:211:0x058f, B:213:0x05c4, B:214:0x05cb, B:215:0x05ce, B:217:0x05d4, B:220:0x05dc, B:222:0x05e2, B:37:0x010a, B:39:0x0110, B:41:0x0115, B:43:0x012b, B:105:0x02b0, B:92:0x024d), top: B:249:0x0068, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x05e2 A[Catch: Exception -> 0x009c, LOOP:4: B:221:0x05e0->B:222:0x05e2, LOOP_END, TryCatch #0 {Exception -> 0x009c, blocks: (B:10:0x0068, B:14:0x007d, B:229:0x0622, B:234:0x0632, B:245:0x066c, B:17:0x009f, B:19:0x00a7, B:21:0x00bc, B:23:0x00c6, B:25:0x00df, B:45:0x0131, B:48:0x013b, B:50:0x0143, B:52:0x017b, B:54:0x0195, B:58:0x01a1, B:144:0x03ea, B:81:0x01d9, B:83:0x01ea, B:85:0x01f6, B:87:0x0223, B:88:0x0228, B:90:0x0239, B:91:0x023e, B:100:0x0265, B:103:0x029c, B:95:0x0259, B:97:0x025f, B:104:0x02a1, B:113:0x02c8, B:116:0x02f1, B:108:0x02bc, B:110:0x02c2, B:117:0x02f6, B:119:0x030c, B:120:0x0311, B:122:0x032f, B:124:0x033b, B:125:0x0348, B:127:0x0359, B:128:0x035e, B:130:0x036f, B:132:0x037b, B:134:0x03a8, B:135:0x03ac, B:137:0x03bd, B:138:0x03c1, B:140:0x03d2, B:141:0x03d6, B:143:0x03e7, B:147:0x0401, B:150:0x0407, B:152:0x0410, B:153:0x0454, B:155:0x046a, B:157:0x0470, B:158:0x0477, B:162:0x048d, B:164:0x0493, B:165:0x0498, B:168:0x04a0, B:170:0x04a6, B:173:0x04b0, B:175:0x04bb, B:177:0x04c4, B:181:0x04d9, B:183:0x04df, B:185:0x04e9, B:187:0x0518, B:189:0x0528, B:191:0x0530, B:193:0x053e, B:195:0x0544, B:196:0x0547, B:198:0x055b, B:199:0x0565, B:202:0x0571, B:204:0x0577, B:207:0x057d, B:209:0x0587, B:211:0x058f, B:213:0x05c4, B:214:0x05cb, B:215:0x05ce, B:217:0x05d4, B:220:0x05dc, B:222:0x05e2, B:37:0x010a, B:39:0x0110, B:41:0x0115, B:43:0x012b, B:105:0x02b0, B:92:0x024d), top: B:249:0x0068, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0131 A[Catch: Exception -> 0x009c, TryCatch #0 {Exception -> 0x009c, blocks: (B:10:0x0068, B:14:0x007d, B:229:0x0622, B:234:0x0632, B:245:0x066c, B:17:0x009f, B:19:0x00a7, B:21:0x00bc, B:23:0x00c6, B:25:0x00df, B:45:0x0131, B:48:0x013b, B:50:0x0143, B:52:0x017b, B:54:0x0195, B:58:0x01a1, B:144:0x03ea, B:81:0x01d9, B:83:0x01ea, B:85:0x01f6, B:87:0x0223, B:88:0x0228, B:90:0x0239, B:91:0x023e, B:100:0x0265, B:103:0x029c, B:95:0x0259, B:97:0x025f, B:104:0x02a1, B:113:0x02c8, B:116:0x02f1, B:108:0x02bc, B:110:0x02c2, B:117:0x02f6, B:119:0x030c, B:120:0x0311, B:122:0x032f, B:124:0x033b, B:125:0x0348, B:127:0x0359, B:128:0x035e, B:130:0x036f, B:132:0x037b, B:134:0x03a8, B:135:0x03ac, B:137:0x03bd, B:138:0x03c1, B:140:0x03d2, B:141:0x03d6, B:143:0x03e7, B:147:0x0401, B:150:0x0407, B:152:0x0410, B:153:0x0454, B:155:0x046a, B:157:0x0470, B:158:0x0477, B:162:0x048d, B:164:0x0493, B:165:0x0498, B:168:0x04a0, B:170:0x04a6, B:173:0x04b0, B:175:0x04bb, B:177:0x04c4, B:181:0x04d9, B:183:0x04df, B:185:0x04e9, B:187:0x0518, B:189:0x0528, B:191:0x0530, B:193:0x053e, B:195:0x0544, B:196:0x0547, B:198:0x055b, B:199:0x0565, B:202:0x0571, B:204:0x0577, B:207:0x057d, B:209:0x0587, B:211:0x058f, B:213:0x05c4, B:214:0x05cb, B:215:0x05ce, B:217:0x05d4, B:220:0x05dc, B:222:0x05e2, B:37:0x010a, B:39:0x0110, B:41:0x0115, B:43:0x012b, B:105:0x02b0, B:92:0x024d), top: B:249:0x0068, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x013b A[Catch: Exception -> 0x009c, TryCatch #0 {Exception -> 0x009c, blocks: (B:10:0x0068, B:14:0x007d, B:229:0x0622, B:234:0x0632, B:245:0x066c, B:17:0x009f, B:19:0x00a7, B:21:0x00bc, B:23:0x00c6, B:25:0x00df, B:45:0x0131, B:48:0x013b, B:50:0x0143, B:52:0x017b, B:54:0x0195, B:58:0x01a1, B:144:0x03ea, B:81:0x01d9, B:83:0x01ea, B:85:0x01f6, B:87:0x0223, B:88:0x0228, B:90:0x0239, B:91:0x023e, B:100:0x0265, B:103:0x029c, B:95:0x0259, B:97:0x025f, B:104:0x02a1, B:113:0x02c8, B:116:0x02f1, B:108:0x02bc, B:110:0x02c2, B:117:0x02f6, B:119:0x030c, B:120:0x0311, B:122:0x032f, B:124:0x033b, B:125:0x0348, B:127:0x0359, B:128:0x035e, B:130:0x036f, B:132:0x037b, B:134:0x03a8, B:135:0x03ac, B:137:0x03bd, B:138:0x03c1, B:140:0x03d2, B:141:0x03d6, B:143:0x03e7, B:147:0x0401, B:150:0x0407, B:152:0x0410, B:153:0x0454, B:155:0x046a, B:157:0x0470, B:158:0x0477, B:162:0x048d, B:164:0x0493, B:165:0x0498, B:168:0x04a0, B:170:0x04a6, B:173:0x04b0, B:175:0x04bb, B:177:0x04c4, B:181:0x04d9, B:183:0x04df, B:185:0x04e9, B:187:0x0518, B:189:0x0528, B:191:0x0530, B:193:0x053e, B:195:0x0544, B:196:0x0547, B:198:0x055b, B:199:0x0565, B:202:0x0571, B:204:0x0577, B:207:0x057d, B:209:0x0587, B:211:0x058f, B:213:0x05c4, B:214:0x05cb, B:215:0x05ce, B:217:0x05d4, B:220:0x05dc, B:222:0x05e2, B:37:0x010a, B:39:0x0110, B:41:0x0115, B:43:0x012b, B:105:0x02b0, B:92:0x024d), top: B:249:0x0068, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01a1 A[Catch: Exception -> 0x009c, TRY_ENTER, TryCatch #0 {Exception -> 0x009c, blocks: (B:10:0x0068, B:14:0x007d, B:229:0x0622, B:234:0x0632, B:245:0x066c, B:17:0x009f, B:19:0x00a7, B:21:0x00bc, B:23:0x00c6, B:25:0x00df, B:45:0x0131, B:48:0x013b, B:50:0x0143, B:52:0x017b, B:54:0x0195, B:58:0x01a1, B:144:0x03ea, B:81:0x01d9, B:83:0x01ea, B:85:0x01f6, B:87:0x0223, B:88:0x0228, B:90:0x0239, B:91:0x023e, B:100:0x0265, B:103:0x029c, B:95:0x0259, B:97:0x025f, B:104:0x02a1, B:113:0x02c8, B:116:0x02f1, B:108:0x02bc, B:110:0x02c2, B:117:0x02f6, B:119:0x030c, B:120:0x0311, B:122:0x032f, B:124:0x033b, B:125:0x0348, B:127:0x0359, B:128:0x035e, B:130:0x036f, B:132:0x037b, B:134:0x03a8, B:135:0x03ac, B:137:0x03bd, B:138:0x03c1, B:140:0x03d2, B:141:0x03d6, B:143:0x03e7, B:147:0x0401, B:150:0x0407, B:152:0x0410, B:153:0x0454, B:155:0x046a, B:157:0x0470, B:158:0x0477, B:162:0x048d, B:164:0x0493, B:165:0x0498, B:168:0x04a0, B:170:0x04a6, B:173:0x04b0, B:175:0x04bb, B:177:0x04c4, B:181:0x04d9, B:183:0x04df, B:185:0x04e9, B:187:0x0518, B:189:0x0528, B:191:0x0530, B:193:0x053e, B:195:0x0544, B:196:0x0547, B:198:0x055b, B:199:0x0565, B:202:0x0571, B:204:0x0577, B:207:0x057d, B:209:0x0587, B:211:0x058f, B:213:0x05c4, B:214:0x05cb, B:215:0x05ce, B:217:0x05d4, B:220:0x05dc, B:222:0x05e2, B:37:0x010a, B:39:0x0110, B:41:0x0115, B:43:0x012b, B:105:0x02b0, B:92:0x024d), top: B:249:0x0068, inners: #1, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public DXWidgetNode createWidgetTree(DXCodeReader dXCodeReader, DXRuntimeContext dXRuntimeContext, Context context) {
        DXOriginTreeProperty dXOriginTreeProperty;
        DXWidgetNode dXWidgetNodeBuild;
        boolean z;
        DXError.DXErrorInfo dXErrorInfo;
        byte b;
        int i;
        DXWidgetNode dXWidgetNode;
        byte b2;
        int i2;
        DXOriginTreeProperty dXOriginTreeProperty2;
        byte b3;
        int i3;
        short s;
        int i4;
        DXWidgetNode dXWidgetNode2;
        long j;
        DXOriginTreeProperty dXOriginTreeProperty3;
        DXWidgetNode dXWidgetNode3;
        long j2;
        byte b4;
        DXError.DXErrorInfo dXErrorInfo2;
        DXOriginTreeProperty dXOriginTreeProperty4;
        boolean z2;
        int i5;
        JSONArray array;
        JSONObject object;
        DXWidgetNode dXWidgetNode4;
        DXRuntimeContext dXRuntimeContext2 = dXRuntimeContext;
        DXWidgetNode dXWidgetNode5 = null;
        if (dXCodeReader == null) {
            DXRemoteLog.remoteLoge(" createWidgetTree null == codeReader");
            dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_CREATE_WT_CREATE_NODE_WIDGET_ERROR_70041, " null == codeReader"));
            return null;
        }
        if (needBindOriginProperty()) {
            DXOriginTreeProperty dXOriginTreeProperty5 = new DXOriginTreeProperty();
            dXOriginTreeProperty5.setConstantContent(this.nanoEventLoader.getConstantSectionLoader().getConstantContent());
            dXOriginTreeProperty5.setFuncModels(this.nanoEventLoader.getDxFuncSectionLoader().getFuncModels());
            dXOriginTreeProperty5.setExprGroupArray(this.nanoEventLoader.getDxExprSectionLoader().getExprGroupArray());
            dXOriginTreeProperty5.setFunNameToIndexMap(this.nanoEventLoader.getFuncIndexToNameSectionLoader().getFunNameToIndexMap());
            dXOriginTreeProperty = dXOriginTreeProperty5;
        } else {
            dXOriginTreeProperty = null;
        }
        try {
            this.nodeStack.clear();
            this.autoId = 1000;
            byte b5 = dXCodeReader.readByte();
            char c = 0;
            DXWidgetNode dXWidgetNode6 = null;
            char c2 = 0;
            while (true) {
                if (b5 == 0) {
                    long j3 = dXCodeReader.readLong();
                    if (dXRuntimeContext.getWidgetNodeMap() == null) {
                        dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_CREATE_WT_CREATE_NODE_WIDGET_ERROR_70042, " runtimeContext.getWidgetNodeMap() == null"));
                        DXRemoteLog.remoteLoge(" createWidgetTree runtimeContext.getWidgetNodeMap()");
                        return dXWidgetNode5;
                    }
                    IDXBuilderWidgetNode iDXBuilderWidgetNode = dXRuntimeContext.getWidgetNodeMap().get(j3);
                    if (iDXBuilderWidgetNode != null) {
                        try {
                            dXWidgetNodeBuild = iDXBuilderWidgetNode.build(context);
                        } catch (Exception e) {
                            e = e;
                            dXWidgetNodeBuild = dXWidgetNode5;
                        }
                        try {
                            int i6 = this.autoId;
                            this.autoId = i6 + 1;
                            dXWidgetNodeBuild.setAutoId(i6);
                            dXWidgetNodeBuild.setDXRuntimeContext(dXRuntimeContext2);
                            dXWidgetNodeBuild.initOriginInfo(dXWidgetNodeBuild);
                            if (dXOriginTreeProperty != null) {
                                dXWidgetNodeBuild.setDxOriginTreeProperty(dXOriginTreeProperty);
                            }
                            z = true;
                        } catch (Exception e2) {
                            e = e2;
                            if (DinamicXEngine.isDebug()) {
                                e.printStackTrace();
                            }
                            z = false;
                        }
                        if (dXWidgetNode6 != null) {
                            this.nodeStack.push(dXWidgetNode6);
                        }
                        if (!z) {
                            dXErrorInfo = null;
                        } else {
                            if (this.nodeStack.size() == 0) {
                                DXError.DXErrorInfo dXErrorInfo3 = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_CREATE_WT_CREATE_ROOT_ERROR, "创建原型树root节点失败 !getNodeResult nodeStack.size() nodeId" + j3);
                                DXRemoteLog.remoteLoge("70016 创建原型树root节点失败 !getNodeResult nodeStack.size() nodeId" + j3);
                                dXRuntimeContext.getDxError().dxErrorInfoList.add(dXErrorInfo3);
                                return dXWidgetNode5;
                            }
                            dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_CREATE_WT_CREATE_NODE_ERROR, "创建节点失败 !getNodeResult nodeId" + j3);
                        }
                        b = dXCodeReader.readByte();
                        i = 0;
                        while (i < b) {
                            short s2 = dXCodeReader.readShort();
                            char c3 = c2;
                            if (s2 == 1) {
                                dXErrorInfo2 = dXErrorInfo;
                                dXOriginTreeProperty4 = dXOriginTreeProperty;
                                z2 = z;
                                i5 = i;
                                long j4 = dXCodeReader.readLong();
                                int i7 = dXCodeReader.readInt();
                                if (dXWidgetNodeBuild != null) {
                                    dXWidgetNodeBuild.setIntAttribute(j4, i7);
                                }
                            } else if (s2 == 2) {
                                dXErrorInfo2 = dXErrorInfo;
                                dXOriginTreeProperty4 = dXOriginTreeProperty;
                                z2 = z;
                                i5 = i;
                                long j5 = dXCodeReader.readLong();
                                long j6 = dXCodeReader.readLong();
                                if (dXWidgetNodeBuild != null) {
                                    dXWidgetNodeBuild.setLongAttribute(j5, j6);
                                }
                            } else if (s2 == 4) {
                                dXErrorInfo2 = dXErrorInfo;
                                dXOriginTreeProperty4 = dXOriginTreeProperty;
                                z2 = z;
                                i5 = i;
                                long j7 = dXCodeReader.readLong();
                                double d = dXCodeReader.readDouble();
                                if (dXWidgetNodeBuild != null) {
                                    dXWidgetNodeBuild.setDoubleAttribute(j7, d);
                                }
                            } else if (s2 == 8) {
                                dXErrorInfo2 = dXErrorInfo;
                                dXOriginTreeProperty4 = dXOriginTreeProperty;
                                z2 = z;
                                i5 = i;
                                long j8 = dXCodeReader.readLong();
                                long j9 = dXCodeReader.readLong();
                                if (dXWidgetNodeBuild != null) {
                                    String string = this.varStringLoader.getString(j9);
                                    if (TextUtils.isEmpty(string)) {
                                        dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_CREATE_WT_CREATE_NODE_STRING_ERROR, "nodeId" + j3 + " value " + j9));
                                        DXRemoteLog.remoteLoge(" DXBinaryLoader createWidgetTree error 70018");
                                        return null;
                                    }
                                    dXWidgetNodeBuild.setStringAttribute(j8, string);
                                } else {
                                    continue;
                                }
                            } else if (s2 == 16) {
                                dXErrorInfo2 = dXErrorInfo;
                                dXOriginTreeProperty4 = dXOriginTreeProperty;
                                z2 = z;
                                i5 = i;
                                long j10 = dXCodeReader.readLong();
                                int i8 = dXCodeReader.readInt();
                                if (dXWidgetNodeBuild != null) {
                                    dXWidgetNodeBuild.setIntAttribute(j10, i8);
                                }
                            } else if (s2 == 32) {
                                dXErrorInfo2 = dXErrorInfo;
                                dXOriginTreeProperty4 = dXOriginTreeProperty;
                                z2 = z;
                                i5 = i;
                                long j11 = dXCodeReader.readLong();
                                double d2 = dXCodeReader.readDouble();
                                int iAp2px = DXScreenTool.ap2px(dXRuntimeContext.getEngine(), dXRuntimeContext.getContext(), (float) d2);
                                if (dXWidgetNodeBuild != null) {
                                    dXWidgetNodeBuild.setIntAttribute(j11, iAp2px);
                                    dXWidgetNodeBuild.initScreenAttrNodeArray(b);
                                    if (dXWidgetNodeBuild.getScreenAttrNodeArray() != null) {
                                        dXWidgetNodeBuild.getScreenAttrNodeArray().put(j11, Double.valueOf(d2));
                                    }
                                }
                            } else if (s2 == 64) {
                                dXErrorInfo2 = dXErrorInfo;
                                dXOriginTreeProperty4 = dXOriginTreeProperty;
                                z2 = z;
                                i5 = i;
                                long j12 = dXCodeReader.readLong();
                                int iDip2px = DXScreenTool.dip2px(context, (float) dXCodeReader.readDouble());
                                if (dXWidgetNodeBuild != null) {
                                    dXWidgetNodeBuild.setIntAttribute(j12, iDip2px);
                                }
                            } else if (s2 == 128) {
                                dXErrorInfo2 = dXErrorInfo;
                                dXOriginTreeProperty4 = dXOriginTreeProperty;
                                z2 = z;
                                i5 = i;
                                long j13 = dXCodeReader.readLong();
                                try {
                                    array = JSON.parseArray(this.varStringLoader.getString(dXCodeReader.readLong()));
                                } catch (Exception e3) {
                                    if (DinamicXEngine.isDebug()) {
                                        e3.printStackTrace();
                                    }
                                    array = null;
                                }
                                if (array == null) {
                                    dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_CREATE_WT_CREATE_NODE_LIST_ERROR, "nodeId" + j3));
                                    DXRemoteLog.remoteLoge(" DXBinaryLoader createWidgetTree error 70019");
                                    return null;
                                }
                                if (dXWidgetNodeBuild != null) {
                                    dXWidgetNodeBuild.setListAttribute(j13, array);
                                }
                            } else if (s2 == 256) {
                                dXErrorInfo2 = dXErrorInfo;
                                dXOriginTreeProperty4 = dXOriginTreeProperty;
                                z2 = z;
                                i5 = i;
                                long j14 = dXCodeReader.readLong();
                                long j15 = dXCodeReader.readLong();
                                try {
                                    object = JSON.parseObject(this.varStringLoader.getString(j15));
                                } catch (Exception e4) {
                                    if (DinamicXEngine.isDebug()) {
                                        e4.printStackTrace();
                                    }
                                    object = null;
                                }
                                if (object == null) {
                                    dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", 70020, "nodeId" + j3 + " key " + j14 + " value " + j15));
                                    DXRemoteLog.remoteLoge(" DXBinaryLoader createWidgetTree error 70020");
                                    return null;
                                }
                                if (dXWidgetNodeBuild != null) {
                                    dXWidgetNodeBuild.setMapAttribute(j14, object);
                                }
                            } else if (s2 == 512) {
                                dXErrorInfo2 = dXErrorInfo;
                                dXOriginTreeProperty4 = dXOriginTreeProperty;
                                z2 = z;
                                i5 = i;
                                long j16 = dXCodeReader.readLong();
                                int i9 = dXCodeReader.readInt();
                                if (dXWidgetNodeBuild != null) {
                                    dXWidgetNodeBuild.setIntAttribute(j16, i9);
                                }
                            } else if (s2 != 2048) {
                                dXErrorInfo2 = dXErrorInfo;
                                dXOriginTreeProperty4 = dXOriginTreeProperty;
                                z2 = z;
                                i5 = i;
                            } else {
                                dXErrorInfo2 = dXErrorInfo;
                                dXOriginTreeProperty4 = dXOriginTreeProperty;
                                long j17 = dXCodeReader.readLong();
                                z2 = z;
                                i5 = i;
                                long j18 = dXCodeReader.readLong();
                                if (dXWidgetNodeBuild != null) {
                                    String string2 = this.bigStringLoader.getString(j18);
                                    if (TextUtils.isEmpty(string2)) {
                                        dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_CREATE_WT_CREATE_NODE_WIDGET_ERROR_70043, "nodeId" + j3 + " value " + j18));
                                        DXRemoteLog.remoteLoge(" DXBinaryLoader createWidgetTree error 70043");
                                        return null;
                                    }
                                    dXWidgetNodeBuild.setStringAttribute(j17, string2);
                                } else {
                                    continue;
                                }
                            }
                            i = i5 + 1;
                            dXOriginTreeProperty = dXOriginTreeProperty4;
                            c2 = c3;
                            dXErrorInfo = dXErrorInfo2;
                            z = z2;
                        }
                        DXError.DXErrorInfo dXErrorInfo4 = dXErrorInfo;
                        char c4 = c2;
                        DXOriginTreeProperty dXOriginTreeProperty6 = dXOriginTreeProperty;
                        if (!z) {
                            if ((dXWidgetNodeBuild instanceof DXUnKnownNode) && ((DXUnKnownNode) dXWidgetNodeBuild).isDowngradeUnknownLayout()) {
                                DXRemoteLog.remoteLoge("70045 创建节点失败 通过DXUnknownNNode进行补偿 downgradeUnknownLayout true  !getNodeResult 创建原型树找不到注册的widgetNode nodeId" + j3);
                                DXError.DXErrorInfo dXErrorInfo5 = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_CREATE_WT_CREATE_NODE_ERROR, "0045 创建节点失败 通过DXUnknownNNode进行补偿 downgradeUnknownLayout true  !getNodeResult 创建原型树找不到注册的widgetNode nodeId" + j3);
                                HashMap map = new HashMap();
                                dXErrorInfo5.extraParams = map;
                                map.put("downgradeUnknownLayout", "true");
                                dXRuntimeContext.getDxError().dxErrorInfoList.add(dXErrorInfo5);
                                dXWidgetNode = dXWidgetNodeBuild;
                                if (dXWidgetNodeBuild != null) {
                                }
                                b2 = dXCodeReader.readByte();
                                if (b2 > 0) {
                                }
                                i2 = 0;
                                while (i2 < b2) {
                                }
                                DXWidgetNode dXWidgetNode7 = dXWidgetNode;
                                dXOriginTreeProperty2 = dXOriginTreeProperty6;
                                b3 = dXCodeReader.readByte();
                                if (b3 > 0) {
                                }
                                while (i3 < b3) {
                                }
                                if (this.minorVersion >= 12) {
                                }
                                c2 = c4;
                                dXWidgetNode6 = dXWidgetNode7;
                            } else {
                                DXRemoteLog.remoteLoge("70017 创建节点失败 downgradeUnknownLayout false  !getNodeResult 创建原型树找不到注册的widgetNode nodeId" + j3);
                                if (dXErrorInfo4 != null) {
                                    if (dXErrorInfo4.extraParams == null) {
                                        dXErrorInfo4.extraParams = new HashMap();
                                    }
                                    dXErrorInfo4.extraParams.put("downgradeUnknownLayout", "false");
                                    dXRuntimeContext.getDxError().dxErrorInfoList.add(dXErrorInfo4);
                                }
                                dXWidgetNode = null;
                                dXWidgetNodeBuild = null;
                                if (dXWidgetNodeBuild != null) {
                                    dXWidgetNodeBuild.setStatFlag(2097152);
                                }
                                b2 = dXCodeReader.readByte();
                                if (b2 > 0) {
                                    dXWidgetNodeBuild.newDataParsersExprNode(b2);
                                    dXWidgetNodeBuild.setStatFlag(1);
                                }
                                i2 = 0;
                                while (i2 < b2) {
                                }
                                DXWidgetNode dXWidgetNode72 = dXWidgetNode;
                                dXOriginTreeProperty2 = dXOriginTreeProperty6;
                                b3 = dXCodeReader.readByte();
                                if (b3 > 0) {
                                    dXWidgetNodeBuild.newEventHandlersExprNode(b3);
                                }
                                while (i3 < b3) {
                                }
                                if (this.minorVersion >= 12) {
                                    dXWidgetNodeBuild.newVariableInfo();
                                    while (i4 < s) {
                                    }
                                }
                                c2 = c4;
                                dXWidgetNode6 = dXWidgetNode72;
                            }
                        } else {
                            dXWidgetNode = dXWidgetNodeBuild;
                            if (dXWidgetNodeBuild != null && dXWidgetNodeBuild.getScreenAttrNodeArray() != null) {
                                dXWidgetNodeBuild.setStatFlag(2097152);
                            }
                            b2 = dXCodeReader.readByte();
                            if (b2 > 0 && dXWidgetNodeBuild != null && dXWidgetNodeBuild.getDataParsersExprNode() == null) {
                                dXWidgetNodeBuild.newDataParsersExprNode(b2);
                                dXWidgetNodeBuild.setStatFlag(1);
                            }
                            i2 = 0;
                            while (i2 < b2) {
                                short s3 = dXCodeReader.readShort();
                                if (this.minorVersion >= 1) {
                                    j = dXCodeReader.readLong();
                                    dXWidgetNode2 = dXWidgetNode;
                                } else {
                                    dXWidgetNode2 = dXWidgetNode;
                                    j = 0;
                                }
                                long j19 = dXCodeReader.readLong();
                                if (j == 0) {
                                    j2 = j19;
                                    dXOriginTreeProperty3 = dXOriginTreeProperty6;
                                    dXWidgetNode3 = dXWidgetNode2;
                                } else {
                                    dXOriginTreeProperty3 = dXOriginTreeProperty6;
                                    dXWidgetNode3 = dXWidgetNode2;
                                    j2 = j;
                                }
                                long j20 = dXCodeReader.readLong();
                                if (dXWidgetNodeBuild != null) {
                                    b4 = b2;
                                    DXExprNode dXExprNode = this.exprCodeLoader.get(j20);
                                    if (dXExprNode == null) {
                                        dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", 70022, "nodeId" + j3 + " 创建原型树expr失败 value" + j20));
                                        DXRemoteLog.remoteLoge(" DXBinaryLoader createWidgetTree error 70022");
                                        return null;
                                    }
                                    dXExprNode.setDataType(s3);
                                    dXWidgetNodeBuild.getDataParsersExprNode().put(j19, dXExprNode);
                                    if ((s3 & 512) == 512 && this.enumLoader.getEnumMap() != null) {
                                        long j21 = j2;
                                        if (this.enumLoader.getEnumMap().get(j21) != null) {
                                            if (dXWidgetNodeBuild.getEnumMap() == null) {
                                                dXWidgetNodeBuild.newEnumMap();
                                            }
                                            dXWidgetNodeBuild.getEnumMap().put(j19, this.enumLoader.getEnumMap().get(j21));
                                        }
                                    }
                                } else {
                                    b4 = b2;
                                }
                                i2++;
                                dXOriginTreeProperty6 = dXOriginTreeProperty3;
                                dXWidgetNode = dXWidgetNode3;
                                b2 = b4;
                            }
                            DXWidgetNode dXWidgetNode722 = dXWidgetNode;
                            dXOriginTreeProperty2 = dXOriginTreeProperty6;
                            b3 = dXCodeReader.readByte();
                            if (b3 > 0 && dXWidgetNodeBuild != null && dXWidgetNodeBuild.getEventHandlersExprNode() == null) {
                                dXWidgetNodeBuild.newEventHandlersExprNode(b3);
                            }
                            for (i3 = 0; i3 < b3; i3++) {
                                long j22 = dXCodeReader.readLong();
                                long j23 = dXCodeReader.readLong();
                                if (dXWidgetNodeBuild != null) {
                                    DXExprNode dXExprNode2 = this.exprCodeLoader.get(j23);
                                    if (dXExprNode2 == null) {
                                        dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", 70023, "nodeId" + j3 + " 创建原型树event失败  key " + j22 + " value " + j23));
                                        DXRemoteLog.remoteLoge(" DXBinaryLoader createWidgetTree error 70023");
                                        return null;
                                    }
                                    dXWidgetNodeBuild.getEventHandlersExprNode().put(j22, dXExprNode2);
                                }
                            }
                            if (this.minorVersion >= 12 && (s = dXCodeReader.readShort()) > 0 && dXWidgetNodeBuild != null) {
                                dXWidgetNodeBuild.newVariableInfo();
                                for (i4 = 0; i4 < s; i4++) {
                                    dXWidgetNodeBuild.getDxv3VariableInfo().setVariableType(dXCodeReader.readByte());
                                    dXWidgetNodeBuild.getDxv3VariableInfo().putVariableMap(this.varStringLoader.getString(dXCodeReader.readLong()), this.exprCodeLoader.get(dXCodeReader.readLong()));
                                    dXWidgetNodeBuild.getDxv3VariableInfo().setScope(dXCodeReader.readByte());
                                }
                            }
                            c2 = c4;
                            dXWidgetNode6 = dXWidgetNode722;
                        }
                    } else {
                        dXWidgetNodeBuild = new DXUnKnownNode();
                        int i10 = this.autoId;
                        this.autoId = i10 + 1;
                        dXWidgetNodeBuild.setAutoId(i10);
                        dXWidgetNodeBuild.setDXRuntimeContext(dXRuntimeContext2);
                        dXWidgetNodeBuild.initOriginInfo(dXWidgetNodeBuild);
                        if (dXOriginTreeProperty != null) {
                            dXWidgetNodeBuild.setDxOriginTreeProperty(dXOriginTreeProperty);
                        }
                    }
                    z = false;
                    if (dXWidgetNode6 != null) {
                    }
                    if (!z) {
                    }
                    b = dXCodeReader.readByte();
                    i = 0;
                    while (i < b) {
                    }
                    DXError.DXErrorInfo dXErrorInfo42 = dXErrorInfo;
                    char c42 = c2;
                    DXOriginTreeProperty dXOriginTreeProperty62 = dXOriginTreeProperty;
                    if (!z) {
                    }
                } else if (b5 == 1) {
                    if (this.nodeStack.size() > 0) {
                        DXWidgetNode dXWidgetNodePop = this.nodeStack.pop();
                        dXWidgetNodePop.addChild(dXWidgetNode6);
                        dXWidgetNode6 = dXWidgetNodePop;
                        dXOriginTreeProperty2 = dXOriginTreeProperty;
                    } else {
                        dXOriginTreeProperty2 = dXOriginTreeProperty;
                        c2 = 1;
                    }
                } else {
                    String[] strArr = new String[1];
                    strArr[c] = "invalidate tag type:" + ((int) b5);
                    DXLog.m78477e(TAG, strArr);
                    dXOriginTreeProperty2 = dXOriginTreeProperty;
                    c2 = 2;
                }
                if (c2 == 0) {
                    DXOriginTreeProperty dXOriginTreeProperty7 = dXOriginTreeProperty2;
                    b5 = dXCodeReader.readByte();
                    dXOriginTreeProperty = dXOriginTreeProperty7;
                    dXWidgetNode5 = null;
                    c = 0;
                    dXRuntimeContext2 = dXRuntimeContext;
                } else {
                    DXWidgetNode dXWidgetNode8 = 1 == c2 ? dXWidgetNode6 : null;
                    if (dXCodeReader.getPos() == this.uiCodeLoader.getEndPos() && c2 != 2) {
                        dXWidgetNode4 = dXWidgetNode8;
                    } else {
                        dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_CREATE_WT_READ_ERROR));
                        DXRemoteLog.remoteLoge(" DXBinaryLoader createWidgetTree error 70015");
                        dXWidgetNode4 = null;
                    }
                    if (dXWidgetNode4 != null && dXWidgetNode4.getDXRuntimeContext() != null) {
                        dXWidgetNode4.getDXRuntimeContext().setWidgetNode(dXWidgetNode4);
                        dXWidgetNode4.setLastAutoId(this.autoId);
                        dXWidgetNode4.initOriginInfo(dXWidgetNode4);
                        if (dXOriginTreeProperty2 != null) {
                            dXWidgetNode4.setDxOriginTreeProperty(dXOriginTreeProperty2);
                        }
                    }
                    return dXWidgetNode4;
                }
            }
        } catch (Exception e5) {
            DXExceptionUtil.printStack(e5);
            dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", 70021, DXExceptionUtil.getStackTrace(e5)));
            DXRemoteLog.remoteLoge(" DXBinaryLoader createWidgetTree error 70021");
            return null;
        }
    }

    private boolean needBindOriginProperty() {
        return (this.nanoEventLoader.getConstantSectionLoader().getConstantContent() == null && this.nanoEventLoader.getDxFuncSectionLoader().getFuncModels() == null && this.nanoEventLoader.getDxExprSectionLoader().getExprGroupArray() == null && this.nanoEventLoader.getFuncIndexToNameSectionLoader().getFunNameToIndexMap() == null) ? false : true;
    }

    private DXEventChains createEventChain(DXCodeReader dXCodeReader, DXRuntimeContext dXRuntimeContext, Context context) {
        if (dXCodeReader == null) {
            dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_PIPELINE_STAGE_LOAD_EVENT_CHIAN_BINARY, DXError.DXERROR_PIPELINE_BINARY_CREATE_EVENTCHIAN_READER_EMPTY));
            return null;
        }
        try {
            return this.eventChainLoader.createEventChain(dXCodeReader, dXRuntimeContext);
        } catch (Exception e) {
            if (DinamicXEngine.isDebug()) {
                e.printStackTrace();
            }
            dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_PIPELINE_STAGE_LOAD_EVENT_CHIAN_BINARY, DXError.DXERROR_PIPELINE_CREATE_EVENT_CHAIN_ERROR, DXExceptionUtil.getStackTrace(e)));
            return null;
        }
    }

    public DXEnumLoader getEnumLoader() {
        return this.enumLoader;
    }

    public DXExprCodeLoader getExprCodeLoader() {
        return this.exprCodeLoader;
    }

    public DXStringLoader getStringLoader() {
        return this.stringLoader;
    }

    public DXStringLoader getVarStringLoader() {
        return this.varStringLoader;
    }

    @Override // com.taobao.android.dxv4common.v4protocol.IDXV4BaseProtocol
    public IDXBinaryLoader<IDXBinaryLoader> create() {
        return new DXBinaryLoader();
    }
}
