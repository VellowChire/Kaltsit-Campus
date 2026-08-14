package com.beizi.fusion.model;

import android.text.TextUtils;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class CoordinateBean {
    private String bottom;
    private String color;
    private String fontOrCorner;
    private String height;
    private String left;
    private String right;
    private String scale;

    /* JADX INFO: renamed from: top, reason: collision with root package name */
    private String f79105top;
    private String width;

    public static CoordinateBean getCoordinate(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split(SymbolExpUtil.SYMBOL_COLON);
        CoordinateBean coordinateBean = new CoordinateBean();
        coordinateBean.setLeft(strArrSplit[0]);
        coordinateBean.setTop(strArrSplit[1]);
        coordinateBean.setRight(strArrSplit[2]);
        coordinateBean.setBottom(strArrSplit[3]);
        coordinateBean.setWidth(strArrSplit[4]);
        coordinateBean.setHeight(strArrSplit[5]);
        coordinateBean.setScale(strArrSplit[6]);
        coordinateBean.setFontOrCorner(strArrSplit[7]);
        coordinateBean.setColor(strArrSplit[8]);
        return coordinateBean;
    }

    public String getBottom() {
        return this.bottom;
    }

    public String getColor() {
        return this.color;
    }

    public String getFontOrCorner() {
        return this.fontOrCorner;
    }

    public String getHeight() {
        return this.height;
    }

    public String getLeft() {
        return this.left;
    }

    public String getRight() {
        return this.right;
    }

    public String getScale() {
        return this.scale;
    }

    public String getTop() {
        return this.f79105top;
    }

    public String getWidth() {
        return this.width;
    }

    public void setBottom(String str) {
        this.bottom = str;
    }

    public void setColor(String str) {
        this.color = str;
    }

    public void setFontOrCorner(String str) {
        this.fontOrCorner = str;
    }

    public void setHeight(String str) {
        this.height = str;
    }

    public void setLeft(String str) {
        this.left = str;
    }

    public void setRight(String str) {
        this.right = str;
    }

    public void setScale(String str) {
        this.scale = str;
    }

    public void setTop(String str) {
        this.f79105top = str;
    }

    public void setWidth(String str) {
        this.width = str;
    }
}
