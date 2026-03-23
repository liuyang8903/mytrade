package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public enum p80 {
    DEFAULT,
    LAZY,
    ATOMIC,
    UNDISPATCHED;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[p80.values().length];
            try {
                iArr[p80.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p80.ATOMIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p80.UNDISPATCHED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[p80.LAZY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    public final void b(zr0 zr0Var, Object obj, n70 n70Var) {
        int i = a.a[ordinal()];
        if (i == 1) {
            aj.d(zr0Var, obj, n70Var, null, 4, null);
            return;
        }
        if (i == 2) {
            r70.a(zr0Var, obj, n70Var);
        } else if (i == 3) {
            iu2.a(zr0Var, obj, n70Var);
        } else if (i != 4) {
            throw new bo1();
        }
    }

    public final boolean c() {
        return this == LAZY;
    }
}
