package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class jn2 implements gn2, si {
    private final String a;
    private final pn2 b;
    private final int c;
    private final List d;
    private final Set e;
    private final String[] f;
    private final gn2[] g;
    private final List[] h;
    private final boolean[] i;
    private final Map j;
    private final gn2[] k;
    private final ra1 l;

    public jn2(String str, pn2 pn2Var, int i, List list, a10 a10Var) {
        k61.e(str, "serialName");
        k61.e(pn2Var, "kind");
        k61.e(list, "typeParameters");
        k61.e(a10Var, "builder");
        this.a = str;
        this.b = pn2Var;
        this.c = i;
        this.d = a10Var.c();
        this.e = j20.t0(a10Var.f());
        String[] strArr = (String[]) a10Var.f().toArray(new String[0]);
        this.f = strArr;
        this.g = r22.b(a10Var.e());
        this.h = (List[]) a10Var.d().toArray(new List[0]);
        this.i = j20.q0(a10Var.g());
        Iterable<v21> q0 = f8.q0(strArr);
        ArrayList arrayList = new ArrayList(j20.t(q0, 10));
        for (v21 v21Var : q0) {
            arrayList.add(f53.a(v21Var.b(), Integer.valueOf(v21Var.a())));
        }
        this.j = lh1.o(arrayList);
        this.k = r22.b(list);
        this.l = va1.a(new lv0() { // from class: hn2
            @Override // defpackage.lv0
            public final Object invoke() {
                int j;
                j = jn2.j(jn2.this);
                return Integer.valueOf(j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int j(jn2 jn2Var) {
        return y22.a(jn2Var, jn2Var.k);
    }

    private final int k() {
        return ((Number) this.l.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence l(jn2 jn2Var, int i) {
        return jn2Var.e(i) + ": " + jn2Var.f(i).a();
    }

    @Override // defpackage.gn2
    public String a() {
        return this.a;
    }

    @Override // defpackage.si
    public Set b() {
        return this.e;
    }

    @Override // defpackage.gn2
    public pn2 c() {
        return this.b;
    }

    @Override // defpackage.gn2
    public int d() {
        return this.c;
    }

    @Override // defpackage.gn2
    public String e(int i) {
        return this.f[i];
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jn2)) {
            return false;
        }
        gn2 gn2Var = (gn2) obj;
        if (!k61.a(a(), gn2Var.a()) || !Arrays.equals(this.k, ((jn2) obj).k) || d() != gn2Var.d()) {
            return false;
        }
        int d = d();
        for (int i = 0; i < d; i++) {
            if (!k61.a(f(i).a(), gn2Var.f(i).a()) || !k61.a(f(i).c(), gn2Var.f(i).c())) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.gn2
    public gn2 f(int i) {
        return this.g[i];
    }

    @Override // defpackage.gn2
    public boolean g(int i) {
        return this.i[i];
    }

    public int hashCode() {
        return k();
    }

    public String toString() {
        return j20.c0(jc2.j(0, d()), ", ", a() + '(', ")", 0, null, new nv0() { // from class: in2
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                CharSequence l;
                l = jn2.l(jn2.this, ((Integer) obj).intValue());
                return l;
            }
        }, 24, null);
    }
}
