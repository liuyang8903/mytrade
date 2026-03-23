package defpackage;

import defpackage.z70;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class a80 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends z41 implements zr0 {
        public static final a n = new a();

        a() {
            super(2);
        }

        @Override // defpackage.zr0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final z70 r(z70 z70Var, z70.b bVar) {
            return z70Var.N(bVar);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends z41 implements zr0 {
        final /* synthetic */ p32 n;
        final /* synthetic */ boolean o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(p32 p32Var, boolean z) {
            super(2);
            this.n = p32Var;
            this.o = z;
        }

        @Override // defpackage.zr0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final z70 r(z70 z70Var, z70.b bVar) {
            return z70Var.N(bVar);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class c extends z41 implements zr0 {
        public static final c n = new c();

        c() {
            super(2);
        }

        public final Boolean a(boolean z, z70.b bVar) {
            return Boolean.valueOf(z);
        }

        @Override // defpackage.zr0
        public /* bridge */ /* synthetic */ Object r(Object obj, Object obj2) {
            return a(((Boolean) obj).booleanValue(), (z70.b) obj2);
        }
    }

    private static final z70 a(z70 z70Var, z70 z70Var2, boolean z) {
        boolean c2 = c(z70Var);
        boolean c3 = c(z70Var2);
        if (!c2 && !c3) {
            return z70Var.N(z70Var2);
        }
        p32 p32Var = new p32();
        p32Var.m = z70Var2;
        sh0 sh0Var = sh0.m;
        z70 z70Var3 = (z70) z70Var.s(sh0Var, new b(p32Var, z));
        if (c3) {
            p32Var.m = ((z70) p32Var.m).s(sh0Var, a.n);
        }
        return z70Var3.N((z70) p32Var.m);
    }

    public static final String b(z70 z70Var) {
        return null;
    }

    private static final boolean c(z70 z70Var) {
        return ((Boolean) z70Var.s(Boolean.FALSE, c.n)).booleanValue();
    }

    public static final z70 d(z70 z70Var, z70 z70Var2) {
        return !c(z70Var2) ? z70Var.N(z70Var2) : a(z70Var, z70Var2, false);
    }

    public static final z70 e(l80 l80Var, z70 z70Var) {
        z70 a2 = a(l80Var.L(), z70Var, true);
        return (a2 == ae0.a() || a2.b(q70.b) != null) ? a2 : a2.N(ae0.a());
    }

    public static final hu2 f(o80 o80Var) {
        while (!(o80Var instanceof wd0) && (o80Var = o80Var.h()) != null) {
            if (o80Var instanceof hu2) {
                return (hu2) o80Var;
            }
        }
        return null;
    }

    public static final hu2 g(n70 n70Var, z70 z70Var, Object obj) {
        if (!(n70Var instanceof o80) || z70Var.b(ju2.m) == null) {
            return null;
        }
        hu2 f = f((o80) n70Var);
        if (f != null) {
            f.Y0(z70Var, obj);
        }
        return f;
    }
}
