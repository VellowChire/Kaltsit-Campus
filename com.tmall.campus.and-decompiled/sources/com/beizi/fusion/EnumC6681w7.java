package com.beizi.fusion;

import com.beizi.fusion.asnp.common.analyse.model.IStringEventEnum;

/* JADX INFO: renamed from: com.beizi.fusion.w7 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC6681w7 implements IStringEventEnum {
    EVENT_REPORT_INIT_CODE("100.000"),
    EVENT_REPORT_INIT_SUCCESS_CODE("100.200"),
    EVENT_REPORT_INIT_FAIL_CODE("100.500"),
    EVENT_REPORT_LOAD_CODE("200.000"),
    EVENT_REPORT_REQUEST_CODE("250.000"),
    EVENT_REPORT_REQUEST_SUCCESS_CODE("250.200"),
    EVENT_REPORT_REQUEST_FAIL_CODE("250.500"),
    EVENT_REPORT_RENDER_CODE("260.000"),
    EVENT_REPORT_RENDER_SUCCESS_CODE("260.200"),
    EVENT_REPORT_RENDER_FAIL_CODE("260.500"),
    EVENT_REPORT_SHOW_CODE("270.000"),
    EVENT_REPORT_CALL_EXPOSURE_CODE("270.200"),
    EVENT_REPORT_EXPOSURE_CODE("270.201"),
    EVENT_REPORT_CALL_CLICK_CODE("280.200"),
    EVENT_REPORT_CLICK_CODE("280.201"),
    EVENT_REPORT_COMPLAIN_CODE("280.300"),
    EVENT_REPORT_CLOSE_CODE("290.000"),
    EVENT_REPORT_APP_INSTALLS_CODE("800.000"),
    EVENT_REPORT_CRASH_CODE("900.000");


    /* JADX INFO: renamed from: a */
    private final String f27048a;

    EnumC6681w7(String str) {
        this.f27048a = str;
    }

    @Override // com.beizi.fusion.asnp.common.analyse.model.IStringEventEnum
    public String getEventCode() {
        return this.f27048a;
    }
}
