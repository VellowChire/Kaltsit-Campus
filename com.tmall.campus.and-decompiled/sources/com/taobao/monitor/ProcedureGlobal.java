package com.taobao.monitor;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Keep;
import com.taobao.monitor.logger.DataLoggerUtils;
import com.taobao.monitor.procedure.ModelManager;
import com.taobao.monitor.procedure.ProcedureFactory;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class ProcedureGlobal {
    public String abTestTraceIds;
    public Context context;
    public final Map<String, Float> subTaskSample = new HashMap();

    @SuppressLint({"StaticFieldLeak"})
    public static final ProcedureGlobal instance = new ProcedureGlobal();

    @Keep
    public static final ModelManager PROCEDURE_MANAGER = new ModelManager();

    @Keep
    public static final ProcedureFactory PROCEDURE_FACTORY = new ProcedureFactory();

    public static ProcedureGlobal instance() {
        return instance;
    }

    public Context context() {
        return this.context;
    }

    public ProcedureGlobal setContext(Context context) {
        this.context = context;
        return this;
    }

    public float getSubTaskSample(String str) {
        Float f;
        if (!TextUtils.isEmpty(str) && (f = this.subTaskSample.get(str)) != null && f.floatValue() >= 0.0f && f.floatValue() <= 1.0f) {
            return f.floatValue();
        }
        return 1.0f;
    }

    public void setSubTaskSample(String str) {
        try {
            this.subTaskSample.clear();
            if (TextUtils.isEmpty(str)) {
                return;
            }
            String[] strArrSplit = str.split(SymbolExpUtil.SYMBOL_COMMA);
            if (strArrSplit.length <= 0) {
                return;
            }
            for (String str2 : strArrSplit) {
                String[] strArrSplit2 = str2.split(SymbolExpUtil.SYMBOL_COLON);
                if (strArrSplit2.length == 2 && !TextUtils.isEmpty(strArrSplit2[0]) && !TextUtils.isEmpty(strArrSplit2[1])) {
                    this.subTaskSample.put(strArrSplit2[0], Float.valueOf(parseFloat(strArrSplit2[1], 1.0f)));
                }
            }
        } catch (Exception e) {
            DataLoggerUtils.log("ProcedureGlobal", "setSubTaskSample error", e.getMessage());
        }
    }

    public static float parseFloat(String str, float f) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return Float.parseFloat(str);
            }
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
        return f;
    }

    public String getAbTestTraceIds() {
        return this.abTestTraceIds;
    }
}
