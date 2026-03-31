package defpackage;

import defpackage.py2;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class qy2 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return m30.a(((py2.a) obj).a, ((py2.a) obj2).a);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return m30.a(((py2.d) obj).a, ((py2.d) obj2).a);
        }
    }

    private static final boolean a(String str) {
        if (str.length() == 0) {
            return false;
        }
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < str.length()) {
            char charAt = str.charAt(i);
            int i4 = i3 + 1;
            if (i3 == 0 && charAt != '(') {
                return false;
            }
            if (charAt == '(') {
                i2++;
            } else if (charAt == ')' && i2 - 1 == 0 && i3 != str.length() - 1) {
                return false;
            }
            i++;
            i3 = i4;
        }
        return i2 == 0;
    }

    public static final boolean b(String str, String str2) {
        k61.e(str, "current");
        if (k61.a(str, str2)) {
            return true;
        }
        if (!a(str)) {
            return false;
        }
        String substring = str.substring(1, str.length() - 1);
        k61.d(substring, "substring(...)");
        return k61.a(vu2.v0(substring).toString(), str2);
    }

    public static final boolean c(py2.a aVar, Object obj) {
        k61.e(aVar, "<this>");
        if (aVar == obj) {
            return true;
        }
        if (!(obj instanceof py2.a)) {
            return false;
        }
        py2.a aVar2 = (py2.a) obj;
        if (aVar.a() != aVar2.a() || !k61.a(aVar.a, aVar2.a) || aVar.c != aVar2.c) {
            return false;
        }
        String str = aVar.e;
        String str2 = aVar2.e;
        if (aVar.f == 1 && aVar2.f == 2 && str != null && !b(str, str2)) {
            return false;
        }
        if (aVar.f == 2 && aVar2.f == 1 && str2 != null && !b(str2, str)) {
            return false;
        }
        int i = aVar.f;
        return (i == 0 || i != aVar2.f || (str == null ? str2 == null : b(str, str2))) && aVar.g == aVar2.g;
    }

    public static final boolean d(py2.c cVar, Object obj) {
        k61.e(cVar, "<this>");
        if (cVar == obj) {
            return true;
        }
        if (!(obj instanceof py2.c)) {
            return false;
        }
        py2.c cVar2 = (py2.c) obj;
        if (k61.a(cVar.a, cVar2.a) && k61.a(cVar.b, cVar2.b) && k61.a(cVar.c, cVar2.c) && k61.a(cVar.d, cVar2.d)) {
            return k61.a(cVar.e, cVar2.e);
        }
        return false;
    }

    public static final boolean e(py2.d dVar, Object obj) {
        k61.e(dVar, "<this>");
        if (dVar == obj) {
            return true;
        }
        if (!(obj instanceof py2.d)) {
            return false;
        }
        py2.d dVar2 = (py2.d) obj;
        if (dVar.b == dVar2.b && k61.a(dVar.c, dVar2.c) && k61.a(dVar.d, dVar2.d)) {
            return vu2.H(dVar.a, "index_", false, 2, null) ? vu2.H(dVar2.a, "index_", false, 2, null) : k61.a(dVar.a, dVar2.a);
        }
        return false;
    }

    public static final boolean f(py2 py2Var, Object obj) {
        Set set;
        k61.e(py2Var, "<this>");
        if (py2Var == obj) {
            return true;
        }
        if (!(obj instanceof py2)) {
            return false;
        }
        py2 py2Var2 = (py2) obj;
        if (!k61.a(py2Var.a, py2Var2.a) || !k61.a(py2Var.b, py2Var2.b) || !k61.a(py2Var.c, py2Var2.c)) {
            return false;
        }
        Set set2 = py2Var.d;
        if (set2 == null || (set = py2Var2.d) == null) {
            return true;
        }
        return k61.a(set2, set);
    }

    public static final String g(Collection collection) {
        k61.e(collection, "collection");
        if (collection.isEmpty()) {
            return " }";
        }
        return vu2.j(j20.c0(collection, ",\n", "\n", "\n", 0, null, null, 56, null), null, 1, null) + "},";
    }

    public static final int h(py2.a aVar) {
        k61.e(aVar, "<this>");
        return (((((aVar.a.hashCode() * 31) + aVar.g) * 31) + (aVar.c ? 1231 : 1237)) * 31) + aVar.d;
    }

    public static final int i(py2.c cVar) {
        k61.e(cVar, "<this>");
        return (((((((cVar.a.hashCode() * 31) + cVar.b.hashCode()) * 31) + cVar.c.hashCode()) * 31) + cVar.d.hashCode()) * 31) + cVar.e.hashCode();
    }

    public static final int j(py2.d dVar) {
        k61.e(dVar, "<this>");
        return ((((((vu2.H(dVar.a, "index_", false, 2, null) ? -1184239155 : dVar.a.hashCode()) * 31) + (dVar.b ? 1 : 0)) * 31) + dVar.c.hashCode()) * 31) + dVar.d.hashCode();
    }

    public static final int k(py2 py2Var) {
        k61.e(py2Var, "<this>");
        return (((py2Var.a.hashCode() * 31) + py2Var.b.hashCode()) * 31) + py2Var.c.hashCode();
    }

    private static final void l(Collection collection) {
        vu2.j(j20.c0(collection, ",", null, null, 0, null, null, 62, null), null, 1, null);
        vu2.j(" }", null, 1, null);
    }

    private static final void m(Collection collection) {
        vu2.j(j20.c0(collection, ",", null, null, 0, null, null, 62, null), null, 1, null);
        vu2.j("},", null, 1, null);
    }

    public static final String n(py2.a aVar) {
        k61.e(aVar, "<this>");
        StringBuilder sb = new StringBuilder();
        sb.append("\n            |Column {\n            |   name = '");
        sb.append(aVar.a);
        sb.append("',\n            |   type = '");
        sb.append(aVar.b);
        sb.append("',\n            |   affinity = '");
        sb.append(aVar.g);
        sb.append("',\n            |   notNull = '");
        sb.append(aVar.c);
        sb.append("',\n            |   primaryKeyPosition = '");
        sb.append(aVar.d);
        sb.append("',\n            |   defaultValue = '");
        String str = aVar.e;
        if (str == null) {
            str = "undefined";
        }
        sb.append(str);
        sb.append("'\n            |}\n        ");
        return vu2.j(vu2.p(sb.toString(), null, 1, null), null, 1, null);
    }

    public static final String o(py2.c cVar) {
        k61.e(cVar, "<this>");
        StringBuilder sb = new StringBuilder();
        sb.append("\n            |ForeignKey {\n            |   referenceTable = '");
        sb.append(cVar.a);
        sb.append("',\n            |   onDelete = '");
        sb.append(cVar.b);
        sb.append("',\n            |   onUpdate = '");
        sb.append(cVar.c);
        sb.append("',\n            |   columnNames = {");
        m(j20.n0(cVar.d));
        b83 b83Var = b83.a;
        sb.append(b83Var);
        sb.append("\n            |   referenceColumnNames = {");
        l(j20.n0(cVar.e));
        sb.append(b83Var);
        sb.append("\n            |}\n        ");
        return vu2.j(vu2.p(sb.toString(), null, 1, null), null, 1, null);
    }

    public static final String p(py2.d dVar) {
        k61.e(dVar, "<this>");
        StringBuilder sb = new StringBuilder();
        sb.append("\n            |Index {\n            |   name = '");
        sb.append(dVar.a);
        sb.append("',\n            |   unique = '");
        sb.append(dVar.b);
        sb.append("',\n            |   columns = {");
        m(dVar.c);
        b83 b83Var = b83.a;
        sb.append(b83Var);
        sb.append("\n            |   orders = {");
        l(dVar.d);
        sb.append(b83Var);
        sb.append("\n            |}\n        ");
        return vu2.j(vu2.p(sb.toString(), null, 1, null), null, 1, null);
    }

    public static final String q(py2 py2Var) {
        List j;
        k61.e(py2Var, "<this>");
        StringBuilder sb = new StringBuilder();
        sb.append("\n            |TableInfo {\n            |    name = '");
        sb.append(py2Var.a);
        sb.append("',\n            |    columns = {");
        sb.append(g(j20.o0(py2Var.b.values(), new a())));
        sb.append("\n            |    foreignKeys = {");
        sb.append(g(py2Var.c));
        sb.append("\n            |    indices = {");
        Set set = py2Var.d;
        if (set == null || (j = j20.o0(set, new b())) == null) {
            j = j20.j();
        }
        sb.append(g(j));
        sb.append("\n            |}\n        ");
        return vu2.p(sb.toString(), null, 1, null);
    }
}
