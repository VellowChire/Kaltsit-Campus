package com.taobao.android.dinamicx_v4.loader;

import com.baidu.mobads.sdk.api.IAdInterListener;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import com.taobao.android.dinamicx.model.DXSparseArray;
import com.taobao.android.dinamicx.template.loader.binary.DXCodeReader;
import com.taobao.android.dxv4common.model.variable.DXBooleanVariable;
import com.taobao.android.dxv4common.model.variable.DXBooleanWrapVariable;
import com.taobao.android.dxv4common.model.variable.DXColorVariable;
import com.taobao.android.dxv4common.model.variable.DXDoubleVariable;
import com.taobao.android.dxv4common.model.variable.DXDoubleWrapVariable;
import com.taobao.android.dxv4common.model.variable.DXDynamicVariable;
import com.taobao.android.dxv4common.model.variable.DXFloatVariable;
import com.taobao.android.dxv4common.model.variable.DXFloatWrapVariable;
import com.taobao.android.dxv4common.model.variable.DXIntVariable;
import com.taobao.android.dxv4common.model.variable.DXIntWrapVariable;
import com.taobao.android.dxv4common.model.variable.DXListVariable;
import com.taobao.android.dxv4common.model.variable.DXLongVariable;
import com.taobao.android.dxv4common.model.variable.DXLongWrapVariable;
import com.taobao.android.dxv4common.model.variable.DXMapVariable;
import com.taobao.android.dxv4common.model.variable.DXRuntimeContextVariable;
import com.taobao.android.dxv4common.model.variable.DXStringVariable;
import com.taobao.android.dxv4common.model.variable.DXVariableInfo;
import com.taobao.android.dxv4common.model.variable.annotation.DXAnnotationInfo;
import com.taobao.android.dxv4common.model.variable.annotation.DXDataAnnotationInfo;
import com.taobao.android.dxv4common.model.variable.annotation.DXStorageAnnotationInfo;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXVariableSectionLoader {
    private DXConstantSectionLoader constantSectionLoader;
    private DXIndexSectionLoader indexSectionLoader;
    private DXSparseArray<DXVariableInfo> variableIndexMap = new DXSparseArray<>();
    private Map<String, DXVariableInfo> variableNameMap = new LinkedHashMap();

    public DXSparseArray<DXVariableInfo> getVariableIndexMap() {
        return this.variableIndexMap;
    }

    public Map<String, DXVariableInfo> getVariableNameMap() {
        return this.variableNameMap;
    }

    public DXVariableSectionLoader(DXIndexSectionLoader dXIndexSectionLoader, DXConstantSectionLoader dXConstantSectionLoader) {
        this.indexSectionLoader = dXIndexSectionLoader;
        this.constantSectionLoader = dXConstantSectionLoader;
    }

    public boolean loadFromBuffer(DXCodeReader dXCodeReader, DXRuntimeContext dXRuntimeContext) {
        DXVariableInfo dXIntVariable;
        DXVariableInfo dXStringVariable;
        dXCodeReader.seek(this.indexSectionLoader.getVarStart());
        int i = dXCodeReader.readInt();
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = dXCodeReader.readInt();
            byte b = dXCodeReader.readByte();
            short s = dXCodeReader.readShort();
            if (b == 2) {
                dXIntVariable = new DXDynamicVariable(dXCodeReader.readInt(), s);
            } else {
                dXIntVariable = null;
                if (b == 1) {
                    switch (s) {
                        case 1:
                            dXIntVariable = new DXIntVariable(dXCodeReader.readInt());
                            break;
                        case 2:
                            dXIntVariable = new DXLongVariable(dXCodeReader.readLong());
                            break;
                        case 3:
                            dXIntVariable = new DXDoubleVariable(dXCodeReader.readDouble());
                            break;
                        case 4:
                            byte b2 = dXCodeReader.readByte();
                            if (b2 == 1) {
                                dXStringVariable = new DXStringVariable(null);
                                dXIntVariable = dXStringVariable;
                            } else if (b2 == 0) {
                                dXIntVariable = new DXStringVariable(this.constantSectionLoader.getStringByIndex(dXCodeReader.readInt()));
                            } else {
                                throw new DXLoaderException("DXVariableSectionLoader TYPE_STRING load null flag error： " + i2);
                            }
                            break;
                        case 5:
                            byte b3 = dXCodeReader.readByte();
                            if (b3 == 1) {
                                dXStringVariable = new DXColorVariable(null);
                                dXIntVariable = dXStringVariable;
                            } else if (b3 == 0) {
                                dXIntVariable = new DXColorVariable(this.constantSectionLoader.getStringByIndex(dXCodeReader.readInt()));
                            } else {
                                throw new DXLoaderException("DXVariableSectionLoader TYPE_COLOR load null flag error： " + i2);
                            }
                            break;
                        case 6:
                        case 7:
                        case 10:
                        default:
                            if (DinamicXEngine.isDebug()) {
                                throw new DXLoaderException("不认识的变量类型 ：fieldType： " + ((int) s));
                            }
                            break;
                        case 8:
                            byte b4 = dXCodeReader.readByte();
                            if (b4 != 1) {
                                if (b4 == 0) {
                                    throw new DXLoaderException("DXVariableSectionLoader TYPE_LIST is not null " + i2);
                                }
                                throw new DXLoaderException("DXVariableSectionLoader TYPE_LIST load null flag error： " + i2);
                            }
                            dXStringVariable = new DXListVariable(null);
                            dXIntVariable = dXStringVariable;
                            break;
                            break;
                        case 9:
                            byte b5 = dXCodeReader.readByte();
                            if (b5 != 1) {
                                if (b5 == 0) {
                                    throw new DXLoaderException("DXVariableSectionLoader TYPE_MAP is not null " + i2);
                                }
                                throw new DXLoaderException("DXVariableSectionLoader TYPE_MAP load null flag error： " + i2);
                            }
                            dXStringVariable = new DXMapVariable(null);
                            dXIntVariable = dXStringVariable;
                            break;
                            break;
                        case 11:
                            byte b6 = dXCodeReader.readByte();
                            if (b6 == 1) {
                                dXStringVariable = new DXIntWrapVariable(null);
                                dXIntVariable = dXStringVariable;
                            } else {
                                if (b6 != 0) {
                                    throw new DXLoaderException("DXVariableSectionLoader TYPE_INT_WRAP load null flag error： " + i2);
                                }
                                dXIntVariable = new DXIntWrapVariable(Integer.valueOf(dXCodeReader.readInt()));
                            }
                            break;
                        case 12:
                            byte b7 = dXCodeReader.readByte();
                            if (b7 == 1) {
                                dXStringVariable = new DXLongWrapVariable(null);
                                dXIntVariable = dXStringVariable;
                            } else if (b7 == 0) {
                                dXIntVariable = new DXLongWrapVariable(Long.valueOf(dXCodeReader.readLong()));
                            } else {
                                throw new DXLoaderException("DXVariableSectionLoader TYPE_LONG_WRAP load null flag error： " + i2);
                            }
                            break;
                        case 13:
                            byte b8 = dXCodeReader.readByte();
                            if (b8 == 1) {
                                dXStringVariable = new DXDoubleWrapVariable(null);
                                dXIntVariable = dXStringVariable;
                            } else if (b8 == 0) {
                                dXIntVariable = new DXDoubleWrapVariable(Double.valueOf(dXCodeReader.readDouble()));
                            } else {
                                throw new DXLoaderException("DXVariableSectionLoader TYPE_DOUBLE_WRAP load null flag error： " + i2);
                            }
                            break;
                        case 14:
                            DXRuntimeContextVariable dXRuntimeContextVariable = new DXRuntimeContextVariable(dXRuntimeContext);
                            this.variableIndexMap.put(i3, dXRuntimeContextVariable);
                            this.variableNameMap.put(this.constantSectionLoader.getStringByIndex(i3), dXRuntimeContextVariable);
                            break;
                        case 15:
                            dXIntVariable = new DXBooleanVariable(dXCodeReader.readByte() == 1);
                            break;
                        case 16:
                            byte b9 = dXCodeReader.readByte();
                            if (b9 == 1) {
                                dXStringVariable = new DXBooleanWrapVariable(null);
                                dXIntVariable = dXStringVariable;
                            } else {
                                if (b9 != 0) {
                                    throw new DXLoaderException("DXVariableSectionLoader TYPE_INT_WRAP load null flag error： " + i2);
                                }
                                dXIntVariable = new DXBooleanWrapVariable(Boolean.valueOf(dXCodeReader.readByte() == 1));
                            }
                            break;
                        case 17:
                            dXIntVariable = new DXFloatVariable(dXCodeReader.readFloat());
                            break;
                        case 18:
                            byte b10 = dXCodeReader.readByte();
                            if (b10 == 1) {
                                dXStringVariable = new DXFloatWrapVariable(null);
                                dXIntVariable = dXStringVariable;
                            } else if (b10 == 0) {
                                dXIntVariable = new DXFloatWrapVariable(Float.valueOf(dXCodeReader.readFloat()));
                            } else {
                                throw new DXLoaderException("DXVariableSectionLoader TYPE_FLOAT_WRAP load null flag error： " + i2);
                            }
                            break;
                    }
                }
            }
            dXIntVariable.setNameIndex(i3);
            byte b11 = dXCodeReader.readByte();
            if (b11 > 0) {
                ArrayList arrayList = new ArrayList();
                for (int i4 = 0; i4 < b11; i4++) {
                    short s2 = dXCodeReader.readShort();
                    int i5 = dXCodeReader.readInt();
                    int i6 = dXCodeReader.readInt();
                    if (s2 == 1) {
                        arrayList.add(new DXDataAnnotationInfo(this.constantSectionLoader.getStringByIndex(i5), i6));
                    } else if (s2 == 3) {
                        arrayList.add(new DXStorageAnnotationInfo(this.constantSectionLoader.getStringByIndex(i5), i6));
                    } else {
                        throw new DXLoaderException("不认识的注解类型： " + ((int) s2));
                    }
                }
                dXIntVariable.setDxAnnotationInfoList(arrayList);
            }
            processResponsive(dXCodeReader, dXIntVariable);
            processAnimation(dXCodeReader, dXIntVariable);
            this.variableIndexMap.put(i3, dXIntVariable);
            this.variableNameMap.put(this.constantSectionLoader.getStringByIndex(i3), dXIntVariable);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void processResponsive(DXCodeReader dXCodeReader, DXVariableInfo dXVariableInfo) {
        DXVariableInfo.DXResponsiveInfo dXResponsiveInfo;
        byte b = dXCodeReader.readByte();
        byte b2 = dXCodeReader.readByte();
        short s = dXCodeReader.readShort();
        if (b == 1) {
            dXVariableInfo.setDxResponsiveInfo(null);
        }
        List<DXAnnotationInfo> dxAnnotationInfoList = dXVariableInfo.getDxAnnotationInfoList();
        if (s != -1 && dxAnnotationInfoList != null) {
            if (s == 1) {
                Iterator<DXAnnotationInfo> it = dxAnnotationInfoList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    DXAnnotationInfo next = it.next();
                    if (next.getAnnotationType() == 1) {
                        new DXVariableInfo.DXResponsiveInfo(b, b2 == 1, s, next.getAnnotationKeyPath());
                    }
                }
            } else {
                if (s == 3) {
                }
                dXResponsiveInfo = new DXVariableInfo.DXResponsiveInfo(b, b2 == 1, s, null);
            }
            Iterator<DXAnnotationInfo> it2 = dxAnnotationInfoList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                DXAnnotationInfo next2 = it2.next();
                if (next2.getAnnotationType() == 3) {
                    new DXVariableInfo.DXResponsiveInfo(b, b2 == 1, s, next2.getAnnotationKeyPath());
                }
            }
            dXResponsiveInfo = new DXVariableInfo.DXResponsiveInfo(b, b2 == 1, s, null);
        } else {
            dXResponsiveInfo = new DXVariableInfo.DXResponsiveInfo(b, b2 == 1, s, null);
        }
        dXVariableInfo.setDxResponsiveInfo(dXResponsiveInfo);
    }

    public void processAnimation(DXCodeReader dXCodeReader, DXVariableInfo dXVariableInfo) {
        byte b = dXCodeReader.readByte();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < b; i++) {
            arrayList.add(new DXVariableInfo.DXAnimationInfo(dXCodeReader.readInt(), dXCodeReader.readByte()));
        }
        dXVariableInfo.setDxAnimationInfoList(arrayList);
    }

    public final String typeToName(short s) {
        switch (s) {
            case 0:
                return "NULL";
            case 1:
                return IAdInterListener.AdProdType.PRODUCT_INTERSTITIAL;
            case 2:
                return "long";
            case 3:
                return "double";
            case 4:
                return AtomString.ATOM_String;
            case 5:
                return "color";
            case 6:
                return "ap";
            case 7:
                return DXBindingXConstant.f71227NP;
            case 8:
                return "List";
            case 9:
                return "Map";
            case 10:
                return AtomString.ATOM_Object;
            case 11:
                return "Integer";
            case 12:
                return "Long";
            case 13:
                return "Double";
            case 14:
                return "RuntimeContext";
            default:
                return "unknow";
        }
    }
}
