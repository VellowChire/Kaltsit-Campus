package com.taobao.android.dinamicx_v4.loader;

import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.template.loader.binary.DXCodeReader;
import com.taobao.android.dinamicx.thread.DXRunnableManager;
import com.taobao.android.dinamicx_v4.loader.header_extension.DXHeaderExtensionLoader;
import com.taobao.android.dxv4common.model.node.event.DXEventProperty;
import com.taobao.android.dxv4common.model.node.event.DXJSEventProperty;
import com.taobao.android.dxv4common.model.node.event.DXNativeLogicEventProperty;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXExtensionSectionLoader implements ISectionLoader {
    public static final int Async = 1;
    private static final String LOGIC = "logic";
    private static final String MAIN_DX = "main.dx";
    private static final int MAIN_DX_LENGTH = 7;
    private static final String SUB_TEMPLATES = "subTemplates";
    public static final int Sync = 2;
    public static final int TYPE_LAUNCHED = 1;
    private DXAnimationSectionLoader animationSectionLoader;
    private DXConstantSectionLoader constantSectionLoader;
    private Map<Integer, List<DXEffectBase>> dxEffectListMap = new HashMap();
    private DXHeaderExtensionLoader dxHeaderExtensionLoader;
    private DXHeaderLoader headerLoader;
    private DXIndexSectionLoader indexSectionLoader;

    @Retention(RetentionPolicy.SOURCE)
    public @interface DXEffectThreadType {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface DXEffectType {
    }

    public DXExtensionSectionLoader(DXHeaderLoader dXHeaderLoader, DXIndexSectionLoader dXIndexSectionLoader, DXConstantSectionLoader dXConstantSectionLoader, DXAnimationSectionLoader dXAnimationSectionLoader, DXHeaderExtensionLoader dXHeaderExtensionLoader) {
        this.headerLoader = dXHeaderLoader;
        this.indexSectionLoader = dXIndexSectionLoader;
        this.constantSectionLoader = dXConstantSectionLoader;
        this.animationSectionLoader = dXAnimationSectionLoader;
        this.dxHeaderExtensionLoader = dXHeaderExtensionLoader;
    }

    @Override // com.taobao.android.dinamicx_v4.loader.ISectionLoader
    public boolean loadFromBuffer(DXCodeReader dXCodeReader, DXRuntimeContext dXRuntimeContext) {
        DXEventProperty dXJSEventProperty;
        dXCodeReader.seek(this.indexSectionLoader.getExtensionStart());
        short s = dXCodeReader.readShort();
        for (int i = 0; i < s; i++) {
            byte b = dXCodeReader.readByte();
            short s2 = dXCodeReader.readShort();
            if (b == 1) {
                byte b2 = dXCodeReader.readByte();
                if (this.dxHeaderExtensionLoader.getLogicProductCategory() == 0 || this.dxHeaderExtensionLoader.getLogicProductCategory() == 3) {
                    dXJSEventProperty = new DXJSEventProperty(this.constantSectionLoader.getStringByIndex(dXCodeReader.readInt()), this.constantSectionLoader.getStringByIndex(dXCodeReader.readInt()), this.constantSectionLoader.getStringByIndex(dXCodeReader.readInt()));
                } else if (this.dxHeaderExtensionLoader.getLogicProductCategory() == 2) {
                    String stringByIndex = this.constantSectionLoader.getStringByIndex(dXCodeReader.readInt());
                    dXJSEventProperty = new DXNativeLogicEventProperty(this.constantSectionLoader.getStringByIndex(dXCodeReader.readInt()) + "." + stringByIndex, this.constantSectionLoader.getStringByIndex(dXCodeReader.readInt()));
                } else {
                    dXJSEventProperty = null;
                }
                DXLaunchedEffect dXLaunchedEffect = new DXLaunchedEffect(dXJSEventProperty, b2);
                List<DXEffectBase> arrayList = this.dxEffectListMap.get(1);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.dxEffectListMap.put(1, arrayList);
                }
                arrayList.add(dXLaunchedEffect);
            } else {
                if (DinamicXEngine.isDebug()) {
                    throw new RuntimeException(" 不认识的effect类型" + ((int) b));
                }
                dXCodeReader.seekBy(s2);
                dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_LOAD_ERROR_V4, DXMonitorConstant.DX_LOAD_ERROR_EFFECT_V4, DXError.DX_LOADER_4000003, " 不认识的effect类型" + ((int) b)));
            }
        }
        return this.animationSectionLoader.loadFromBuffer(dXCodeReader, dXRuntimeContext);
    }

    public static class DXLaunchedEffect extends DXEffectBase {
        DXEventProperty dxEventProperty;
        int effectThreadType;

        public DXLaunchedEffect(DXEventProperty dXEventProperty, int i) {
            this.dxEventProperty = dXEventProperty;
            this.effectThreadType = i;
            this.effectType = 1;
        }

        public DXEventProperty getDxEventProperty() {
            return this.dxEventProperty;
        }

        public int getEffectThreadType() {
            return this.effectThreadType;
        }

        @Override // com.taobao.android.dinamicx_v4.loader.DXExtensionSectionLoader.DXEffectBase
        public void executeEvent(final DXEvent dXEvent, final DXRuntimeContext dXRuntimeContext, Map map) {
            DXEventProperty dXEventProperty = this.dxEventProperty;
            if (dXEventProperty != null) {
                if (this.effectThreadType != 2 && !(dXEventProperty instanceof DXJSEventProperty)) {
                    DXRunnableManager.runOnWorkThread(new Runnable() { // from class: com.taobao.android.dinamicx_v4.loader.DXExtensionSectionLoader.DXLaunchedEffect.1
                        @Override // java.lang.Runnable
                        public void run() {
                            DXEvent dXEvent2 = dXEvent;
                            if (dXEvent2 == null) {
                                DXLaunchedEffect.this.dxEventProperty.executeEvent(new DXLaunchedEffectEvent(), dXRuntimeContext);
                            } else {
                                DXLaunchedEffect.this.dxEventProperty.executeEvent(dXEvent2, dXRuntimeContext);
                            }
                        }
                    });
                } else if (dXEvent == null) {
                    this.dxEventProperty.executeEvent(new DXLaunchedEffectEvent(), dXRuntimeContext);
                } else {
                    dXEventProperty.executeEvent(dXEvent, dXRuntimeContext);
                }
            }
        }
    }

    public static class DXEffectBase {
        protected int effectType;

        public void executeEvent(DXEvent dXEvent, DXRuntimeContext dXRuntimeContext, Map map) {
        }

        public int getEffectType() {
            return this.effectType;
        }
    }

    public Map<Integer, List<DXEffectBase>> getDxEffectListMap() {
        return this.dxEffectListMap;
    }
}
