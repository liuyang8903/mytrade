package defpackage;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class x51 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b61.values().length];
            try {
                iArr[b61.m.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b61.n.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b61.o.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public static t51 a(jr0 jr0Var) {
        v11.e(jr0Var, "initializer");
        sa0 sa0Var = null;
        return new fl2(jr0Var, sa0Var, 2, sa0Var);
    }

    public static t51 b(b61 b61Var, jr0 jr0Var) {
        v11.e(b61Var, "mode");
        v11.e(jr0Var, "initializer");
        int i = a.a[b61Var.ordinal()];
        int i2 = 2;
        if (i == 1) {
            sa0 sa0Var = null;
            return new fl2(jr0Var, sa0Var, i2, sa0Var);
        }
        if (i == 2) {
            return new a82(jr0Var);
        }
        if (i == 3) {
            return new yu2(jr0Var);
        }
        throw new bo1();
    }
}
