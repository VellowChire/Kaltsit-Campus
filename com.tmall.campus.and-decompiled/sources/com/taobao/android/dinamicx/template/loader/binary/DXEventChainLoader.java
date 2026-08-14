package com.taobao.android.dinamicx.template.loader.binary;

import android.util.Log;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.eventchain.DXAtomicEventNode;
import com.taobao.android.dinamicx.eventchain.DXEventChain;
import com.taobao.android.dinamicx.eventchain.DXEventChains;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.expression.DXBranchBlockNode;
import com.taobao.android.dinamicx.expression.DXConstNode;
import com.taobao.android.dinamicx.expression.DXEventNode;
import com.taobao.android.dinamicx.expression.DXExprNode;
import com.taobao.android.dinamicx.expression.DXMethodNode;
import com.taobao.android.dinamicx.expression.DXScriptNode;
import com.taobao.android.dinamicx.expression.DXSerialBlockNode;
import com.taobao.android.dinamicx.expression.DXVarNode;
import com.taobao.android.dinamicx.log.DXRemoteLog;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

/* JADX INFO: loaded from: classes6.dex */
public class DXEventChainLoader {
    private static final int EVENT_CHAIN_END_TAG = 1;
    private static final int EVENT_CHAIN_START_TAG = 0;
    private static final int EVENT_END_TAG = 3;
    private static final int EVENT_START_TAG = 2;
    private static final String TAG = "EventChainLoader_TMTEST";
    private int endPos;
    private DXECExperLoader exprCodeLoader;
    private DXExtensionLoader extensionLoader;
    private int minorVersion;
    private DXStringLoader stringLoader;
    private DXEventChains dxEventChains = null;
    private int eventChainCodeStartPos = 0;
    private int eventChainCodeLength = 0;
    private int eventChainStringStartPos = 0;
    private int eventChainStringLength = 0;
    private int eventChainExprStartPos = 0;
    private int eventChainExprLength = 0;

    public DXEventChainLoader(DXExtensionLoader dXExtensionLoader) {
        DXStringLoader dXStringLoader = new DXStringLoader();
        this.stringLoader = dXStringLoader;
        this.exprCodeLoader = new DXECExperLoader(dXStringLoader);
        this.extensionLoader = dXExtensionLoader;
    }

    public DXEventChains getDxEventChains() {
        return this.dxEventChains;
    }

    public DXStringLoader getStringLoader() {
        return this.stringLoader;
    }

    public void setStringLoader(DXStringLoader dXStringLoader) {
        this.stringLoader = dXStringLoader;
    }

    public DXECExperLoader getExprCodeLoader() {
        return this.exprCodeLoader;
    }

    public int getEventChainCodeStartPos() {
        return this.eventChainCodeStartPos;
    }

    public void setEventChainCodeStartPos(int i) {
        this.eventChainCodeStartPos = i;
    }

    public int getEventChainCodeLength() {
        return this.eventChainCodeLength;
    }

    public void setEventChainCodeLength(int i) {
        this.eventChainCodeLength = i;
    }

    public int getEventChainStringStartPos() {
        return this.eventChainStringStartPos;
    }

    public void setEventChainStringStartPos(int i) {
        this.eventChainStringStartPos = i;
    }

    public int getEventChainStringLength() {
        return this.eventChainStringLength;
    }

    public void setEventChainStringLength(int i) {
        this.eventChainStringLength = i;
    }

    public int getEventChainExprStartPos() {
        return this.eventChainExprStartPos;
    }

    public void setEventChainExprStartPos(int i) {
        this.eventChainExprStartPos = i;
    }

    public int getEventChainExprLength() {
        return this.eventChainExprLength;
    }

    public void setEventChainExprLength(int i) {
        this.eventChainExprLength = i;
    }

    public int getEndPos() {
        return this.endPos;
    }

    public void setEndPos(int i) {
        this.endPos = i;
    }

    public boolean loadFromBuffer(DXCodeReader dXCodeReader, DXRuntimeContext dXRuntimeContext) {
        long jNanoTime = System.nanoTime();
        if (dXCodeReader == null || !dXCodeReader.seek(this.eventChainCodeStartPos)) {
            return false;
        }
        if (!dXCodeReader.seekBy(this.eventChainCodeLength)) {
            Log.e(TAG, "event chain seekBy error:" + this.eventChainCodeLength);
            return false;
        }
        this.endPos = dXCodeReader.getPos();
        if (dXCodeReader.getPos() == this.eventChainStringStartPos) {
            if (!this.stringLoader.loadFromBuffer(this.eventChainStringLength, dXCodeReader, dXRuntimeContext)) {
                DXRemoteLog.remoteLoge("event chain string loadFromBuffer error!");
            }
        } else {
            dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_PIPELINE_STAGE_LOAD_EVENT_CHIAN_BINARY, DXError.f71224x80256c0a, "event chain string pos error:" + this.eventChainStringStartPos + "  read pos:" + dXCodeReader.getPos()));
        }
        if (dXCodeReader.getPos() == this.eventChainExprStartPos) {
            if (!this.exprCodeLoader.loadFromBuffer(this.eventChainExprLength, dXCodeReader, dXRuntimeContext)) {
                DXRemoteLog.remoteLoge("event chain expr loadFromBuffer error!");
            }
        } else {
            dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_PIPELINE_STAGE_LOAD_EVENT_CHIAN_BINARY, DXError.f71222x8b3c6d6e, "event chain expr pos error:" + this.eventChainExprStartPos + "  read pos:" + dXCodeReader.getPos()));
        }
        Log.e("TIME:", "eventchain_loadFromBuffer** " + (System.nanoTime() - jNanoTime));
        return true;
    }

    public DXEventChains createEventChain(DXCodeReader dXCodeReader, DXRuntimeContext dXRuntimeContext) {
        DXEventChain dXEventChainLoadEventChain;
        long jNanoTime = System.nanoTime();
        if (this.eventChainCodeLength == 0 || dXCodeReader == null || !dXCodeReader.seek(this.eventChainCodeStartPos)) {
            return null;
        }
        byte b = dXCodeReader.readByte();
        if (b < 0) {
            dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_PIPELINE_STAGE_LOAD_EVENT_CHIAN_BINARY, DXError.DXERROR_PIPELINE_BINARY_FILE_EVENT_CHAIN_LOADER_COUNT_ERROR));
            return null;
        }
        this.dxEventChains = new DXEventChains();
        for (int i = 0; i < b; i++) {
            if (dXCodeReader.readByte() != 0 || (dXEventChainLoadEventChain = loadEventChain(dXCodeReader.readInt(), dXCodeReader, dXRuntimeContext)) == null) {
                return null;
            }
            this.dxEventChains.putEventChain(dXEventChainLoadEventChain.getName(), dXEventChainLoadEventChain);
            if (dXCodeReader.readByte() != 1) {
                return null;
            }
        }
        this.dxEventChains.putALLCodeMap(this.exprCodeLoader.mCodeMap);
        Log.e("TIME:", "eventchain_createEventChain** " + (System.nanoTime() - jNanoTime));
        return this.dxEventChains;
    }

    private DXEventChain loadEventChain(int i, DXCodeReader dXCodeReader, DXRuntimeContext dXRuntimeContext) {
        try {
            short s = dXCodeReader.readShort();
            String str = new String(dXCodeReader.getCode(), dXCodeReader.getPos(), (int) s);
            dXCodeReader.seekBy(s);
            short s2 = dXCodeReader.readShort();
            DXEventChain dXEventChain = new DXEventChain(str, s2);
            for (int i2 = 0; i2 < s2; i2++) {
                dXCodeReader.readByte();
                DXAtomicEventNode dXAtomicEventNodeLoadAtomicEvent = loadAtomicEvent(dXCodeReader.readShort(), str, dXCodeReader, dXRuntimeContext);
                if (dXAtomicEventNodeLoadAtomicEvent == null) {
                    dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_PIPELINE_STAGE_LOAD_EVENT_CHIAN_BINARY, DXError.DXERROR_PIPELINE_BINARY_FILE_EVENT_CHAIN_LOADER_ATOMICEVENT, "eventChainName" + str));
                    return null;
                }
                dXEventChain.addAtomicEventNode(dXAtomicEventNodeLoadAtomicEvent.getName(), dXAtomicEventNodeLoadAtomicEvent);
                dXCodeReader.readByte();
            }
            return dXEventChain;
        } catch (Exception e) {
            if (DinamicXEngine.isDebug()) {
                e.printStackTrace();
            }
            dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_PIPELINE_STAGE_LOAD_EVENT_CHIAN_BINARY, DXError.DXERROR_PIPELINE_BINARY_FILE_EVENT_CHAIN_LOADER_EVENTCHIAN, DXExceptionUtil.getStackTrace(e)));
            return null;
        }
    }

    private DXAtomicEventNode loadAtomicEvent(int i, String str, DXCodeReader dXCodeReader, DXRuntimeContext dXRuntimeContext) {
        try {
            short s = dXCodeReader.readShort();
            String str2 = new String(dXCodeReader.getCode(), dXCodeReader.getPos(), (int) s);
            dXCodeReader.seekBy(s);
            DXAtomicEventNode dXAtomicEventNode = new DXAtomicEventNode(str2, Long.valueOf(dXCodeReader.readLong()));
            if (this.minorVersion >= 11) {
                dXAtomicEventNode.setProtocolType(DXAtomicEventNode.MEGA.byteValue());
                if (this.minorVersion >= 12) {
                    dXAtomicEventNode.setProtocolType(this.extensionLoader.getEventChainType());
                }
            }
            short s2 = dXCodeReader.readShort();
            if (s2 != 0) {
                dXAtomicEventNode.setNext(new String(dXCodeReader.getCode(), dXCodeReader.getPos(), (int) s2));
                dXCodeReader.seekBy(s2);
            }
            short s3 = dXCodeReader.readShort();
            if (s3 != 0) {
                dXAtomicEventNode.setAtomEventContent(new String(dXCodeReader.getCode(), dXCodeReader.getPos(), (int) s3));
                dXCodeReader.seekBy(s3);
            }
            int i2 = dXCodeReader.readInt();
            if (i2 != 0) {
                dXAtomicEventNode.setExtension(new String(dXCodeReader.getCode(), dXCodeReader.getPos(), i2));
                dXCodeReader.seekBy(i2);
            }
            return dXAtomicEventNode;
        } catch (Exception e) {
            if (DinamicXEngine.isDebug()) {
                e.printStackTrace();
            }
            dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_PIPELINE_STAGE_LOAD_EVENT_CHIAN_BINARY, DXError.DXERROR_PIPELINE_BINARY_FILE_EVENT_CHAIN_LOADER_ATOMICEVENT, DXExceptionUtil.getStackTrace(e)));
            return null;
        }
    }

    private void processExtension(DXCodeReader dXCodeReader, DXAtomicEventNode dXAtomicEventNode) {
        processNextListExtension(dXCodeReader, dXAtomicEventNode);
    }

    private void processNextListExtension(DXCodeReader dXCodeReader, DXAtomicEventNode dXAtomicEventNode) {
        short s = dXCodeReader.readShort();
        if (s == 0) {
            return;
        }
        String str = new String(dXCodeReader.getCode(), dXCodeReader.getPos(), (int) s);
        dXCodeReader.seekBy(s);
        dXAtomicEventNode.setNext(str);
    }

    public class DXECExperLoader {
        private Map<String, DXExprNode> mCodeMap;
        private Stack<DXExprNode> nodeStack = new Stack<>();
        private DXStringLoader varStringLoader;

        public DXECExperLoader(DXStringLoader dXStringLoader) {
            this.varStringLoader = dXStringLoader;
        }

        public DXExprNode get(long j) {
            Map<String, DXExprNode> map = this.mCodeMap;
            if (map != null) {
                return map.get(Long.valueOf(j));
            }
            return null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:50:0x013c, code lost:
        
            r16.mCodeMap.put(r9, r11);
            r6 = r15 + 1;
            r5 = false;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r12v0 */
        /* JADX WARN: Type inference failed for: r12v1 */
        /* JADX WARN: Type inference failed for: r12v2 */
        /* JADX WARN: Type inference failed for: r12v3 */
        /* JADX WARN: Type inference failed for: r12v6 */
        /* JADX WARN: Type inference failed for: r12v7 */
        /* JADX WARN: Type inference failed for: r12v8 */
        /* JADX WARN: Type inference failed for: r12v9 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean loadFromBuffer(int i, DXCodeReader dXCodeReader, DXRuntimeContext dXRuntimeContext) {
            DXExprNode dXScriptNode;
            int i2;
            ?? r12;
            if (i == 0) {
                return true;
            }
            dXCodeReader.getMaxSize();
            short s = dXCodeReader.readShort();
            boolean z = false;
            if (s < 0) {
                dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_BINARY_FILE_EXPR_LOADER_COUNT_ERROR, "count < 0"));
                return false;
            }
            this.mCodeMap = new HashMap(s);
            boolean z2 = true;
            int i3 = 0;
            while (i3 < s) {
                short s2 = dXCodeReader.readShort();
                String str = new String(dXCodeReader.getCode(), dXCodeReader.getPos(), (int) s2);
                dXCodeReader.seekBy(s2);
                dXCodeReader.readShort();
                this.nodeStack.clear();
                byte b = dXCodeReader.readByte();
                DXExprNode dXExprNode = null;
                ?? r122 = z;
                while (true) {
                    if (b == 0) {
                        if (dXExprNode != null) {
                            this.nodeStack.push(dXExprNode);
                        }
                        byte b2 = dXCodeReader.readByte();
                        if (b2 == 1) {
                            dXScriptNode = new DXMethodNode();
                        } else if (b2 == 3) {
                            dXScriptNode = new DXConstNode();
                        } else if (b2 == 5) {
                            dXScriptNode = new DXBranchBlockNode();
                        } else if (b2 == 4) {
                            dXScriptNode = new DXSerialBlockNode();
                        } else if (b2 == 2) {
                            dXScriptNode = new DXVarNode();
                        } else if (b2 == 6) {
                            dXScriptNode = new DXEventNode();
                        } else {
                            if (b2 != 7) {
                                return z;
                            }
                            dXScriptNode = new DXScriptNode();
                        }
                        dXScriptNode.type = b2;
                        i2 = i3;
                        long j = dXCodeReader.readLong();
                        dXScriptNode.exprId = j;
                        String string = this.varStringLoader.getString(j);
                        dXScriptNode.name = string;
                        if (string == null && b2 != 6 && b2 != 1 && b2 != 7) {
                            dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.f71225x2679c2b0, "exprNode.name == null && type != DXExprNode.Event && type != DXExprNode.Method exprid" + dXScriptNode.exprId));
                            return false;
                        }
                        dXExprNode = dXScriptNode;
                        r12 = r122;
                    } else if (b == 1) {
                        if (this.nodeStack.size() > 0) {
                            DXExprNode dXExprNodePop = this.nodeStack.pop();
                            dXExprNodePop.addChildNode(dXExprNode);
                            i2 = i3;
                            dXExprNode = dXExprNodePop;
                            r12 = r122;
                        } else {
                            r12 = 1;
                            i2 = i3;
                        }
                    } else {
                        Log.e(DXEventChainLoader.TAG, "load expr invalidate tag type:" + ((int) b));
                        dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_BINARY_FILE_EXPR_LOADER_COMMON_ERROR, "load expr invalidate tag type:" + ((int) b)));
                        z2 = z;
                        i2 = i3;
                        r12 = 2;
                    }
                    if (r12 != 0) {
                        break;
                    }
                    b = dXCodeReader.readByte();
                    i3 = i2;
                    z = false;
                    r122 = r12;
                }
            }
            if (!z2) {
                dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", 70008));
            }
            return z2;
        }
    }

    public void setMinorVersion(int i) {
        this.minorVersion = i;
    }
}
