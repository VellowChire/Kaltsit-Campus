package com.taobao.statistic;

/* JADX INFO: loaded from: classes6.dex */
public class TBS$Adv {
    @Deprecated
    public static void destroy(String str, String... strArr) {
    }

    @Deprecated
    public static void easyTraceEnter(String str, boolean z, String... strArr) {
    }

    @Deprecated
    public static void easyTraceInternalCtrlClick(String str, String str2, String... strArr) {
    }

    @Deprecated
    public static void easyTraceLeave(String str, boolean z, String... strArr) {
    }

    @Deprecated
    public static void enter(String str, String... strArr) {
    }

    @Deprecated
    public static void enterWithPageName(String str, String str2, String... strArr) {
    }

    @Deprecated
    public static void keepKvs(String str, String... strArr) {
    }

    @Deprecated
    public static void leave(String str, String... strArr) {
    }

    @Deprecated
    public static void onCaughException(Throwable th) {
    }

    @Deprecated
    public static void putKvs(String str, Object obj) {
    }

    @Deprecated
    public static void turnOffLogFriendly() {
    }

    @Deprecated
    public static void unKeepKvs(String str, String... strArr) {
    }

    public static void ctrlClicked(String str, EnumC20870CT enumC20870CT, String str2, String... strArr) {
        TBS$Page._commitCtrlEvent(str, 2101, enumC20870CT, str2, 0, strArr);
    }

    public static void ctrlClicked(EnumC20870CT enumC20870CT, String str, String... strArr) {
        TBS$Page._commitCtrlEvent(null, 2101, enumC20870CT, str, 0, strArr);
    }

    public static void ctrlClickedOnPage(String str, EnumC20870CT enumC20870CT, String str2, String... strArr) {
        TBS$Page._commitCtrlEvent(str, 2101, enumC20870CT, str2, 0, strArr);
    }

    public static void ctrlLongClicked(String str, EnumC20870CT enumC20870CT, String str2, String... strArr) {
        TBS$Page._commitCtrlEvent(str, 2103, enumC20870CT, str2, 0, strArr);
    }

    public static void ctrlLongClicked(EnumC20870CT enumC20870CT, String str, String... strArr) {
        TBS$Page._commitCtrlEvent(null, 2103, enumC20870CT, str, 0, strArr);
    }

    public static void ctrlLongClickedOnPage(String str, EnumC20870CT enumC20870CT, String str2, String... strArr) {
        TBS$Page._commitCtrlEvent(str, 2103, enumC20870CT, str2, 0, strArr);
    }

    public static void itemSelected(String str, EnumC20870CT enumC20870CT, String str2, int i, String... strArr) {
        TBS$Page._commitCtrlEvent(str, 2102, enumC20870CT, str2, i, strArr);
    }

    public static void itemSelected(EnumC20870CT enumC20870CT, String str, int i, String... strArr) {
        TBS$Page._commitCtrlEvent(null, 2102, enumC20870CT, str, i, strArr);
    }

    public static void itemSelectedOnPage(String str, EnumC20870CT enumC20870CT, String str2, int i, String... strArr) {
        TBS$Page._commitCtrlEvent(str, 2102, enumC20870CT, str2, i, strArr);
    }

    public static void ctrlClicked(String str, EnumC20870CT enumC20870CT, String str2) {
        TBS$Page._commitCtrlEvent(str, 2101, enumC20870CT, str2, 0, new String[0]);
    }

    public static void ctrlClickedOnPage(String str, EnumC20870CT enumC20870CT, String str2) {
        TBS$Page._commitCtrlEvent(str, 2101, enumC20870CT, str2, 0, new String[0]);
    }

    public static void ctrlLongClicked(String str, EnumC20870CT enumC20870CT, String str2) {
        TBS$Page._commitCtrlEvent(str, 2103, enumC20870CT, str2, 0, new String[0]);
    }

    public static void ctrlLongClickedOnPage(String str, EnumC20870CT enumC20870CT, String str2) {
        TBS$Page._commitCtrlEvent(str, 2103, enumC20870CT, str2, 0, new String[0]);
    }

    public static void itemSelected(String str, EnumC20870CT enumC20870CT, String str2, int i) {
        TBS$Page._commitCtrlEvent(str, 2102, enumC20870CT, str2, i, new String[0]);
    }

    public static void itemSelectedOnPage(String str, EnumC20870CT enumC20870CT, String str2, int i) {
        TBS$Page._commitCtrlEvent(str, 2103, enumC20870CT, str2, i, new String[0]);
    }
}
