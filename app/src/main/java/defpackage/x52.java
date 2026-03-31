package defpackage;

import defpackage.bx0;
import defpackage.w52;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class x52 extends bx0 implements ek1 {
    public static final int BOOLEAN_FIELD_NUMBER = 1;
    public static final int BYTES_FIELD_NUMBER = 8;
    private static final x52 DEFAULT_INSTANCE;
    public static final int DOUBLE_FIELD_NUMBER = 7;
    public static final int FLOAT_FIELD_NUMBER = 2;
    public static final int INTEGER_FIELD_NUMBER = 3;
    public static final int LONG_FIELD_NUMBER = 4;
    private static volatile l12 PARSER = null;
    public static final int STRING_FIELD_NUMBER = 5;
    public static final int STRING_SET_FIELD_NUMBER = 6;
    private int valueCase_ = 0;
    private Object value_;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a extends bx0.a implements ek1 {
        /* synthetic */ a(u52 u52Var) {
            this();
        }

        public a A(String str) {
            p();
            ((x52) this.n).o0(str);
            return this;
        }

        public a B(w52.a aVar) {
            p();
            ((x52) this.n).p0((w52) aVar.m());
            return this;
        }

        public a u(boolean z) {
            p();
            ((x52) this.n).i0(z);
            return this;
        }

        public a v(ni niVar) {
            p();
            ((x52) this.n).j0(niVar);
            return this;
        }

        public a w(double d) {
            p();
            ((x52) this.n).k0(d);
            return this;
        }

        public a x(float f) {
            p();
            ((x52) this.n).l0(f);
            return this;
        }

        public a y(int i) {
            p();
            ((x52) this.n).m0(i);
            return this;
        }

        public a z(long j) {
            p();
            ((x52) this.n).n0(j);
            return this;
        }

        private a() {
            super(x52.DEFAULT_INSTANCE);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public enum b {
        BOOLEAN(1),
        FLOAT(2),
        INTEGER(3),
        LONG(4),
        STRING(5),
        STRING_SET(6),
        DOUBLE(7),
        BYTES(8),
        VALUE_NOT_SET(0);

        private final int m;

        b(int i) {
            this.m = i;
        }

        public static b e(int i) {
            switch (i) {
                case 0:
                    return VALUE_NOT_SET;
                case 1:
                    return BOOLEAN;
                case 2:
                    return FLOAT;
                case 3:
                    return INTEGER;
                case 4:
                    return LONG;
                case 5:
                    return STRING;
                case 6:
                    return STRING_SET;
                case 7:
                    return DOUBLE;
                case 8:
                    return BYTES;
                default:
                    return null;
            }
        }
    }

    static {
        x52 x52Var = new x52();
        DEFAULT_INSTANCE = x52Var;
        bx0.L(x52.class, x52Var);
    }

    private x52() {
    }

    public static x52 Z() {
        return DEFAULT_INSTANCE;
    }

    public static a h0() {
        return (a) DEFAULT_INSTANCE.p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i0(boolean z) {
        this.valueCase_ = 1;
        this.value_ = Boolean.valueOf(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j0(ni niVar) {
        niVar.getClass();
        this.valueCase_ = 8;
        this.value_ = niVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k0(double d) {
        this.valueCase_ = 7;
        this.value_ = Double.valueOf(d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l0(float f) {
        this.valueCase_ = 2;
        this.value_ = Float.valueOf(f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m0(int i) {
        this.valueCase_ = 3;
        this.value_ = Integer.valueOf(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n0(long j) {
        this.valueCase_ = 4;
        this.value_ = Long.valueOf(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o0(String str) {
        str.getClass();
        this.valueCase_ = 5;
        this.value_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p0(w52 w52Var) {
        w52Var.getClass();
        this.value_ = w52Var;
        this.valueCase_ = 6;
    }

    public boolean X() {
        if (this.valueCase_ == 1) {
            return ((Boolean) this.value_).booleanValue();
        }
        return false;
    }

    public ni Y() {
        return this.valueCase_ == 8 ? (ni) this.value_ : ni.n;
    }

    public double a0() {
        if (this.valueCase_ == 7) {
            return ((Double) this.value_).doubleValue();
        }
        return 0.0d;
    }

    public float b0() {
        if (this.valueCase_ == 2) {
            return ((Float) this.value_).floatValue();
        }
        return 0.0f;
    }

    public int c0() {
        if (this.valueCase_ == 3) {
            return ((Integer) this.value_).intValue();
        }
        return 0;
    }

    public long d0() {
        if (this.valueCase_ == 4) {
            return ((Long) this.value_).longValue();
        }
        return 0L;
    }

    public String e0() {
        return this.valueCase_ == 5 ? (String) this.value_ : "";
    }

    public w52 f0() {
        return this.valueCase_ == 6 ? (w52) this.value_ : w52.S();
    }

    public b g0() {
        return b.e(this.valueCase_);
    }

    @Override // defpackage.bx0
    protected final Object s(bx0.d dVar, Object obj, Object obj2) {
        l12 l12Var;
        u52 u52Var = null;
        switch (u52.a[dVar.ordinal()]) {
            case 1:
                return new x52();
            case 2:
                return new a(u52Var);
            case 3:
                return bx0.H(DEFAULT_INSTANCE, "\u0001\b\u0001\u0000\u0001\b\b\u0000\u0000\u0000\u0001:\u0000\u00024\u0000\u00037\u0000\u00045\u0000\u0005;\u0000\u0006<\u0000\u00073\u0000\b=\u0000", new Object[]{"value_", "valueCase_", w52.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                l12 l12Var2 = PARSER;
                if (l12Var2 != null) {
                    return l12Var2;
                }
                synchronized (x52.class) {
                    try {
                        l12Var = PARSER;
                        if (l12Var == null) {
                            l12Var = new bx0.b(DEFAULT_INSTANCE);
                            PARSER = l12Var;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return l12Var;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
