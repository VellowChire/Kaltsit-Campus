package com.taobao.slide.control;

import android.text.TextUtils;
import com.taobao.slide.compare.ICompare;
import com.taobao.slide.util.CommonUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
public class UnitParse {
    public static final Pattern BASE_FORMAT;
    public static final Map<String, OPERATOR> OPERATOR_SYMBOL_MAP = new HashMap();
    public String key;
    public OPERATOR opr;
    public String val;

    public enum OPERATOR {
        EQUALS("="),
        GREATER_EQUALS(">="),
        LESS_EQUALS("<="),
        GREATER(">"),
        LESS("<"),
        NOT_EQUALS("!="),
        FUZZY("~="),
        NOT_FUZZY("!~"),
        IN("⊂"),
        NOT_IN("⊄");

        private String symbol;

        public String getSymbol() {
            return this.symbol;
        }

        OPERATOR(String str) {
            this.symbol = str;
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        for (OPERATOR operator : OPERATOR.values()) {
            OPERATOR_SYMBOL_MAP.put(operator.getSymbol(), operator);
            arrayList.add(operator.getSymbol());
        }
        BASE_FORMAT = Pattern.compile(String.format("^\\s*(\\w+)\\s*(%s)\\s*(.+)\\s*$", CommonUtil.formatOperateSymbols(arrayList)));
    }

    public static UnitParse compile(String str) {
        return new UnitParse(str);
    }

    public UnitParse(String str) {
        if ("ANY".equals(str) || "NONE".equals(str)) {
            this.key = str;
            return;
        }
        Matcher matcher = BASE_FORMAT.matcher(str);
        if (matcher.find()) {
            this.key = matcher.group(1);
            this.opr = OPERATOR_SYMBOL_MAP.get(matcher.group(2));
            this.val = matcher.group(3);
            if (this.key.equals("did_hash") && this.opr != OPERATOR.EQUALS) {
                throw new IllegalArgumentException(String.format("invalid hash exp:%s", str));
            }
            return;
        }
        throw new IllegalArgumentException(String.format("fail parse exp:%s", str));
    }

    public boolean match(LocalProp localProp) {
        if (this.key.equals("ANY")) {
            return true;
        }
        if (this.key.equals("NONE") || localProp == null || localProp.getCompare() == null) {
            return false;
        }
        ICompare compare = localProp.getCompare();
        String value = localProp.getValue();
        switch (C208661.$SwitchMap$com$taobao$slide$control$UnitParse$OPERATOR[this.opr.ordinal()]) {
            case 1:
                return compare.equals(value, this.val);
            case 2:
                return compare.equalsNot(value, this.val);
            case 3:
                return compare.greater(value, this.val);
            case 4:
                return compare.greaterEquals(value, this.val);
            case 5:
                return compare.less(value, this.val);
            case 6:
                return compare.lessEquals(value, this.val);
            case 7:
                return compare.fuzzy(value, this.val);
            case 8:
                return compare.fuzzyNot(value, this.val);
            case 9:
                return compare.mo78581in(value, this.val);
            case 10:
                return compare.notIn(value, this.val);
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: com.taobao.slide.control.UnitParse$1 */
    public static /* synthetic */ class C208661 {
        public static final /* synthetic */ int[] $SwitchMap$com$taobao$slide$control$UnitParse$OPERATOR;

        static {
            int[] iArr = new int[OPERATOR.values().length];
            $SwitchMap$com$taobao$slide$control$UnitParse$OPERATOR = iArr;
            try {
                iArr[OPERATOR.EQUALS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$taobao$slide$control$UnitParse$OPERATOR[OPERATOR.NOT_EQUALS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$taobao$slide$control$UnitParse$OPERATOR[OPERATOR.GREATER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$taobao$slide$control$UnitParse$OPERATOR[OPERATOR.GREATER_EQUALS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$taobao$slide$control$UnitParse$OPERATOR[OPERATOR.LESS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$taobao$slide$control$UnitParse$OPERATOR[OPERATOR.LESS_EQUALS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$taobao$slide$control$UnitParse$OPERATOR[OPERATOR.FUZZY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$taobao$slide$control$UnitParse$OPERATOR[OPERATOR.NOT_FUZZY.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$taobao$slide$control$UnitParse$OPERATOR[OPERATOR.IN.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$taobao$slide$control$UnitParse$OPERATOR[OPERATOR.NOT_IN.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    public String toString() {
        Object[] objArr = new Object[3];
        objArr[0] = this.key;
        OPERATOR operator = this.opr;
        objArr[1] = operator == null ? "" : operator.getSymbol();
        objArr[2] = TextUtils.isEmpty(this.val) ? "" : this.val;
        return String.format("%s%s%s", objArr);
    }
}
