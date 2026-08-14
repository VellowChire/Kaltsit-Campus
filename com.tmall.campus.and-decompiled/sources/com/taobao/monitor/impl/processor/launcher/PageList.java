package com.taobao.monitor.impl.processor.launcher;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class PageList {
    public static List<String> blackList = new ArrayList();
    public static List<String> whiteList = new ArrayList();
    public static final List<String> calculateBlackList = new ArrayList();

    @Deprecated
    public static List<String> complexPageList = new ArrayList();
    public static List<String> canvasPageList = new ArrayList();
    public static List<String> specificViewAreaPage = new ArrayList();
    public static Map<String, Boolean> shadowPageMap = new HashMap();
    public static final List<String> bg2FgFillInProcedure = new ArrayList();

    public static void addBlackPage(String str) {
        blackList.add(str);
    }

    public static boolean inBlackList(String str) {
        return blackList.contains(str);
    }

    public static void addWhitePage(String str) {
        whiteList.add(str);
    }

    public static boolean inWhiteList(String str) {
        return whiteList.contains(str);
    }

    public static boolean isWhiteListEmpty() {
        return whiteList.isEmpty();
    }

    public static void addCalculateBlackList(String str) {
        calculateBlackList.add(str);
    }

    public static boolean inCalculateBlackList(String str) {
        return calculateBlackList.contains(str);
    }

    public static void addCanvasPage(String str) {
        canvasPageList.add(str);
    }

    public static boolean inCanvasPage(String str) {
        return canvasPageList.contains(str);
    }

    public static void addSpecificViewAreaPage(String str) {
        specificViewAreaPage.add(str);
    }

    public static void addShadowPage(String str, boolean z) {
        shadowPageMap.put(str, Boolean.valueOf(z));
    }

    public static void addBg2FgFillInProcedure(String str) {
        bg2FgFillInProcedure.add(str);
    }

    public static boolean inBg2FgFillInProcedure(String str) {
        return bg2FgFillInProcedure.contains(str);
    }
}
