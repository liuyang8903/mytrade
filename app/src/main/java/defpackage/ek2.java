package defpackage;

import defpackage.py2;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class ek2 {
    private static final String[] a = {"tokenize=", "compress=", "content=", "languageid=", "matchinfo=", "notindexed=", "order=", "prefix=", "uncompress="};

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return m30.a((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return m30.a((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
        }
    }

    public static final int a(String str) {
        if (str == null) {
            return 5;
        }
        String upperCase = str.toUpperCase(Locale.ROOT);
        k61.d(upperCase, "toUpperCase(...)");
        if (vu2.M(upperCase, "INT", false, 2, null)) {
            return 3;
        }
        if (vu2.M(upperCase, "CHAR", false, 2, null) || vu2.M(upperCase, "CLOB", false, 2, null) || vu2.M(upperCase, "TEXT", false, 2, null)) {
            return 2;
        }
        if (vu2.M(upperCase, "BLOB", false, 2, null)) {
            return 5;
        }
        return (vu2.M(upperCase, "REAL", false, 2, null) || vu2.M(upperCase, "FLOA", false, 2, null) || vu2.M(upperCase, "DOUB", false, 2, null)) ? 4 : 1;
    }

    private static final Map b(vg2 vg2Var, String str) {
        ci2 l0 = vg2Var.l0("PRAGMA table_info(`" + str + "`)");
        try {
            if (!l0.k0()) {
                Map h = lh1.h();
                q9.a(l0, null);
                return h;
            }
            int a2 = di2.a(l0, "name");
            int a3 = di2.a(l0, "type");
            int a4 = di2.a(l0, "notnull");
            int a5 = di2.a(l0, "pk");
            int a6 = di2.a(l0, "dflt_value");
            Map c = lh1.c();
            do {
                String Q = l0.Q(a2);
                c.put(Q, new py2.a(Q, l0.Q(a3), l0.getLong(a4) != 0, (int) l0.getLong(a5), l0.isNull(a6) ? null : l0.Q(a6), 2));
            } while (l0.k0());
            Map b2 = lh1.b(c);
            q9.a(l0, null);
            return b2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                q9.a(l0, th);
                throw th2;
            }
        }
    }

    private static final List c(ci2 ci2Var) {
        int a2 = di2.a(ci2Var, "id");
        int a3 = di2.a(ci2Var, "seq");
        int a4 = di2.a(ci2Var, "from");
        int a5 = di2.a(ci2Var, "to");
        List c = j20.c();
        while (ci2Var.k0()) {
            c.add(new gt0((int) ci2Var.getLong(a2), (int) ci2Var.getLong(a3), ci2Var.Q(a4), ci2Var.Q(a5)));
        }
        return j20.n0(j20.a(c));
    }

    private static final Set d(vg2 vg2Var, String str) {
        ci2 l0 = vg2Var.l0("PRAGMA foreign_key_list(`" + str + "`)");
        try {
            int a2 = di2.a(l0, "id");
            int a3 = di2.a(l0, "seq");
            int a4 = di2.a(l0, "table");
            int a5 = di2.a(l0, "on_delete");
            int a6 = di2.a(l0, "on_update");
            List c = c(l0);
            l0.reset();
            Set b2 = uo2.b();
            while (l0.k0()) {
                if (l0.getLong(a3) == 0) {
                    int i = (int) l0.getLong(a2);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj : c) {
                        if (((gt0) obj).f() == i) {
                            arrayList3.add(obj);
                        }
                    }
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj2 = arrayList3.get(i2);
                        i2++;
                        gt0 gt0Var = (gt0) obj2;
                        arrayList.add(gt0Var.e());
                        arrayList2.add(gt0Var.g());
                    }
                    b2.add(new py2.c(l0.Q(a4), l0.Q(a5), l0.Q(a6), arrayList, arrayList2));
                }
            }
            Set a7 = uo2.a(b2);
            q9.a(l0, null);
            return a7;
        } finally {
        }
    }

    private static final py2.d e(vg2 vg2Var, String str, boolean z) {
        ci2 l0 = vg2Var.l0("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int a2 = di2.a(l0, "seqno");
            int a3 = di2.a(l0, "cid");
            int a4 = di2.a(l0, "name");
            int a5 = di2.a(l0, "desc");
            if (a2 != -1 && a3 != -1 && a4 != -1 && a5 != -1) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                while (l0.k0()) {
                    if (((int) l0.getLong(a3)) >= 0) {
                        int i = (int) l0.getLong(a2);
                        String Q = l0.Q(a4);
                        String str2 = l0.getLong(a5) > 0 ? "DESC" : "ASC";
                        linkedHashMap.put(Integer.valueOf(i), Q);
                        linkedHashMap2.put(Integer.valueOf(i), str2);
                    }
                }
                List o0 = j20.o0(linkedHashMap.entrySet(), new a());
                ArrayList arrayList = new ArrayList(j20.t(o0, 10));
                Iterator it = o0.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((Map.Entry) it.next()).getValue());
                }
                List v0 = j20.v0(arrayList);
                List o02 = j20.o0(linkedHashMap2.entrySet(), new b());
                ArrayList arrayList2 = new ArrayList(j20.t(o02, 10));
                Iterator it2 = o02.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((String) ((Map.Entry) it2.next()).getValue());
                }
                py2.d dVar = new py2.d(str, z, v0, j20.v0(arrayList2));
                q9.a(l0, null);
                return dVar;
            }
            q9.a(l0, null);
            return null;
        } finally {
        }
    }

    private static final Set f(vg2 vg2Var, String str) {
        ci2 l0 = vg2Var.l0("PRAGMA index_list(`" + str + "`)");
        try {
            int a2 = di2.a(l0, "name");
            int a3 = di2.a(l0, "origin");
            int a4 = di2.a(l0, "unique");
            if (a2 != -1 && a3 != -1 && a4 != -1) {
                Set b2 = uo2.b();
                while (l0.k0()) {
                    if (k61.a("c", l0.Q(a3))) {
                        py2.d e = e(vg2Var, l0.Q(a2), l0.getLong(a4) == 1);
                        if (e == null) {
                            q9.a(l0, null);
                            return null;
                        }
                        b2.add(e);
                    }
                }
                Set a5 = uo2.a(b2);
                q9.a(l0, null);
                return a5;
            }
            q9.a(l0, null);
            return null;
        } finally {
        }
    }

    public static final py2 g(vg2 vg2Var, String str) {
        k61.e(vg2Var, "connection");
        k61.e(str, "tableName");
        return new py2(str, b(vg2Var, str), d(vg2Var, str), f(vg2Var, str));
    }
}
