package com.taobao.android.weex_framework;

import android.text.TextUtils;
import android.util.SparseArray;
import androidx.annotation.Keep;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.android.weex_framework.util.CalledByNative;
import java.io.Serializable;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
@CalledByNative
@Keep
public final class MUSProps implements Serializable {
    private final SparseArray<MUSValue> mIdProps = new SparseArray<>();
    private final Map<String, MUSValue> mStrProps = new HashMap();
    private final List<MUSProp> mRawProps = new LinkedList();

    @Keep
    public MUSProps() {
    }

    @Keep
    public Map<String, MUSValue> getStringProps() {
        return this.mStrProps;
    }

    public List<MUSProp> getRawProps() {
        return this.mRawProps;
    }

    @Keep
    public void put(String str, MUSValue mUSValue) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mRawProps.add(new MUSProp(str, mUSValue));
    }

    @Keep
    public void put(int i, MUSValue mUSValue) {
        if (i >= 0) {
            String[] strArr = AtomString.ARRAY;
            if (i >= strArr.length) {
                return;
            }
            this.mRawProps.add(new MUSProp(strArr[i], mUSValue));
        }
    }
}
