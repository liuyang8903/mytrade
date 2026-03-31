package defpackage;

import defpackage.bx0;
import defpackage.j61;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class w52 extends bx0 implements ek1 {
    private static final w52 DEFAULT_INSTANCE;
    private static volatile l12 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private j61.b strings_ = bx0.t();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a extends bx0.a implements ek1 {
        /* synthetic */ a(u52 u52Var) {
            this();
        }

        public a u(Iterable iterable) {
            p();
            ((w52) this.n).Q(iterable);
            return this;
        }

        private a() {
            super(w52.DEFAULT_INSTANCE);
        }
    }

    static {
        w52 w52Var = new w52();
        DEFAULT_INSTANCE = w52Var;
        bx0.L(w52.class, w52Var);
    }

    private w52() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q(Iterable iterable) {
        R();
        n.b(iterable, this.strings_);
    }

    private void R() {
        j61.b bVar = this.strings_;
        if (bVar.i0()) {
            return;
        }
        this.strings_ = bx0.F(bVar);
    }

    public static w52 S() {
        return DEFAULT_INSTANCE;
    }

    public static a U() {
        return (a) DEFAULT_INSTANCE.p();
    }

    public List T() {
        return this.strings_;
    }

    @Override // defpackage.bx0
    protected final Object s(bx0.d dVar, Object obj, Object obj2) {
        l12 l12Var;
        u52 u52Var = null;
        switch (u52.a[dVar.ordinal()]) {
            case 1:
                return new w52();
            case 2:
                return new a(u52Var);
            case 3:
                return bx0.H(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                l12 l12Var2 = PARSER;
                if (l12Var2 != null) {
                    return l12Var2;
                }
                synchronized (w52.class) {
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
