package defpackage;

import defpackage.oj2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class su1 implements fc2, ci {
    private final String a;
    private final ys0 b;
    private final int c;
    private int d;
    private final String[] e;
    private final List[] f;
    private final boolean[] g;
    private Map h;
    private final t51 i;
    private final t51 j;
    private final t51 k;

    public su1(String str, ys0 ys0Var, int i) {
        v11.e(str, "serialName");
        this.a = str;
        this.b = ys0Var;
        this.c = i;
        this.d = -1;
        String[] strArr = new String[i];
        for (int i2 = 0; i2 < i; i2++) {
            strArr[i2] = "[UNINITIALIZED]";
        }
        this.e = strArr;
        int i3 = this.c;
        this.f = new List[i3];
        this.g = new boolean[i3];
        this.h = dc1.h();
        b61 b61Var = b61.n;
        this.i = w51.b(b61Var, new jr0() { // from class: pu1
            @Override // defpackage.jr0
            public final Object b() {
                m41[] p;
                p = su1.p(su1.this);
                return p;
            }
        });
        this.j = w51.b(b61Var, new jr0() { // from class: qu1
            @Override // defpackage.jr0
            public final Object b() {
                fc2[] u;
                u = su1.u(su1.this);
                return u;
            }
        });
        this.k = w51.b(b61Var, new jr0() { // from class: ru1
            @Override // defpackage.jr0
            public final Object b() {
                int l;
                l = su1.l(su1.this);
                return Integer.valueOf(l);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int l(su1 su1Var) {
        return tu1.a(su1Var, su1Var.r());
    }

    public static /* synthetic */ void n(su1 su1Var, String str, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addElement");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        su1Var.m(str, z);
    }

    private final Map o() {
        HashMap hashMap = new HashMap();
        int length = this.e.length;
        for (int i = 0; i < length; i++) {
            hashMap.put(this.e[i], Integer.valueOf(i));
        }
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m41[] p(su1 su1Var) {
        m41[] d;
        ys0 ys0Var = su1Var.b;
        return (ys0Var == null || (d = ys0Var.d()) == null) ? uu1.a : d;
    }

    private final m41[] q() {
        return (m41[]) this.i.getValue();
    }

    private final int s() {
        return ((Number) this.k.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence t(su1 su1Var, int i) {
        return su1Var.e(i) + ": " + su1Var.f(i).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final fc2[] u(su1 su1Var) {
        ArrayList arrayList;
        m41[] b;
        ys0 ys0Var = su1Var.b;
        if (ys0Var == null || (b = ys0Var.b()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(b.length);
            for (m41 m41Var : b) {
                arrayList.add(m41Var.a());
            }
        }
        return mu1.b(arrayList);
    }

    @Override // defpackage.fc2
    public String a() {
        return this.a;
    }

    @Override // defpackage.ci
    public Set b() {
        return this.h.keySet();
    }

    @Override // defpackage.fc2
    public oc2 c() {
        return oj2.a.a;
    }

    @Override // defpackage.fc2
    public final int d() {
        return this.c;
    }

    @Override // defpackage.fc2
    public String e(int i) {
        return this.e[i];
    }

    @Override // defpackage.fc2
    public fc2 f(int i) {
        return q()[i].a();
    }

    @Override // defpackage.fc2
    public boolean g(int i) {
        return this.g[i];
    }

    public int hashCode() {
        return s();
    }

    public final void m(String str, boolean z) {
        v11.e(str, "name");
        String[] strArr = this.e;
        int i = this.d + 1;
        this.d = i;
        strArr[i] = str;
        this.g[i] = z;
        this.f[i] = null;
        if (i == this.c - 1) {
            this.h = o();
        }
    }

    public final fc2[] r() {
        return (fc2[]) this.j.getValue();
    }

    public String toString() {
        return j10.X(z22.i(0, this.c), ", ", a() + '(', ")", 0, null, new lr0() { // from class: ou1
            @Override // defpackage.lr0
            public final Object g(Object obj) {
                CharSequence t;
                t = su1.t(su1.this, ((Integer) obj).intValue());
                return t;
            }
        }, 24, null);
    }

    public /* synthetic */ su1(String str, ys0 ys0Var, int i, int i2, sa0 sa0Var) {
        this(str, (i2 & 2) != 0 ? null : ys0Var, i);
    }
}
