package defpackage;

import defpackage.nv2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class x22 implements gn2, si {
    private final String a;
    private final cx0 b;
    private final int c;
    private int d;
    private final String[] e;
    private final List[] f;
    private final boolean[] g;
    private Map h;
    private final ra1 i;
    private final ra1 j;
    private final ra1 k;

    public x22(String str, cx0 cx0Var, int i) {
        k61.e(str, "serialName");
        this.a = str;
        this.b = cx0Var;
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
        this.h = lh1.h();
        ab1 ab1Var = ab1.n;
        this.i = va1.b(ab1Var, new lv0() { // from class: u22
            @Override // defpackage.lv0
            public final Object invoke() {
                j91[] p;
                p = x22.p(x22.this);
                return p;
            }
        });
        this.j = va1.b(ab1Var, new lv0() { // from class: v22
            @Override // defpackage.lv0
            public final Object invoke() {
                gn2[] u;
                u = x22.u(x22.this);
                return u;
            }
        });
        this.k = va1.b(ab1Var, new lv0() { // from class: w22
            @Override // defpackage.lv0
            public final Object invoke() {
                int l;
                l = x22.l(x22.this);
                return Integer.valueOf(l);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int l(x22 x22Var) {
        return y22.a(x22Var, x22Var.r());
    }

    public static /* synthetic */ void n(x22 x22Var, String str, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addElement");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        x22Var.m(str, z);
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
    public static final j91[] p(x22 x22Var) {
        j91[] d;
        cx0 cx0Var = x22Var.b;
        return (cx0Var == null || (d = cx0Var.d()) == null) ? z22.a : d;
    }

    private final j91[] q() {
        return (j91[]) this.i.getValue();
    }

    private final int s() {
        return ((Number) this.k.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence t(x22 x22Var, int i) {
        return x22Var.e(i) + ": " + x22Var.f(i).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final gn2[] u(x22 x22Var) {
        ArrayList arrayList;
        j91[] b;
        cx0 cx0Var = x22Var.b;
        if (cx0Var == null || (b = cx0Var.b()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(b.length);
            for (j91 j91Var : b) {
                arrayList.add(j91Var.a());
            }
        }
        return r22.b(arrayList);
    }

    @Override // defpackage.gn2
    public String a() {
        return this.a;
    }

    @Override // defpackage.si
    public Set b() {
        return this.h.keySet();
    }

    @Override // defpackage.gn2
    public pn2 c() {
        return nv2.a.a;
    }

    @Override // defpackage.gn2
    public final int d() {
        return this.c;
    }

    @Override // defpackage.gn2
    public String e(int i) {
        return this.e[i];
    }

    @Override // defpackage.gn2
    public gn2 f(int i) {
        return q()[i].a();
    }

    @Override // defpackage.gn2
    public boolean g(int i) {
        return this.g[i];
    }

    public int hashCode() {
        return s();
    }

    public final void m(String str, boolean z) {
        k61.e(str, "name");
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

    public final gn2[] r() {
        return (gn2[]) this.j.getValue();
    }

    public String toString() {
        return j20.c0(jc2.j(0, this.c), ", ", a() + '(', ")", 0, null, new nv0() { // from class: t22
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                CharSequence t;
                t = x22.t(x22.this, ((Integer) obj).intValue());
                return t;
            }
        }, 24, null);
    }

    public /* synthetic */ x22(String str, cx0 cx0Var, int i, int i2, qc0 qc0Var) {
        this(str, (i2 & 2) != 0 ? null : cx0Var, i);
    }
}
