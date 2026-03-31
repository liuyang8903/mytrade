package defpackage;

import defpackage.f90;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class j90 {
    private static final f90 d(f90 f90Var, f90 f90Var2, final boolean z) {
        boolean h = h(f90Var);
        boolean h2 = h(f90Var2);
        if (!h && !h2) {
            return f90Var.U(f90Var2);
        }
        final hd2 hd2Var = new hd2();
        hd2Var.m = f90Var2;
        fk0 fk0Var = fk0.m;
        f90 f90Var3 = (f90) f90Var.x(fk0Var, new bw0() { // from class: h90
            @Override // defpackage.bw0
            public final Object invoke(Object obj, Object obj2) {
                f90 e;
                e = j90.e(hd2.this, z, (f90) obj, (f90.b) obj2);
                return e;
            }
        });
        if (h2) {
            hd2Var.m = ((f90) hd2Var.m).x(fk0Var, new bw0() { // from class: i90
                @Override // defpackage.bw0
                public final Object invoke(Object obj, Object obj2) {
                    f90 f;
                    f = j90.f((f90) obj, (f90.b) obj2);
                    return f;
                }
            });
        }
        return f90Var3.U((f90) hd2Var.m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f90 e(hd2 hd2Var, boolean z, f90 f90Var, f90.b bVar) {
        return f90Var.U(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f90 f(f90 f90Var, f90.b bVar) {
        return f90Var.U(bVar);
    }

    public static final String g(f90 f90Var) {
        return null;
    }

    private static final boolean h(f90 f90Var) {
        return ((Boolean) f90Var.x(Boolean.FALSE, new bw0() { // from class: g90
            @Override // defpackage.bw0
            public final Object invoke(Object obj, Object obj2) {
                boolean i;
                i = j90.i(((Boolean) obj).booleanValue(), (f90.b) obj2);
                return Boolean.valueOf(i);
            }
        })).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(boolean z, f90.b bVar) {
        return z;
    }

    public static final f90 j(f90 f90Var, f90 f90Var2) {
        return !h(f90Var2) ? f90Var.U(f90Var2) : d(f90Var, f90Var2, false);
    }

    public static final f90 k(w90 w90Var, f90 f90Var) {
        f90 d = d(w90Var.E(), f90Var, true);
        return (d == dg0.a() || d.c(v80.b) != null) ? d : d.U(dg0.a());
    }

    public static final r73 l(z90 z90Var) {
        while (!(z90Var instanceof zf0) && (z90Var = z90Var.getCallerFrame()) != null) {
            if (z90Var instanceof r73) {
                return (r73) z90Var;
            }
        }
        return null;
    }

    public static final r73 m(s80 s80Var, f90 f90Var, Object obj) {
        if (!(s80Var instanceof z90) || f90Var.c(t73.m) == null) {
            return null;
        }
        r73 l = l((z90) s80Var);
        if (l != null) {
            l.a1(f90Var, obj);
        }
        return l;
    }
}
