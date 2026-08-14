package androidx.constraintlayout.core.parser;

import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;

/* JADX INFO: loaded from: classes.dex */
public class CLString extends CLElement {
    public CLString(char[] cArr) {
        super(cArr);
    }

    public static CLElement allocate(char[] cArr) {
        return new CLString(cArr);
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    public String toJSON() {
        return DXBindingXConstant.SINGLE_QUOTE + content() + DXBindingXConstant.SINGLE_QUOTE;
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    public String toFormattedJSON(int i, int i2) {
        StringBuilder sb = new StringBuilder();
        addIndent(sb, i);
        sb.append(DXBindingXConstant.SINGLE_QUOTE);
        sb.append(content());
        sb.append(DXBindingXConstant.SINGLE_QUOTE);
        return sb.toString();
    }
}
