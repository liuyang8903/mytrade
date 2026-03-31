package defpackage;

import defpackage.f90;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class g13 {
    public static final sw2 a = new sw2("NO_THREAD_ELEMENTS");
    private static final bw0 b = new bw0() { // from class: d13
        @Override // defpackage.bw0
        public final Object invoke(Object obj, Object obj2) {
            Object d2;
            d2 = g13.d(obj, (f90.b) obj2);
            return d2;
        }
    };
    private static final bw0 c = new bw0() { // from class: e13
        @Override // defpackage.bw0
        public final Object invoke(Object obj, Object obj2) {
            b13 e;
            e = g13.e((b13) obj, (f90.b) obj2);
            return e;
        }
    };
    private static final bw0 d = new bw0() { // from class: f13
        @Override // defpackage.bw0
        public final Object invoke(Object obj, Object obj2) {
            r13 h;
            h = g13.h((r13) obj, (f90.b) obj2);
            return h;
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object d(Object obj, f90.b bVar) {
        if (!(bVar instanceof b13)) {
            return obj;
        }
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        int intValue = num != null ? num.intValue() : 1;
        return intValue == 0 ? bVar : Integer.valueOf(intValue + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b13 e(b13 b13Var, f90.b bVar) {
        if (b13Var != null) {
            return b13Var;
        }
        if (bVar instanceof b13) {
            return (b13) bVar;
        }
        return null;
    }

    public static final void f(f90 f90Var, Object obj) {
        if (obj == a) {
            return;
        }
        if (obj instanceof r13) {
            ((r13) obj).b(f90Var);
            return;
        }
        Object x = f90Var.x(null, c);
        k61.c(x, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        ((b13) x).b0(f90Var, obj);
    }

    public static final Object g(f90 f90Var) {
        Object x = f90Var.x(0, b);
        k61.b(x);
        return x;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r13 h(r13 r13Var, f90.b bVar) {
        if (bVar instanceof b13) {
            b13 b13Var = (b13) bVar;
            r13Var.a(b13Var, b13Var.i0(r13Var.a));
        }
        return r13Var;
    }

    public static final Object i(f90 f90Var, Object obj) {
        if (obj == null) {
            obj = g(f90Var);
        }
        if (obj == 0) {
            return a;
        }
        if (obj instanceof Integer) {
            return f90Var.x(new r13(f90Var, ((Number) obj).intValue()), d);
        }
        k61.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        return ((b13) obj).i0(f90Var);
    }
}
