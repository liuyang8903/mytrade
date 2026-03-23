package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ic2 implements fc2, ci {
    private final String a;
    private final oc2 b;
    private final int c;
    private final List d;
    private final Set e;
    private final String[] f;
    private final fc2[] g;
    private final List[] h;
    private final boolean[] i;
    private final Map j;
    private final fc2[] k;
    private final t51 l;

    public ic2(String str, oc2 oc2Var, int i, List list, h00 h00Var) {
        v11.e(str, "serialName");
        v11.e(oc2Var, "kind");
        v11.e(list, "typeParameters");
        v11.e(h00Var, "builder");
        this.a = str;
        this.b = oc2Var;
        this.c = i;
        this.d = h00Var.c();
        this.e = j10.m0(h00Var.f());
        String[] strArr = (String[]) h00Var.f().toArray(new String[0]);
        this.f = strArr;
        this.g = mu1.b(h00Var.e());
        this.h = (List[]) h00Var.d().toArray(new List[0]);
        this.i = j10.j0(h00Var.g());
        Iterable<my0> g0 = i8.g0(strArr);
        ArrayList arrayList = new ArrayList(j10.q(g0, 10));
        for (my0 my0Var : g0) {
            arrayList.add(ms2.a(my0Var.b(), Integer.valueOf(my0Var.a())));
        }
        this.j = dc1.m(arrayList);
        this.k = mu1.b(list);
        this.l = w51.a(new jr0() { // from class: gc2
            @Override // defpackage.jr0
            public final Object b() {
                int j;
                j = ic2.j(ic2.this);
                return Integer.valueOf(j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int j(ic2 ic2Var) {
        return tu1.a(ic2Var, ic2Var.k);
    }

    private final int k() {
        return ((Number) this.l.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence l(ic2 ic2Var, int i) {
        return ic2Var.e(i) + ": " + ic2Var.f(i).a();
    }

    @Override // defpackage.fc2
    public String a() {
        return this.a;
    }

    @Override // defpackage.ci
    public Set b() {
        return this.e;
    }

    @Override // defpackage.fc2
    public oc2 c() {
        return this.b;
    }

    @Override // defpackage.fc2
    public int d() {
        return this.c;
    }

    @Override // defpackage.fc2
    public String e(int i) {
        return this.f[i];
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ic2)) {
            return false;
        }
        fc2 fc2Var = (fc2) obj;
        if (!v11.a(a(), fc2Var.a()) || !Arrays.equals(this.k, ((ic2) obj).k) || d() != fc2Var.d()) {
            return false;
        }
        int d = d();
        for (int i = 0; i < d; i++) {
            if (!v11.a(f(i).a(), fc2Var.f(i).a()) || !v11.a(f(i).c(), fc2Var.f(i).c())) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.fc2
    public fc2 f(int i) {
        return this.g[i];
    }

    @Override // defpackage.fc2
    public boolean g(int i) {
        return this.i[i];
    }

    public int hashCode() {
        return k();
    }

    public String toString() {
        return j10.X(z22.i(0, d()), ", ", a() + '(', ")", 0, null, new lr0() { // from class: hc2
            @Override // defpackage.lr0
            public final Object g(Object obj) {
                CharSequence l;
                l = ic2.l(ic2.this, ((Integer) obj).intValue());
                return l;
            }
        }, 24, null);
    }
}
