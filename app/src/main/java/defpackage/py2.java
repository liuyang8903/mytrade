package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class py2 {
    public static final b e = new b(null);
    public final String a;
    public final Map b;
    public final Set c;
    public final Set d;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public static final C0162a h = new C0162a(null);
        public final String a;
        public final String b;
        public final boolean c;
        public final int d;
        public final String e;
        public final int f;
        public final int g;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: py2$a$a, reason: collision with other inner class name */
        public static final class C0162a {
            public /* synthetic */ C0162a(qc0 qc0Var) {
                this();
            }

            private C0162a() {
            }
        }

        public a(String str, String str2, boolean z, int i, String str3, int i2) {
            k61.e(str, "name");
            k61.e(str2, "type");
            this.a = str;
            this.b = str2;
            this.c = z;
            this.d = i;
            this.e = str3;
            this.f = i2;
            this.g = ek2.a(str2);
        }

        public final boolean a() {
            return this.d > 0;
        }

        public boolean equals(Object obj) {
            return qy2.c(this, obj);
        }

        public int hashCode() {
            return qy2.h(this);
        }

        public String toString() {
            return qy2.n(this);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b {
        public /* synthetic */ b(qc0 qc0Var) {
            this();
        }

        public final py2 a(vg2 vg2Var, String str) {
            k61.e(vg2Var, "connection");
            k61.e(str, "tableName");
            return ek2.g(vg2Var, str);
        }

        private b() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class c {
        public final String a;
        public final String b;
        public final String c;
        public final List d;
        public final List e;

        public c(String str, String str2, String str3, List list, List list2) {
            k61.e(str, "referenceTable");
            k61.e(str2, "onDelete");
            k61.e(str3, "onUpdate");
            k61.e(list, "columnNames");
            k61.e(list2, "referenceColumnNames");
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = list;
            this.e = list2;
        }

        public boolean equals(Object obj) {
            return qy2.d(this, obj);
        }

        public int hashCode() {
            return qy2.i(this);
        }

        public String toString() {
            return qy2.o(this);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class d {
        public static final a e = new a(null);
        public final String a;
        public final boolean b;
        public final List c;
        public List d;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        public static final class a {
            public /* synthetic */ a(qc0 qc0Var) {
                this();
            }

            private a() {
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, java.util.Collection, java.util.List] */
        /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
        public d(String str, boolean z, List list, List list2) {
            k61.e(str, "name");
            k61.e(list, "columns");
            k61.e(list2, "orders");
            this.a = str;
            this.b = z;
            this.c = list;
            this.d = list2;
            if (list2.isEmpty()) {
                int size = list.size();
                list2 = new ArrayList(size);
                for (int i = 0; i < size; i++) {
                    list2.add("ASC");
                }
            }
            this.d = list2;
        }

        public boolean equals(Object obj) {
            return qy2.e(this, obj);
        }

        public int hashCode() {
            return qy2.j(this);
        }

        public String toString() {
            return qy2.p(this);
        }
    }

    public py2(String str, Map map, Set set, Set set2) {
        k61.e(str, "name");
        k61.e(map, "columns");
        k61.e(set, "foreignKeys");
        this.a = str;
        this.b = map;
        this.c = set;
        this.d = set2;
    }

    public boolean equals(Object obj) {
        return qy2.f(this, obj);
    }

    public int hashCode() {
        return qy2.k(this);
    }

    public String toString() {
        return qy2.q(this);
    }
}
