package com.taobao.android.dxv4common.model.variable;

import com.taobao.android.dxv4common.constant.DXRelevanceAnimationType;
import com.taobao.android.dxv4common.model.variable.annotation.DXAnnotationInfo;
import com.taobao.android.dxv4common.model.variable.result.DXVariableResult;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXVariableInfo {
    DXVariableAttribute variableAttribute = new DXVariableAttribute();
    DXVariableResult variableResult;

    public DXVariableInfo deepClone() {
        return null;
    }

    public static class DXResponsiveInfo {
        private short associatedAnnotationType;
        private String keyPath;
        private boolean needWriteBack;
        private byte responsiveType;

        public DXResponsiveInfo(byte b, boolean z, short s, String str) {
            this.responsiveType = b;
            this.needWriteBack = z;
            this.associatedAnnotationType = s;
            this.keyPath = str;
        }

        public byte getResponsiveType() {
            return this.responsiveType;
        }

        public boolean isNeedWriteBack() {
            return this.needWriteBack;
        }

        public short getAssociatedAnnotationType() {
            return this.associatedAnnotationType;
        }

        public String getKeyPath() {
            return this.keyPath;
        }
    }

    public static class DXAnimationInfo {
        private final int relationAnimationIndex;

        @DXRelevanceAnimationType
        private final byte relationAnimationType;

        public DXAnimationInfo(int i, byte b) {
            this.relationAnimationIndex = i;
            this.relationAnimationType = b;
        }

        public int getRelationAnimationIndex() {
            return this.relationAnimationIndex;
        }

        @DXRelevanceAnimationType
        public byte getRelationAnimationType() {
            return this.relationAnimationType;
        }
    }

    public int getNameIndex() {
        return this.variableAttribute.nameIndex;
    }

    public void setNameIndex(int i) {
        this.variableAttribute.nameIndex = i;
    }

    public byte getVariableKind() {
        return this.variableAttribute.variableKind;
    }

    public short getVariableValueType() {
        return this.variableAttribute.variableValueType;
    }

    public void setVariableValueType(short s) {
        this.variableAttribute.variableValueType = s;
    }

    public void setVariableKind(byte b) {
        this.variableAttribute.variableKind = b;
    }

    public List<DXAnnotationInfo> getDxAnnotationInfoList() {
        return this.variableAttribute.dxAnnotationInfoList;
    }

    public void setDxAnnotationInfoList(List<DXAnnotationInfo> list) {
        this.variableAttribute.dxAnnotationInfoList = list;
    }

    public DXResponsiveInfo getDxResponsiveInfo() {
        return this.variableAttribute.dxResponsiveInfo;
    }

    public void setDxResponsiveInfo(DXResponsiveInfo dXResponsiveInfo) {
        this.variableAttribute.dxResponsiveInfo = dXResponsiveInfo;
    }

    public List<DXAnimationInfo> getDxAnimationInfo() {
        return this.variableAttribute.dxAnimationInfoList;
    }

    public void setDxAnimationInfoList(List<DXAnimationInfo> list) {
        this.variableAttribute.dxAnimationInfoList = list;
    }

    public DXVariableResult getVariableResult() {
        return this.variableResult;
    }

    public void setVariableResult(DXVariableResult dXVariableResult) {
        this.variableResult = dXVariableResult;
    }

    public DXExpressionVar convertToExpressionVar() {
        DXVariableResult dXVariableResult = this.variableResult;
        if (dXVariableResult != null) {
            short variableValueType = dXVariableResult.getVariableValueType();
            if (variableValueType == 1 || variableValueType == 2) {
                return DXExpressionVar.ofInt(this.variableResult.getIntValue());
            }
            if (variableValueType == 3) {
                return DXExpressionVar.ofDouble(this.variableResult.getDoubleValue());
            }
            if (variableValueType == 4) {
                if (this.variableResult.getValue() != null) {
                    return DXExpressionVar.ofString(this.variableResult.getValue().toString());
                }
                return DXExpressionVar.ofString(null);
            }
            if (variableValueType == 8) {
                return DXExpressionVar.ofArray((List) this.variableResult.getValue());
            }
            if (variableValueType == 9) {
                return DXExpressionVar.ofMap((Map) this.variableResult.getValue());
            }
            if (variableValueType == 14) {
                return DXExpressionVar.ofJavaObject(this.variableResult.getValue());
            }
            if (variableValueType == 15) {
                return DXExpressionVar.ofBool(this.variableResult.getBoolValue());
            }
            if (variableValueType == 17) {
                return DXExpressionVar.ofFloat(this.variableResult.getFloatValue());
            }
        }
        return DXExpressionVar.ofNull();
    }

    public void cloneContent(DXVariableInfo dXVariableInfo) {
        dXVariableInfo.variableAttribute = this.variableAttribute;
        DXVariableResult dXVariableResult = this.variableResult;
        if (dXVariableResult == null) {
            dXVariableInfo.variableResult = null;
        } else {
            dXVariableInfo.variableResult = dXVariableResult.deepClone();
        }
    }
}
