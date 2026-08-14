package com.taobao.android.dinamicx.template.p1454db;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamicx.template.p1454db.DXDataBaseEntry;

/* JADX INFO: loaded from: classes6.dex */
@DXDataBaseEntry.Table("template_info")
@Keep
class DXFileDataBaseEntry extends DXDataBaseEntry {
    static final DXDataBaseEntrySchema SCHEMA = new DXDataBaseEntrySchema(DXFileDataBaseEntry.class);

    @DXDataBaseEntry.Column(indexed = true, notNull = true, primaryKey = true, value = Columns.BIZ_TYPE)
    public String bizType;

    @DXDataBaseEntry.Column(Columns.EXTRA_1)
    public String extra1;

    @DXDataBaseEntry.Column(Columns.EXTRA_2)
    public String extra2;

    @DXDataBaseEntry.Column(Columns.EXTRA_3)
    public String extra3;

    @DXDataBaseEntry.Column(Columns.EXTRA_4)
    public String extra4;

    @DXDataBaseEntry.Column(Columns.EXTRA_5)
    public String extra5;

    @DXDataBaseEntry.Column(Columns.EXTRA_6)
    public String extra6;

    @DXDataBaseEntry.Column(Columns.EXTRA_7)
    public String extra7;

    @DXDataBaseEntry.Column(Columns.EXTRA_8)
    public String extra8;

    @DXDataBaseEntry.Column(notNull = true, value = Columns.MAIN_PATH)
    public String mainPath;

    @DXDataBaseEntry.Column(indexed = true, notNull = true, primaryKey = true, value = "name")
    public String name;

    @DXDataBaseEntry.Column(Columns.STYLE_FILES)
    public String styleFiles;

    @DXDataBaseEntry.Column("url")
    public String url;

    @DXDataBaseEntry.Column(notNull = true, primaryKey = true, value = "version")
    public long version;

    public interface Columns extends DXDataBaseEntry.Columns {
        public static final String BIZ_TYPE = "biz_type";
        public static final String EXTRA_1 = "extra_1";
        public static final String EXTRA_2 = "extra_2";
        public static final String EXTRA_3 = "extra_3";
        public static final String EXTRA_4 = "extra_4";
        public static final String EXTRA_5 = "extra_5";
        public static final String EXTRA_6 = "extra_6";
        public static final String EXTRA_7 = "extra_7";
        public static final String EXTRA_8 = "extra_8";
        public static final String MAIN_PATH = "main_path";
        public static final String NAME = "name";
        public static final String STYLE_FILES = "style_files";
        public static final String URL = "url";
        public static final String VERSION = "version";
    }

    public String toString() {
        return "DXFileDataBaseEntry{bizType='" + this.bizType + DinamicTokenizer.TokenSQ + ", name='" + this.name + DinamicTokenizer.TokenSQ + ", version=" + this.version + ", mainPath='" + this.mainPath + DinamicTokenizer.TokenSQ + ", styleFiles='" + this.styleFiles + DinamicTokenizer.TokenSQ + ", url='" + this.url + DinamicTokenizer.TokenSQ + ", extra1='" + this.extra1 + DinamicTokenizer.TokenSQ + ", extra2='" + this.extra2 + DinamicTokenizer.TokenSQ + ", extra3='" + this.extra3 + DinamicTokenizer.TokenSQ + ", extra4='" + this.extra4 + DinamicTokenizer.TokenSQ + ", extra5='" + this.extra5 + DinamicTokenizer.TokenSQ + ", extra6='" + this.extra6 + DinamicTokenizer.TokenSQ + ", extra7='" + this.extra7 + DinamicTokenizer.TokenSQ + ", extra8='" + this.extra8 + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}
