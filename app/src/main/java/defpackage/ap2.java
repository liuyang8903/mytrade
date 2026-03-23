package defpackage;

import defpackage.z70;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class ap2 {
    public static final qk2 a = new qk2("NO_THREAD_ELEMENTS");
    private static final zr0 b = a.n;
    private static final zr0 c = b.n;
    private static final zr0 d = c.n;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends z41 implements zr0 {
        public static final a n = new a();

        a() {
            super(2);
        }

        @Override // defpackage.zr0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object r(Object obj, z70.b bVar) {
            if (!(bVar instanceof zo2)) {
                return obj;
            }
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            int intValue = num != null ? num.intValue() : 1;
            return intValue == 0 ? bVar : Integer.valueOf(intValue + 1);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends z41 implements zr0 {
        public static final b n = new b();

        b() {
            super(2);
        }

        @Override // defpackage.zr0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final zo2 r(zo2 zo2Var, z70.b bVar) {
            if (zo2Var != null) {
                return zo2Var;
            }
            if (bVar instanceof zo2) {
                return (zo2) bVar;
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class c extends z41 implements zr0 {
        public static final c n = new c();

        c() {
            super(2);
        }

        @Override // defpackage.zr0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ip2 r(ip2 ip2Var, z70.b bVar) {
            if (bVar instanceof zo2) {
                zo2 zo2Var = (zo2) bVar;
                ip2Var.a(zo2Var, zo2Var.d0(ip2Var.a));
            }
            return ip2Var;
        }
    }

    public static final void a(z70 z70Var, Object obj) {
        if (obj == a) {
            return;
        }
        if (obj instanceof ip2) {
            ((ip2) obj).b(z70Var);
            return;
        }
        Object s = z70Var.s(null, c);
        v11.c(s, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        ((zo2) s).V(z70Var, obj);
    }

    public static final Object b(z70 z70Var) {
        Object s = z70Var.s(0, b);
        v11.b(s);
        return s;
    }

    public static final Object c(z70 z70Var, Object obj) {
        if (obj == null) {
            obj = b(z70Var);
        }
        if (obj == 0) {
            return a;
        }
        if (obj instanceof Integer) {
            return z70Var.s(new ip2(z70Var, ((Number) obj).intValue()), d);
        }
        v11.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        return ((zo2) obj).d0(z70Var);
    }
}
