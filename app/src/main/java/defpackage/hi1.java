package defpackage;

import defpackage.v71;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class hi1 {
    private v71 a;
    private v71 b;
    private v71 c;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[y71.values().length];
            try {
                iArr[y71.REFRESH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[y71.APPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[y71.PREPEND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public hi1() {
        v71.c.a aVar = v71.c.b;
        this.a = aVar.b();
        this.b = aVar.b();
        this.c = aVar.b();
    }

    public final v71 a(y71 y71Var) {
        v11.e(y71Var, "loadType");
        int i = a.a[y71Var.ordinal()];
        if (i == 1) {
            return this.a;
        }
        if (i == 2) {
            return this.c;
        }
        if (i == 3) {
            return this.b;
        }
        throw new bo1();
    }

    public final void b(x71 x71Var) {
        v11.e(x71Var, "states");
        this.a = x71Var.f();
        this.c = x71Var.d();
        this.b = x71Var.e();
    }

    public final void c(y71 y71Var, v71 v71Var) {
        v11.e(y71Var, "type");
        v11.e(v71Var, "state");
        int i = a.a[y71Var.ordinal()];
        if (i == 1) {
            this.a = v71Var;
        } else if (i == 2) {
            this.c = v71Var;
        } else {
            if (i != 3) {
                throw new bo1();
            }
            this.b = v71Var;
        }
    }

    public final x71 d() {
        return new x71(this.a, this.b, this.c);
    }
}
