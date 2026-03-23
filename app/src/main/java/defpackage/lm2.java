package defpackage;

import android.database.Cursor;
import defpackage.km2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class lm2 {
    private static final Map a(hk2 hk2Var, String str) {
        Cursor J = hk2Var.J("PRAGMA table_info(`" + str + "`)");
        try {
            if (J.getColumnCount() <= 0) {
                Map h = dc1.h();
                v00.a(J, null);
                return h;
            }
            int columnIndex = J.getColumnIndex("name");
            int columnIndex2 = J.getColumnIndex("type");
            int columnIndex3 = J.getColumnIndex("notnull");
            int columnIndex4 = J.getColumnIndex("pk");
            int columnIndex5 = J.getColumnIndex("dflt_value");
            Map c = dc1.c();
            while (J.moveToNext()) {
                String string = J.getString(columnIndex);
                String string2 = J.getString(columnIndex2);
                boolean z = J.getInt(columnIndex3) != 0;
                int i = J.getInt(columnIndex4);
                String string3 = J.getString(columnIndex5);
                v11.d(string, "name");
                v11.d(string2, "type");
                c.put(string, new km2.a(string, string2, z, i, string3, 2));
            }
            Map b = dc1.b(c);
            v00.a(J, null);
            return b;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                v00.a(J, th);
                throw th2;
            }
        }
    }

    private static final List b(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex("id");
        int columnIndex2 = cursor.getColumnIndex("seq");
        int columnIndex3 = cursor.getColumnIndex("from");
        int columnIndex4 = cursor.getColumnIndex("to");
        List c = j10.c();
        while (cursor.moveToNext()) {
            int i = cursor.getInt(columnIndex);
            int i2 = cursor.getInt(columnIndex2);
            String string = cursor.getString(columnIndex3);
            v11.d(string, "cursor.getString(fromColumnIndex)");
            String string2 = cursor.getString(columnIndex4);
            v11.d(string2, "cursor.getString(toColumnIndex)");
            c.add(new km2.d(i, i2, string, string2));
        }
        return j10.h0(j10.a(c));
    }

    private static final Set c(hk2 hk2Var, String str) {
        Cursor J = hk2Var.J("PRAGMA foreign_key_list(`" + str + "`)");
        try {
            int columnIndex = J.getColumnIndex("id");
            int columnIndex2 = J.getColumnIndex("seq");
            int columnIndex3 = J.getColumnIndex("table");
            int columnIndex4 = J.getColumnIndex("on_delete");
            int columnIndex5 = J.getColumnIndex("on_update");
            List b = b(J);
            J.moveToPosition(-1);
            Set b2 = sd2.b();
            while (J.moveToNext()) {
                if (J.getInt(columnIndex2) == 0) {
                    int i = J.getInt(columnIndex);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj : b) {
                        if (((km2.d) obj).c() == i) {
                            arrayList3.add(obj);
                        }
                    }
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj2 = arrayList3.get(i2);
                        i2++;
                        km2.d dVar = (km2.d) obj2;
                        arrayList.add(dVar.b());
                        arrayList2.add(dVar.d());
                    }
                    String string = J.getString(columnIndex3);
                    v11.d(string, "cursor.getString(tableColumnIndex)");
                    String string2 = J.getString(columnIndex4);
                    v11.d(string2, "cursor.getString(onDeleteColumnIndex)");
                    String string3 = J.getString(columnIndex5);
                    v11.d(string3, "cursor.getString(onUpdateColumnIndex)");
                    b2.add(new km2.c(string, string2, string3, arrayList, arrayList2));
                }
            }
            Set a = sd2.a(b2);
            v00.a(J, null);
            return a;
        } finally {
        }
    }

    private static final km2.e d(hk2 hk2Var, String str, boolean z) {
        Cursor J = hk2Var.J("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int columnIndex = J.getColumnIndex("seqno");
            int columnIndex2 = J.getColumnIndex("cid");
            int columnIndex3 = J.getColumnIndex("name");
            int columnIndex4 = J.getColumnIndex("desc");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1 && columnIndex4 != -1) {
                TreeMap treeMap = new TreeMap();
                TreeMap treeMap2 = new TreeMap();
                while (J.moveToNext()) {
                    if (J.getInt(columnIndex2) >= 0) {
                        int i = J.getInt(columnIndex);
                        String string = J.getString(columnIndex3);
                        String str2 = J.getInt(columnIndex4) > 0 ? "DESC" : "ASC";
                        Integer valueOf = Integer.valueOf(i);
                        v11.d(string, "columnName");
                        treeMap.put(valueOf, string);
                        treeMap2.put(Integer.valueOf(i), str2);
                    }
                }
                Collection values = treeMap.values();
                v11.d(values, "columnsMap.values");
                List o0 = j10.o0(values);
                Collection values2 = treeMap2.values();
                v11.d(values2, "ordersMap.values");
                km2.e eVar = new km2.e(str, z, o0, j10.o0(values2));
                v00.a(J, null);
                return eVar;
            }
            v00.a(J, null);
            return null;
        } finally {
        }
    }

    private static final Set e(hk2 hk2Var, String str) {
        Cursor J = hk2Var.J("PRAGMA index_list(`" + str + "`)");
        try {
            int columnIndex = J.getColumnIndex("name");
            int columnIndex2 = J.getColumnIndex("origin");
            int columnIndex3 = J.getColumnIndex("unique");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1) {
                Set b = sd2.b();
                while (J.moveToNext()) {
                    if (v11.a("c", J.getString(columnIndex2))) {
                        String string = J.getString(columnIndex);
                        boolean z = true;
                        if (J.getInt(columnIndex3) != 1) {
                            z = false;
                        }
                        v11.d(string, "name");
                        km2.e d = d(hk2Var, string, z);
                        if (d == null) {
                            v00.a(J, null);
                            return null;
                        }
                        b.add(d);
                    }
                }
                Set a = sd2.a(b);
                v00.a(J, null);
                return a;
            }
            v00.a(J, null);
            return null;
        } finally {
        }
    }

    public static final km2 f(hk2 hk2Var, String str) {
        v11.e(hk2Var, "database");
        v11.e(str, "tableName");
        return new km2(str, a(hk2Var, str), c(hk2Var, str), e(hk2Var, str));
    }
}
