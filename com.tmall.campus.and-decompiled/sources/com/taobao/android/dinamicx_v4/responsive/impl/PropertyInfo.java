package com.taobao.android.dinamicx_v4.responsive.impl;

import android.text.TextUtils;
import androidx.constraintlayout.motion.widget.Key;
import com.taobao.android.dinamicx.model.DXLongSparseArray;
import com.taobao.android.dinamicx.template.loader.binary.DXHashConstant;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public class PropertyInfo {
    private static DXLongSparseArray<String> hashToViewName = new DXLongSparseArray() { // from class: com.taobao.android.dinamicx_v4.responsive.impl.PropertyInfo.1
        {
            put(DXHashConstant.DX_VIEW_ALPHA, "alpha");
            put(DXHashConstant.DX_VIEW_HEIGHT, "height");
            put(DXWidgetNode.DXVIEW_SCALEX, "scaleX");
            put(DXWidgetNode.DXVIEW_SCALEY, "scaleY");
            put(DXWidgetNode.DXVIEW_TRANSLATIONX, "translationX");
            put(DXWidgetNode.DXVIEW_TRANSLATIONY, "translationY");
            put(DXWidgetNode.DXVIEW_ROTATIONX, "rotationX");
            put(DXWidgetNode.DXVIEW_ROTATIONY, "rotationY");
            put(DXWidgetNode.DXVIEW_ROTATIONZ, Key.ROTATION);
        }
    };
    private static HashMap<String, Long> viewNameToHash = new HashMap<String, Long>() { // from class: com.taobao.android.dinamicx_v4.responsive.impl.PropertyInfo.2
        {
            put("alpha", Long.valueOf(DXHashConstant.DX_VIEW_ALPHA));
            put("height", Long.valueOf(DXHashConstant.DX_VIEW_HEIGHT));
            put("scaleX", Long.valueOf(DXWidgetNode.DXVIEW_SCALEX));
            put("scaleY", Long.valueOf(DXWidgetNode.DXVIEW_SCALEY));
            put("translationX", Long.valueOf(DXWidgetNode.DXVIEW_TRANSLATIONX));
            put("translationY", Long.valueOf(DXWidgetNode.DXVIEW_TRANSLATIONY));
            put("rotationX", Long.valueOf(DXWidgetNode.DXVIEW_ROTATIONX));
            put("rotationY", Long.valueOf(DXWidgetNode.DXVIEW_ROTATIONY));
            put(Key.ROTATION, Long.valueOf(DXWidgetNode.DXVIEW_ROTATIONZ));
        }
    };
    WeakReference<DXWidgetNode> node;
    Set<Long> propertyListHash;
    Set<String> propertyListString;

    public static Long getHashFromViewName(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return viewNameToHash.get(str);
    }

    public WeakReference<DXWidgetNode> getNode() {
        return this.node;
    }

    public void setNode(DXWidgetNode dXWidgetNode) {
        this.node = new WeakReference<>(dXWidgetNode);
    }

    public void addPropertyHash(long j) {
        if (this.propertyListHash == null) {
            this.propertyListHash = new HashSet();
            this.propertyListString = new HashSet();
        }
        this.propertyListHash.add(Long.valueOf(j));
        this.propertyListString.add(hashToViewName.get(j));
    }

    public Collection<String> getPropertyNames() {
        return this.propertyListString;
    }
}
