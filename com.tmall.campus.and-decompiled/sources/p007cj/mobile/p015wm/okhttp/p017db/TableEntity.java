package p007cj.mobile.p015wm.okhttp.p017db;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.List;
import p007cj.mobile.p015wm.dexc;

/* JADX INFO: loaded from: classes.dex */
public class TableEntity {
    public List<ColumnEntity> list = new ArrayList();
    public String tableName;

    public TableEntity(String str) {
        this.tableName = str;
    }

    public TableEntity addColumn(ColumnEntity columnEntity) {
        this.list.add(columnEntity);
        return this;
    }

    public String buildTableString() {
        String strDexa;
        StringBuilder sb = new StringBuilder(dexc.dexa("DSFBUF!UBCMF!JG!OPU!FYJTUT!"));
        sb.append(this.tableName);
        sb.append(DinamicTokenizer.TokenLPR);
        for (ColumnEntity columnEntity : this.list) {
            if (columnEntity.compositePrimaryKey != null) {
                sb.append(dexc.dexa("QSJNBSZ!LFZ!)"));
                for (String str : columnEntity.compositePrimaryKey) {
                    sb.append(str);
                    sb.append(dexc.dexa("-"));
                }
                sb.deleteCharAt(sb.length() - 1);
                strDexa = dexc.dexa(AtomString.ATOM__star_);
            } else {
                sb.append(columnEntity.columnName);
                sb.append(TextNode.PADDING_TEXT);
                sb.append(columnEntity.columnType);
                if (columnEntity.isNotNull) {
                    sb.append(dexc.dexa("!OPU!OVMM"));
                }
                if (columnEntity.isPrimary) {
                    sb.append(dexc.dexa("!QSJNBSZ!LFZ"));
                }
                if (columnEntity.isAutoincrement) {
                    sb.append(dexc.dexa("!BVUPJODSFNFOU"));
                }
                strDexa = dexc.dexa("-");
            }
            sb.append(strDexa);
        }
        if (sb.toString().endsWith(dexc.dexa("-"))) {
            sb.deleteCharAt(sb.length() - 1);
        }
        sb.append(DinamicTokenizer.TokenRPR);
        return sb.toString();
    }

    public int getColumnCount() {
        return this.list.size();
    }

    public int getColumnIndex(String str) {
        int columnCount = getColumnCount();
        for (int i = 0; i < columnCount; i++) {
            if (this.list.get(i).columnName.equals(str)) {
                return i;
            }
        }
        return -1;
    }

    public String getColumnName(int i) {
        return this.list.get(i).columnName;
    }
}
